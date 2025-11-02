package com.abm.mainet.common.service;

import java.io.File;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.authentication.ldap.ILDAPManager;
import com.abm.mainet.authentication.ldap.UserProfile;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.MainetConstants.PasswordValidType;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Designation;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.EmployeeHistory;
import com.abm.mainet.common.domain.GroupMaster;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.EmployeeDTO;
import com.abm.mainet.common.dto.EmployeeSearchDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.client.FileNetApplicationClient;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.master.dao.IEmployeeDAO;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.mapper.EmployeeServiceMapper;
import com.abm.mainet.common.master.repository.EmployeeJpaRepository;
import com.abm.mainet.common.master.service.GroupMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.PasswordManager;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;


@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.common.service.IEmployeeService")
@Path("/employeeService")
public class EmployeeService implements IEmployeeService, Serializable {

	private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
	private static final long serialVersionUID = 1L;

	@Autowired
	@Qualifier("ldapManager")
	private ILDAPManager ldapManager;

	@Autowired
	private IEmployeeDAO employeeDAO;

	@Autowired
	private AuditService auditService;

	@Resource
	private EmployeeServiceMapper employeeServiceMapper;

	@Resource
	private EmployeeJpaRepository employeeJpaRepository;

	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	@Autowired
	private EmployeeProvisionService employeeProvisionService;

	@Autowired
	private GroupMasterService groupMasterService;

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public EmployeeDTO getEmployeeById(final Long empId, final Organisation organisation, final String isdeleted) {
		EmployeeDTO employeeDTO = new EmployeeDTO();
		final Employee emp = employeeDAO.getEmployeeById(empId, organisation, isdeleted);
		employeeDTO = employeeServiceMapper.mapEmployeeTOEmployeeDTO(emp);
		employeeDTO.setDesignationId(emp.getDesignation().getDsgid());
		employeeDTO.setLocaDeptId(emp.getTbLocationMas().getLocId());
		employeeDTO.setTitle(emp.getCpdTtlId());
		employeeDTO.setUpdatedDate(new Date());
		employeeDTO.setUpdatedBy(emp.getEmpId());
		return employeeDTO;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee getAuthenticatedEmployee(final String emploginname, final String emppassword, final Long emplType,
			final Organisation organisation, final String isdeleted) {
		return employeeDAO.getAuthenticatedEmployee(emploginname, Utility.encryptPassword(emploginname, emppassword),
				emplType, organisation, isdeleted);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByEmpEMailAndType(final String empEMail, final Long empType,
			final Organisation organisation, final String isDeleted, final boolean isAgency) {
		return employeeDAO.getEmployeeByEmailIdAndEmpType(empEMail, empType, organisation, isDeleted, isAgency);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByEmpMobileNo(final String empMobileNo, final Organisation organisation,
			final String isDeleted) {
		return employeeDAO.getEmployeeByEmpMobileNo(empMobileNo, organisation, isDeleted);

	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByEmpMobileNoAndLoginName(final String empMobileNo,final String emploginname,final Organisation organisation,
			final String isDeleted) {
		return employeeDAO.getEmployeeByEmpMobileNoAndLoginName(empMobileNo,emploginname, organisation, isDeleted);

	}
	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByEmpMobileNoAndType(final String empMobileNo, final Long empType,
			final Organisation organisation, final String isDeleted, final boolean isAgency) {
		final List<Employee> employeeList = employeeDAO.getEmployeeByEmpMobileNoAndEmpType(empMobileNo, empType,
				organisation, isDeleted, isAgency);
		return employeeList;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee saveEmployeeDetails(final Employee newEmployee, final Organisation organisation,
			final LocationMasEntity departmentLocation, final Designation designation, final Department department,
			final Employee userId) {
		setEmployeeCreateParams(newEmployee, organisation, departmentLocation, designation, department, userId);
		final Employee savedEmployee = employeeDAO.saveEmployee(newEmployee);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(savedEmployee.getEmpname());
		uProfile.setLastName(savedEmployee.getEmplname());
		uProfile.setPwd(savedEmployee.getEmppassword());
		uProfile.setRole(savedEmployee.getGmid().toString());
		uProfile.setuID(savedEmployee.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		return savedEmployee;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee updateEmployeeDetails(final Employee updateEmployee, final Employee userId) {
		setEmployeeUpdateParams(updateEmployee, userId);
		final Employee employeeUpdated = employeeDAO.saveEmployee(updateEmployee);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(employeeUpdated.getEmpname());
		uProfile.setLastName(employeeUpdated.getEmplname());
		uProfile.setPwd(employeeUpdated.getEmppassword());
		if (employeeUpdated.getGmid() != null) {
			uProfile.setRole(employeeUpdated.getGmid().toString());
		}
		uProfile.setuID(employeeUpdated.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		return employeeUpdated;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee updateEmployeePassword(final Employee updateEmployee, final String newPassword,
			final Employee userId) {
		setEmployeeUpdateParams(updateEmployee, userId);
		updateEmployee.setEmppassword(Utility.encryptPassword(updateEmployee.getEmploginname(), newPassword));
		final Employee employeeUpdated = employeeDAO.saveEmployee(updateEmployee);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(employeeUpdated.getEmpname());
		uProfile.setLastName(employeeUpdated.getEmplname());
		uProfile.setPwd(employeeUpdated.getEmppassword());
		uProfile.setRole(employeeUpdated.getGmid().toString());
		uProfile.setuID(employeeUpdated.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		return employeeUpdated;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee setEmployeePassword(final Employee updateEmployee, final String newPassword,
			final Employee userId) {
		if (updateEmployee.getAutMob().equals(MainetConstants.Common_Constant.NO)) {
			updateEmployee.setAutMob(MainetConstants.IsDeleted.DELETE);
		}
		setEmployeeUpdateParams(updateEmployee, userId);
		updateEmployee.setEmppassword(Utility.encryptPassword(updateEmployee.getEmploginname(), newPassword));
		updateEmployee.setEmpexpiredt(
				PasswordManager.calculatePasswordExpiredDate(PasswordValidType.EMPLOYEE.getPrifixCode()));
		updateEmployee.setLoggedIn(MainetConstants.FlagN);
		final Employee employeeUpdated = employeeDAO.saveEmployee(updateEmployee);
		if (userId.getEmploginname() != null && !userId.getEmploginname().equalsIgnoreCase("NOUSER")
		/* && userId.getLoggedIn().equalsIgnoreCase("Y") */) {
			userId.setEmppassword(employeeUpdated.getEmppassword());
		}
		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(employeeUpdated.getEmpname());
		uProfile.setLastName(employeeUpdated.getEmplname());
		uProfile.setPwd(employeeUpdated.getEmppassword());
		uProfile.setRole(employeeUpdated.getGmid().toString());
		uProfile.setuID(employeeUpdated.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);
		ldapManager.updateUser(uProfile);
		return employeeUpdated;
	}

	/**
	 * @Method private method to set {@link Employee} creation time parameter.
	 * @param newEmployee
	 *            {@link Employee}
	 * @param organisation
	 *            {@link Organisation}
	 * @param departmentLocation
	 *            {@link DepartmentLocation}
	 * @param designation
	 *            {@link Designation}
	 * @param department
	 *            {@link Department}
	 * @param userId
	 *            {@link Employee}
	 */
	private void setEmployeeCreateParams(final Employee newEmployee, final Organisation organisation,
			final LocationMasEntity departmentLocation, final Designation designation, final Department department,
			final Employee userId) {
		newEmployee.setOrganisation(organisation);
		newEmployee.setIsDeleted(MainetConstants.IsDeleted.ZERO);
		newEmployee.setAutMob(MainetConstants.IsDeleted.NOT_DELETE);
		newEmployee
				.setEmppassword(Utility.encryptPassword(newEmployee.getEmploginname(), newEmployee.getEmppassword()));
		newEmployee.setTbLocationMas(departmentLocation);
		newEmployee.setDesignation(designation);
		newEmployee.setTbDepartment(department);
		newEmployee.setUserId(userId.getEmpId());
		newEmployee.setIsuploaded(MainetConstants.IsUploaded.NOT_UPLOADED);
	}

	/**
	 * @Method private method to set {@link Employee} update time parameter.
	 * @param newEmployee
	 *            {@link Employee}
	 * @param userId
	 *            {@link Employee}
	 */
	private void setEmployeeUpdateParams(final Employee updateEmployee, final Employee userId) {
		final Date date = new Date();
		updateEmployee.setUpdatedDate(date);
		updateEmployee.setUpdatedBy(userId.getUserId());
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee getEmployeeByLoginName(final String emploginname, final Organisation organisation,
			final String isDeleted) {
		return employeeDAO.getEmployeeByLoginName(emploginname, organisation, isDeleted);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeListByLoginName(final String emploginname, final Organisation organisation,
			final String isDeleted) {
		return employeeDAO.getEmployeeListByLoginName(emploginname, organisation, isDeleted);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getAllListEmployeeByDeptId(final Organisation org, final long DeptId) {
		return employeeDAO.getAllEmployeeByDeptId(org, DeptId);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee saveEmployee(final Employee employee) {
		Employee savedEmployee = employeeDAO.saveEmployee(employee);
		final EmployeeBean empBean = employeeServiceMapper.mapEmployeeEntityToEmployee(savedEmployee);

		/**
		 * used to push data to GRP environment if employee posting flag is enable. flag
		 * is maintained in serviceConfiguration.properties file.
		 */
		List<Object[]> descObj = employeeJpaRepository.getDescriptionDetailsByIds(
				savedEmployee.getTbDepartment().getDpDeptid(), savedEmployee.getDesignation().getDsgid(),
				savedEmployee.getTbLocationMas().getLocId(), savedEmployee.getOrganisation().getOrgid(),
				savedEmployee.getGmid());
		// set description details
		if (descObj != null && !descObj.isEmpty()) {
			empBean.setDeptName(descObj.get(0)[0].toString());
			empBean.setDesignName(descObj.get(0)[1].toString());
			empBean.setLocation(descObj.get(0)[2].toString());
			empBean.setOrgName(descObj.get(0)[3].toString());
			empBean.setGrCode(descObj.get(0)[4].toString());
		}

		employeeProvisionService.createEmployee(empBean);
		return savedEmployee;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> getAllAgencyList() {
		return employeeDAO.getAllAgencyList(UserSession.getCurrent().getOrganisation());
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<EmployeeDTO> getEmployeeByAgencyTypeAndBySortOption(final Long agencyType, final String agencyName,
			final String sortValue, final Long orgId) {

		return employeeDAO.getEmployeeByAgencyTypeAndBySortOption(agencyType, agencyName, sortValue, orgId);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee getAgencyByEmplTypeAndEmail(final String email, final Long agencyType,
			final Organisation organisation, final String isDeleted) {

		return employeeDAO.getAgencyByEmplTypeAndEmail(email, agencyType, organisation, isDeleted);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public void saveEditProfileInfo(final Employee modifiedEmployee) {
		employeeDAO.persistModifiedCitizenInfo(modifiedEmployee);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(modifiedEmployee.getEmpname());
		uProfile.setLastName(modifiedEmployee.getEmplname());
		uProfile.setPwd(modifiedEmployee.getEmppassword());
		uProfile.setRole(modifiedEmployee.getGmid().toString());
		uProfile.setuID(modifiedEmployee.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public void setEmployeeLoggedInFlag(final Employee currentLoggedInEmployee) {
		currentLoggedInEmployee.setLoggedIn(MainetConstants.Common_Constant.YES);
		currentLoggedInEmployee.setLoginTime(new Date());
		currentLoggedInEmployee.setLogoutTime(new Date()); // Fix Defect 110884 Audit issue Logout Time is before Login Time
		employeeDAO.setEmployeeLoggedInFlag(currentLoggedInEmployee);
		
		EmployeeHistory emp_hist = new EmployeeHistory();
                emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
                auditService.createHistory(currentLoggedInEmployee, emp_hist);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public void resetEmployeeLoggedInFlag(final Employee loggingOutEmployee) {
		if(loggingOutEmployee.getEmpId() != null) {
			employeeDAO.resetEmployeeLoggedInFlag(PrefixConstants.IsLookUp.STATUS.NO, loggingOutEmployee.getEmpId());			
		}
	}

	@Transactional
	@Override
	@WebMethod(exclude = true)
	public List<EmployeeSearchDTO> getAllEmployeeInfoByOrgID(final String empName) {
		return employeeDAO.findEmployeeInfo(empName, UserSession.getCurrent().getOrganisation());
	}

	@Override
	@WebMethod(exclude = true)
	public Employee saveEmployeeForAgency(final Employee employee) {
		return employeeDAO.saveEmployeeForAgency(employee);
	}

	public List<LookUp> getAllEmployee(final List<Object[]> emp) {
		final List<LookUp> list = new ArrayList<>(0);

		final ListIterator<Object[]> listIterator = emp.listIterator();
		while (listIterator.hasNext()) {
			final Object[] obj = listIterator.next();

			final LookUp title = getEmpTitle(obj);
			final String fname = (String) obj[1];
			String lname = " ";
			if (obj[2] != null) {
				lname = (String) obj[2];
			}

			String fullName = " ";

			if (title.getLookUpDesc() != null) {
				fullName = title.getLookUpDesc() + " " + fname + " " + lname;
			} else {
				fullName = " " + fname + " " + lname;
			}
			final LookUp lookUp = new LookUp("", fullName);
			lookUp.setLookUpId((long) obj[4]);
			list.add(lookUp);
		}
		return list;
	}

	private LookUp getEmpTitle(final Object[] obj) {

		return ApplicationSession.getInstance()
				.getNonHierarchicalLookUp(UserSession.getCurrent().getOrganisation().getOrgid(), (Long) obj[0]);
	}

	@Override
	@WebMethod(exclude = true)
	public Map<Long, String> getEmployeeLookUp() {
		return employeeDAO.getEmployeeLookUp(UserSession.getCurrent().getOrganisation());
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public Employee getAdminEncryptAuthenticatedEmployee(final String emploginname, final String emppassword,
			final Long emplType, final Long empId, final Organisation organisation, final String isdeleted) {

		return employeeDAO.getAdminAuthenticatedEmployee(emploginname, emppassword, emplType, empId, organisation,
				isdeleted);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public Employee getAuthenticatedEncryptEmployee(final String emploginname, final String emppassword,
			final Long emplType, final Organisation organisation, final String isdeleted) {

		return employeeDAO.getAuthenticatedEmployee(emploginname, emppassword, emplType, organisation, isdeleted);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public int getCountOfGroup(final Long gmId, final Long orgId, final String isDeleted) {

		return employeeDAO.getCountOfGroup(gmId, orgId, isDeleted);
	}

	@Override
	@WebMethod(exclude = true)
	public EmployeeBean findById(final Long empId) {
		final Employee employeeEntity = employeeJpaRepository.findOne(empId);
		return employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity);
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> findAll() {
		final Iterable<Employee> entities = employeeJpaRepository.findAll();
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee employeeEntity : entities) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity));
		}
		return beans;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public EmployeeBean create(final EmployeeBean employee, final String directory,
			final FileNetApplicationClient fileNetApplicationClient, Long orgId, Long userId) {
		final Employee employeeEntity = new Employee();

		employee.setLmoddate(new Date());
		employee.setOrgid(orgId);
		employee.setUserId(userId);
		employee.setIsuploaded(MainetConstants.Common_Constant.YES);
		employee.setAutMob(MainetConstants.Common_Constant.YES);
		employee.setAutEmail(MainetConstants.Common_Constant.YES);
		employee.setAuthStatus(MainetConstants.Common_Constant.ACTIVE_FLAG);
		employee.setTodateActive(UtilityService.convertStringDateToDateFormat(employee.getToDateActive()));
		if (employee.getAlreadResisteredUser().equals(MainetConstants.Common_Constant.YES)) {
			employee.setEmpGender(employee.getRegiEmpGender());
			employee.setCpdTtlId(employee.getRegiCpdTtlId());
			employee.setEmpdob(UtilityService.convertStringDateToDateFormat(employee.getRegiEmpDOB()));
			/*
			 * get active employee by mobile number to fetch its password from data base.
			 * not taken as a hidden parameter because of security reason
			 */
			Employee regiEmp = employeeJpaRepository.getActiveEmployeeByEmpMobileNo(employee.getEmpmobno().trim())
					.get(0);
			employee.setEmppassword(regiEmp.getEmppassword());

			// set Employee Photo path
			employee.setEmpphotoPath(regiEmp.getEmpphotopath());

			// set UID Doc name and Doc Path
			employee.setEmpuiddocPath(regiEmp.getEmpuiddocpath());
			employee.setEmpUidDocName(regiEmp.getEmpUidDocName());
			// set scan signature path
			employee.setScansignature(regiEmp.getScansignature());
		} else {
			employee.setEmppassword(Utility.encryptPassword(employee.getEmploginname(), employee.getNewPassword()));
			employee.setEmpdob(UtilityService.convertStringDateToDateFormat(employee.getEmpDOB()));
			employee.setLoggedIn(MainetConstants.Common_Constant.FIRST);
		}

		/*
		 * final Calendar now = Calendar.getInstance(); now.add(Calendar.DATE, 1); final
		 * Date date = now.getTime(); employee.setEmpexpiredt(date);
		 */

		// Manish Chaurasiya-----Start
		// Calculate Password Expired date
		employee.setEmpexpiredt(
				PasswordManager.calculatePasswordExpiredDate(PasswordValidType.EMPLOYEE.getPrifixCode()));
		// Manish Chaurasiya-----Start

		List<File> list = null;
		for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
			list = new ArrayList<>(entry.getValue());
			final Iterator<File> setFilesItr = entry.getValue().iterator();
			String tempDirPath = MainetConstants.operator.EMPTY;
			while (setFilesItr.hasNext()) {
				final File file = setFilesItr.next();
				tempDirPath = directory + MainetConstants.FILE_PATH_SEPARATOR + entry.getKey().toString();

				if (entry.getKey().longValue() == 0) {
					employee.setEmpphotoPath(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
				}
				if (entry.getKey().longValue() == 1) {
					employee.setScansignature(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
				}
				if (entry.getKey().longValue() == 2) {
					employee.setEmpuiddocPath(tempDirPath);
					employee.setEmpUidDocName(file.getName());
				}

				try {
					fileNetApplicationClient.uploadFileList(list, tempDirPath);
				} catch (final Exception e) {
					e.printStackTrace();
					return employee;
				}
			}
		}
		employeeServiceMapper.mapEmployeeToEmployeeEntity(employee, employeeEntity);
		employeeEntity.setEmpmobno(employee.getEmpmobno().trim());
		employeeEntity.setLmodDate(new Date());
		employeeEntity.setIsDeleted(MainetConstants.IsDeleted.ZERO);
		employeeEntity.setUserActive(MainetConstants.STATUS.ACTIVE);//extra field migrated from old aqua
		employeeEntity.setEmpphotopath(employee.getEmpphotoPath());
		employeeEntity.setEmpUidDocName(employee.getEmpUidDocName());
		employeeEntity.setEmpuiddocpath(employee.getEmpuiddocPath());
		if(employee.getTodateActive() !=null )
		employeeEntity.setTodateActive(employee.getTodateActive());
		final Employee employeeEntitySaved = employeeJpaRepository.save(employeeEntity);

		EmployeeHistory emp_hist = new EmployeeHistory();
		emp_hist.setStatus(MainetConstants.InsertMode.ADD.getStatus());
		auditService.createHistory(employeeEntitySaved, emp_hist);

		flushServerFolder();

		final EmployeeBean empBean = employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntitySaved);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(empBean.getEmpname());
		uProfile.setLastName(empBean.getEmplname());
		uProfile.setPwd(empBean.getEmppassword());
		uProfile.setRole(empBean.getGmid().toString());
		uProfile.setuID(empBean.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.createUser(uProfile);

		/**
		 * used to push data to GRP environment if employee posting flag is enable. flag
		 * is maintained in serviceConfiguration.properties file.
		 */
		List<Object[]> descObj = employeeJpaRepository.getDescriptionDetailsByIds(empBean.getDpDeptid(),
				empBean.getDsgid(), empBean.getDepid(), empBean.getOrgid(), empBean.getGmid());
		// set description details
		if (descObj != null && !descObj.isEmpty()) {
			empBean.setDeptName(descObj.get(0)[0].toString());
			empBean.setDesignName(descObj.get(0)[1].toString());
			empBean.setLocation(descObj.get(0)[2].toString());
			empBean.setOrgName(descObj.get(0)[3].toString());
			empBean.setGrCode(descObj.get(0)[4].toString());
		}

		employeeProvisionService.createEmployee(empBean);

		final SMSAndEmailDTO dto = new SMSAndEmailDTO();
		dto.setEmail(employee.getEmpemail());
		dto.setMobnumber(employee.getEmpmobno().trim());
		dto.setUserName(employee.getEmploginname());
		dto.setAppName(employee.getEmpname() + " " + employee.getEmplname());
		dto.setOrganizationName(employeeEntitySaved.getOrganisation().getONlsOrgname());
		dto.setPassword(employee.getNewPassword());
		int langId = Utility.getDefaultLanguageId(employeeEntitySaved.getOrganisation());
		// Added Changes As per told by Rajesh Sir For Sms and Email
		dto.setUserId(employeeEntitySaved.getEmpId());
		ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER,
				MainetConstants.SMS_EMAIL_URL.REGISTRATION, PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto,
				employeeEntitySaved.getOrganisation(), langId);

		return empBean;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public EmployeeBean update(final EmployeeBean employee) {
		final Employee employeeEntity = employeeJpaRepository.findOne(employee.getEmpId());
		employeeServiceMapper.mapEmployeeToEmployeeEntity(employee, employeeEntity);
		final Employee employeeEntitySaved = employeeJpaRepository.save(employeeEntity);

		EmployeeHistory emp_hist = new EmployeeHistory();
		emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
		auditService.createHistory(employeeEntitySaved, emp_hist);

		final EmployeeBean empBean = employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntitySaved);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(empBean.getEmpname());
		uProfile.setLastName(empBean.getEmplname());
		uProfile.setPwd(empBean.getEmppassword());
		uProfile.setRole(empBean.getGmid().toString());
		uProfile.setuID(empBean.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		return empBean;
	}

	public EmployeeJpaRepository getEmployeeJpaRepository() {
		return employeeJpaRepository;
	}

	public void setEmployeeJpaRepository(final EmployeeJpaRepository employeeJpaRepository) {
		this.employeeJpaRepository = employeeJpaRepository;
	}

	public EmployeeServiceMapper getEmployeeServiceMapper() {
		return employeeServiceMapper;
	}

	public void setEmployeeServiceMapper(final EmployeeServiceMapper employeeServiceMapper) {
		this.employeeServiceMapper = employeeServiceMapper;
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getEmployeeData(final Long deptId, final Long locId, final Long designId,
			final Long orgid,final String isDeleted) {
		List<Employee> employeeEntity = null;

		if ((locId != null) && (designId != null) && (!isDeleted.isEmpty())) {
			//If All Field Selected Then Execute This....
			employeeEntity = employeeJpaRepository.findEmployeeData(deptId, locId, designId, orgid,isDeleted);
		} else if ((locId == null) && (designId == null) && (isDeleted.isEmpty())) {
			//If Only Department Id Selected Then Execute This...
			employeeEntity = employeeJpaRepository.findEmployeeData(deptId, orgid);
		} else if ((locId == null) && (isDeleted.isEmpty())  && (designId != null)) {
			//If Designation Is And Department Id Selected Then Execute This....
			employeeEntity = employeeJpaRepository.findEmployeeDatabyDesign(deptId, designId, orgid);
		} else if ((locId != null) && (designId == null) && (isDeleted.isEmpty())) {
			//If Location Id And Department Id Is Selected Then Execute This...
			employeeEntity = employeeJpaRepository.findEmployeeDataByLocID(deptId, locId, orgid);
		}else if((locId != null) && (!isDeleted.isEmpty()) && (designId == null) ) {
			//If Department Id,Location Id,Status Is Selected Then Execute This...
			employeeEntity = employeeJpaRepository.findEmployeeDataByLocIDAndDeletedFlag(deptId, locId, orgid, isDeleted);
		}else if((!isDeleted.isEmpty())  && (designId != null) && (locId == null)){	
			//If Department Id,Designation Id,Status Is Selected Then Execute This...
			employeeEntity = employeeJpaRepository.findEmployeeDatabyDesignAndDeletedFlag(deptId, designId, orgid, isDeleted);
		}else if((locId == null) && (designId == null) && (!isDeleted.isEmpty())) {
			//If Department Id,Status Is Selected Then Execute This...
			employeeEntity = employeeJpaRepository.findEmployeeByDeptIdAndDeletedFlag(deptId, orgid, isDeleted);
		}else if((locId != null) && (designId != null) && (isDeleted.isEmpty())) {
			//If All Field Selected Except Status Then Execute This....
			employeeEntity = employeeJpaRepository.findEmployeeDataByDeptIdAndDesgIdAndLocId(deptId, locId, designId, orgid);
		}
		final List<EmployeeBean> beans = new ArrayList<>();

		for (final Employee empEntity : employeeEntity) {

			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));

		}
		return beans;

	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public EmployeeBean updateEmployee(final EmployeeBean employee, final String directry,
			final FileNetApplicationClient filenetClient) {
		final Employee employeeEntity = employeeJpaRepository.findOne(employee.getEmpId());

		List<File> list = null;
		if ((FileUploadUtility.getCurrent().getFileMap().entrySet() != null)
				&& !FileUploadUtility.getCurrent().getFileMap().entrySet().isEmpty()) {
			for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
				list = new ArrayList<>(entry.getValue());
				final Iterator<File> setFilesItr = entry.getValue().iterator();
				String tempDirPath = MainetConstants.operator.EMPTY;
				while (setFilesItr.hasNext()) {
					final File file = setFilesItr.next();
					tempDirPath = directry + MainetConstants.FILE_PATH_SEPARATOR + employee.getEmpId().toString()
							+ MainetConstants.FILE_PATH_SEPARATOR + entry.getKey().toString();

					if ((entry.getKey().longValue() == 0) && (file != null)) {
						employee.setEmpphotoPath(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
					} else {
						if (employeeEntity.getEmpphotopath() != null)
							employee.setEmpphotoPath(employeeEntity.getEmpphotopath());
					}
					if ((entry.getKey().longValue() == 1) && (file != null)) {
						employee.setScansignature(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
					} else {
						if (employeeEntity.getScansignature() != null)
							employee.setScansignature(employeeEntity.getScansignature());
					}
					if ((entry.getKey().longValue() == 2) && (file != null)) {
						employee.setEmpuiddocPath(tempDirPath);
						employee.setEmpUidDocName(file.getName());
					} else {
						if (employeeEntity.getEmpuiddocpath() != null && employeeEntity.getEmpUidDocName() != null) {
							employee.setEmpuiddocPath(employeeEntity.getEmpuiddocpath());
							employee.setEmpUidDocName(employeeEntity.getEmpUidDocName());
						}
					}

					try {
						filenetClient.uploadFileList(list, tempDirPath);
					} catch (final Exception e) {
						e.printStackTrace();
						return employee;
					}
				}
			}
		} else {

			employee.setEmpphotoPath(employeeEntity.getEmpphotopath());
			employee.setScansignature(employeeEntity.getScansignature());
			employee.setEmpuiddocPath(employeeEntity.getEmpuiddocpath());
			employee.setEmpUidDocName(employeeEntity.getEmpUidDocName());
		}
		flushServerFolder();

		if (employeeEntity != null) {
			employee.setDsgid(employeeEntity.getDesignation().getDsgid());
			employee.setDpDeptid(Long.valueOf(employeeEntity.getTbDepartment().getDpDeptid()));
			employee.setDepid(employeeEntity.getTbLocationMas().getLocId());
			employee.setEmpisecuritykey(employeeEntity.getEmpisecuritykey());
			employee.setAddFlag(employeeEntity.getAddFlag());
			employee.setAutBy(employeeEntity.getAutBy());
			employee.setAutDate(employeeEntity.getAutDate());
			employee.setAuthStatus(employeeEntity.getAuthStatus());
			employee.setAutMob(employeeEntity.getAutMob());
			employee.setCentraleno(employeeEntity.getCentraleno());
			employee.setEmplType(employeeEntity.getEmplType());
			employee.setEmpCorAdd1(employeeEntity.getEmpCorAdd1());
			employee.setEmpCorAdd2(employeeEntity.getEmpCorAdd2());
			employee.setEmpCorPincode(employeeEntity.getEmpCorPincode());
			//employee.setEmppayrollnumber(employeeEntity.getEmppayrollnumber());
			employee.setAddFlag(employeeEntity.getAddFlag());
			employee.setEmpnew(employeeEntity.getEmpnew());
			employee.setLmoddate(new Date());
			employee.setOrgid(Long.valueOf(employeeEntity.getOrganisation().getOrgid()));
			employee.setUpdatedBy(Long.valueOf(UserSession.getCurrent().getEmployee().getEmpId()));
			employee.setUpdatedDate(new Date());
			employee.setLgIpMac(employeeEntity.getLgIpMac());

			employee.setIsuploaded(employeeEntity.getIsuploaded());
			if (employee.getModeFlag().equals(MainetConstants.Common_Constant.YES)
					&& (employee.getUpdatelogin() != null)
					&& employee.getUpdatelogin().equals(MainetConstants.Common_Constant.YES)) {
				employee.setEmppassword(Utility.encryptPassword(employee.getEmploginname(), employee.getNewPassword()));
			} else {
				employee.setEmppassword(employeeEntity.getEmppassword());
			}
		}
		if (employee.getIsEmpPhotoDeleted().equals(MainetConstants.Common_Constant.YES)
				&& (FileUploadUtility.getCurrent().getFileMap().get(0) == null)) {
			employee.setEmpphotoPath(null);
		}
		employeeServiceMapper.mapEmployeeToEmployeeEntity(employee, employeeEntity);
		//employeeEntity.setIsDeleted(MainetConstants.IsDeleted.ZERO);
		if(employee.getToDateActive() != null)
			employeeEntity.setTodateActive(UtilityService.convertStringDateToDateFormat(employee.getToDateActive()));
		if(employee.getMobUpdateFlag().equals("D")) {
			employeeEntity.setValidFormDate(new Date());
			employeeEntity.setEmppassword(Utility.encryptPassword(employee.getEmploginname(), employee.getNewPassword()));
		}
		final Employee employeeEntitySaved = employeeJpaRepository.save(employeeEntity);

		EmployeeHistory emp_hist = new EmployeeHistory();
		emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
		auditService.createHistory(employeeEntitySaved, emp_hist);

		final EmployeeBean empBean = employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntitySaved);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(empBean.getEmpname());
		uProfile.setLastName(empBean.getEmplname());
		uProfile.setPwd(empBean.getEmppassword());
		uProfile.setRole(empBean.getGmid().toString());
		uProfile.setuID(empBean.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		/**
		 * it used to push data to GRP environment if employee posting flag is enable.
		 * flag is maintained in serviceConfiguration.properties file.
		 */

		// set description details
		empBean.setOrgName(employee.getOrgName());
		empBean.setLocation(employee.getLocation());
		empBean.setDesignName(employee.getDesignName());
		empBean.setDeptName(employee.getDeptName());

		// get group code
		GroupMaster groupMaster = groupMasterService.findByGmId(employee.getGmid(), employee.getOrgid());
		empBean.setGrCode(groupMaster.getGrCode());
		employeeProvisionService.updateEmployee(empBean);

		final SMSAndEmailDTO dto = new SMSAndEmailDTO();
		dto.setEmail(employee.getEmpemail());
		dto.setMobnumber(employee.getEmpmobno());
		dto.setUserName(employee.getEmploginname());
		dto.setAppName(employee.getEmpname() + " " + employee.getEmplname());
		dto.setOrganizationName(employeeEntitySaved.getOrganisation().getONlsOrgname());
		int langId = Utility.getDefaultLanguageId(employeeEntity.getOrganisation());
		// Added Changes As per told by Rajesh Sir For Sms and Email
		dto.setUserId(employee.getEmpId());
		ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER,
				MainetConstants.SMS_EMAIL_URL.REGISTRATION, PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto,
				employeeEntity.getOrganisation(), langId);

		return empBean;

	}

	public void flushServerFolder() {
		try {
			final String path = FileUploadUtility.getCurrent().getExistingFolderPath();
			if (path != null) {
				final File cacheFolderStructure = new File(FileUploadUtility.getCurrent().getExistingFolderPath());
				FileUtils.deleteDirectory(cacheFolderStructure);
			}
		} catch (final Throwable ex) {
			throw new FrameworkException("Exception while flush server folder :", ex);
		}
	}
	
	/*
	@Override
	@Transactional
	@WebMethod(exclude = true)
	public EmployeeBean updateMobileEmployee(final EmployeeBean employee, final String directry,
			final FileNetApplicationClient filenetClient) {
		final Employee employeeEntity = employeeJpaRepository.findOne(employee.getEmpId());

		List<File> list = null;
		if ((FileUploadUtility.getCurrent().getFileMap().entrySet() != null)
				&& !FileUploadUtility.getCurrent().getFileMap().entrySet().isEmpty()) {
			for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
				list = new ArrayList<>(entry.getValue());
				final Iterator<File> setFilesItr = entry.getValue().iterator();
				String tempDirPath = MainetConstants.operator.EMPTY;
				while (setFilesItr.hasNext()) {
					final File file = setFilesItr.next();
					tempDirPath = directry + MainetConstants.FILE_PATH_SEPARATOR + employee.getEmpId().toString()
							+ MainetConstants.FILE_PATH_SEPARATOR + entry.getKey().toString();

					if ((entry.getKey().longValue() == 0) && (file != null)) {
						employee.setEmpphotoPath(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
					} else {
						if (employeeEntity.getEmpphotopath() != null)
							employee.setEmpphotoPath(employeeEntity.getEmpphotopath());
					}
					if ((entry.getKey().longValue() == 1) && (file != null)) {
						employee.setScansignature(tempDirPath + MainetConstants.FILE_PATH_SEPARATOR + file.getName());
					} else {
						if (employeeEntity.getScansignature() != null)
							employee.setScansignature(employeeEntity.getScansignature());
					}
					if ((entry.getKey().longValue() == 2) && (file != null)) {
						employee.setEmpuiddocPath(tempDirPath);
						employee.setEmpUidDocName(file.getName());
					} else {
						if (employeeEntity.getEmpuiddocpath() != null && employeeEntity.getEmpUidDocName() != null) {
							employee.setEmpuiddocPath(employeeEntity.getEmpuiddocpath());
							employee.setEmpUidDocName(employeeEntity.getEmpUidDocName());
						}
					}

					try {
						filenetClient.uploadFileList(list, tempDirPath);
					} catch (final Exception e) {
						e.printStackTrace();
						return employee;
					}
				}
			}
		} else {

			employee.setEmpphotoPath(employeeEntity.getEmpphotopath());
			employee.setScansignature(employeeEntity.getScansignature());
			employee.setEmpuiddocPath(employeeEntity.getEmpuiddocpath());
			employee.setEmpUidDocName(employeeEntity.getEmpUidDocName());
		}
		flushServerFolder();

		if (employeeEntity != null) {
			employee.setDsgid(employeeEntity.getDesignation().getDsgid());
			employee.setDpDeptid(Long.valueOf(employeeEntity.getTbDepartment().getDpDeptid()));
			employee.setDepid(employeeEntity.getTbLocationMas().getLocId());
			employee.setEmpisecuritykey(employeeEntity.getEmpisecuritykey());
			employee.setAddFlag(employeeEntity.getAddFlag());
			employee.setAutBy(employeeEntity.getAutBy());
			employee.setAutDate(employeeEntity.getAutDate());
			employee.setAuthStatus(employeeEntity.getAuthStatus());
			employee.setAutMob(employeeEntity.getAutMob());
			employee.setCentraleno(employeeEntity.getCentraleno());
			employee.setEmplType(employeeEntity.getEmplType());
			employee.setEmpCorAdd1(employeeEntity.getEmpCorAdd1());
			employee.setEmpCorAdd2(employeeEntity.getEmpCorAdd2());
			employee.setEmpCorPincode(employeeEntity.getEmpCorPincode());
			employee.setEmppayrollnumber(employeeEntity.getEmppayrollnumber());
			employee.setAddFlag(employeeEntity.getAddFlag());
			employee.setEmpnew(employeeEntity.getEmpnew());
			employee.setLmoddate(new Date());
			employee.setOrgid(Long.valueOf(employeeEntity.getOrganisation().getOrgid()));
			employee.setUpdatedBy(Long.valueOf(UserSession.getCurrent().getEmployee().getEmpId()));
			employee.setUpdatedDate(new Date());
			employee.setLgIpMac(employeeEntity.getLgIpMac());

			employee.setIsuploaded(employeeEntity.getIsuploaded());
			if (employee.getModeFlag().equals(MainetConstants.Common_Constant.YES)
					&& (employee.getUpdatelogin() != null)
					&& employee.getUpdatelogin().equals(MainetConstants.Common_Constant.YES)) {
				employee.setEmppassword(Utility.encryptPassword(employee.getEmploginname(), employee.getNewPassword()));
			} else {
				employee.setEmppassword(employeeEntity.getEmppassword());
			}
		}
		if (employee.getIsEmpPhotoDeleted().equals(MainetConstants.Common_Constant.YES)
				&& (FileUploadUtility.getCurrent().getFileMap().get(0) == null)) {
			employee.setEmpphotoPath(null);
		}
		employeeServiceMapper.mapEmployeeToEmployeeEntity(employee, employeeEntity);
		//employeeEntity.setIsDeleted(MainetConstants.IsDeleted.ZERO);
		if(employee.getToDateActive() != null)
			employeeEntity.setTodateActive(UtilityService.convertStringDateToDateFormat(employee.getToDateActive()));
		final Employee employeeEntitySaved = employeeJpaRepository.save(employeeEntity);

		EmployeeHistory emp_hist = new EmployeeHistory();
		emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
		auditService.createHistory(employeeEntity, emp_hist);

		final EmployeeBean empBean = employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity);

		final UserProfile uProfile = new UserProfile();
		uProfile.setFirstName(empBean.getEmpname());
		uProfile.setLastName(empBean.getEmplname());
		uProfile.setPwd(empBean.getEmppassword());
		uProfile.setRole(empBean.getGmid().toString());
		uProfile.setuID(empBean.getEmploginname());
		uProfile.setUserType(MainetConstants.Common_Constant.DELETE_FLAG);

		ldapManager.updateUser(uProfile);

		*//**
		 * it used to push data to GRP environment if employee posting flag is enable.
		 * flag is maintained in serviceConfiguration.properties file.
		 *//*

		// set description details
		empBean.setOrgName(employee.getOrgName());
		empBean.setLocation(employee.getLocation());
		empBean.setDesignName(employee.getDesignName());
		empBean.setDeptName(employee.getDeptName());

		// get group code
		GroupMaster groupMaster = groupMasterService.findByGmId(employee.getGmid(), employee.getOrgid());
		empBean.setGrCode(groupMaster.getGrCode());
		employeeProvisionService.updateEmployee(empBean);

		final SMSAndEmailDTO dto = new SMSAndEmailDTO();
		dto.setEmail(employee.getEmpemail());
		dto.setMobnumber(employee.getEmpmobno());
		dto.setUserName(employee.getEmploginname());
		dto.setAppName(employee.getEmpname() + " " + employee.getEmplname());
		dto.setOrganizationName(employeeEntitySaved.getOrganisation().getONlsOrgname());
		int langId = Utility.getDefaultLanguageId(employeeEntity.getOrganisation());
		// Added Changes As per told by Rajesh Sir For Sms and Email
		dto.setUserId(employee.getEmpId());
		ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER,
				MainetConstants.SMS_EMAIL_URL.REGISTRATION, PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto,
				employeeEntity.getOrganisation(), langId);

		return empBean;

	}*/

	@Override
	@WebMethod(exclude = true)
	public void deleteEmployee(final Long empid, final Long orgId) {
		employeeJpaRepository.deleteEmployee(empid, orgId);
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getRegisterdMobile(final String empmobno, final Long orgId) {
		List<Employee> employeeEntity = null;
		employeeEntity = employeeJpaRepository.getRegisterdMobile(empmobno, orgId);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee empEntity : employeeEntity) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));
		}
		return beans;
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getRegisterdEmail(final String empemail, final Long orgId) {
		List<Employee> employeeEntity = null;
		employeeEntity = employeeJpaRepository.getRegisterdEmail(empemail, orgId);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee empEntity : employeeEntity) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));
		}
		return beans;
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getRegisterdLoginName(final String emploginname, final Long orgId) {
		List<Employee> employeeEntity = null;
		employeeEntity = employeeJpaRepository.getRegisterdLoginName(emploginname, orgId);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee empEntity : employeeEntity) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));
		}
		return beans;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.abm.mainetservice.web.masters.employee.business.service.EmployeeService
	 * #getGroupList(long)
	 */
	@Override
	@WebMethod(exclude = true)
	public Map<Long, String> getGroupList(final long orgid) {
		List<GroupMaster> grpEntity = null;
		grpEntity = employeeJpaRepository.getGroupList(orgid);
		final Map<Long, String> list = new LinkedHashMap<>();

		if ((grpEntity != null) && !grpEntity.isEmpty()) {
			for (final GroupMaster mas : grpEntity) {
				list.put(mas.getGmId(), mas.getGrCode());
			}

		}
		return list;
	}

	@Override
	@WebMethod(exclude = true)
	public List<GroupMaster> getGroupDataList(final long orgid) {
		final List<GroupMaster> grpEntity = employeeJpaRepository.getGroupList(orgid);
		return grpEntity;
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getAllEmployee(final Long orgId) {
		final List<Employee> entities = employeeJpaRepository.getAllEmployee(orgId);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee employeeEntity : entities) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity));
		}
		return beans;
	}

	@Override
	@WebMethod(exclude = true)
	public int validateEmployee(final String emploginname, final Long orgid) {
		int empCounter = 0;
		final Long count = employeeJpaRepository.validateEmployee(emploginname, orgid);
		if (count != null) {
			empCounter = count.intValue();
		}
		return empCounter;
	}

	@Override
	@WebMethod(exclude = true)
	public List<Object[]> getAllEmployeeNames(final Long orgId) {
		final List<Object[]> entities = employeeJpaRepository.getAllEmployeeNames(orgId);
		return entities;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.abm.mainetservice.web.masters.employee.business.service.EmployeeService
	 * #findAllEmpByDept(java.lang.Long, java.lang.Long)
	 */
	@Override
	@Transactional(readOnly = true)
	@GET
	@Produces(value = { MediaType.APPLICATION_JSON_VALUE })
	@Path(value = "/employee/orgId/{orgId}")
	public List<Object[]> findAllEmpByOrg(@PathParam("orgId") final Long orgId) {
		final List<Object[]> entities = employeeJpaRepository.findAllEmpByOrg(orgId);
		return entities;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.abm.mainetservice.web.masters.employee.business.service.EmployeeService
	 * #findAllEmployeeByLocation(com.abm.mainetservice.web.common.entity.
	 * LocationMasEntity)
	 */
	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Employee> findAllEmployeeByLocation(final Long locId) {
		return employeeJpaRepository.findAllEmployeeByLocation(locId);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Long> findAllEmployeeByLocation(final Set<Long> locIds) {
		return employeeJpaRepository.findAllEmployeeByLocation(locIds);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Object[]> getAllEmpByDesignation(final Long desgId, final Long orgId) {
		final List<Object[]> empList = employeeJpaRepository.getAllEmpByDesignation(desgId, orgId);
		return empList;
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Employee> findAllEmployeeByDept(final Long orgId, final Long deptId) {
		return employeeJpaRepository.findAllEmployeeByDept(orgId, deptId);
	}

	@Override
	@WebMethod(exclude = true)
	public LocationMasEntity findEmployeeLocation(final String empName, final Long orgId) {
		final Employee employeeEntity = employeeJpaRepository.findEmployeeByName(empName, orgId);
		if (employeeEntity != null) {
			return employeeEntity.getTbLocationMas();
		} else {
			return null;
		}
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getAllEmployeeWithLoggedInEmployeeNotPresent(final Long orgId, final Long empId) {
		final List<Employee> entities = employeeJpaRepository.getAllEmployeeWithLoggedInEmployeeNotPresent(orgId,
				empId);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee employeeEntity : entities) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity));
		}
		return beans;
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Employee> getByGmId(final Long gmId) {
		return employeeJpaRepository.getByGmId(gmId);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Employee> getByGmId(final List<Long> gmIds) {
		return employeeJpaRepository.getByGmId(gmIds);
	}

	@Override
	@WebMethod(exclude = true)
	public Employee findEmployeeById(final Long empId) {
		final Employee employeeEntity = employeeJpaRepository.findOne(empId);
		return employeeEntity;
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Object[]> findAllEmpByLocation(final Long orgId, final Long deptId, final List<Long> locationId) {
		return employeeJpaRepository.findAllEmpByLocation(orgId, deptId, locationId);
	}

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<Object[]> findAllRoleByLocation(final Long orgId, final Long deptId, final List<Long> locationId) {
		return employeeJpaRepository.findAllRoleByLocation(orgId, deptId, locationId);
	}

	@Override
	@WebMethod(exclude = true)
	public List<Object[]> findActiveEmployeeByDeptId(final long deptId, final long orgId) {
		return employeeJpaRepository.findActiveEmployeeByDeptId(deptId, orgId);
	}

	@Override
	@WebMethod(exclude = true)
	public String generateNewPassword(final int newPasswordLength) {
		return UtilityService.generateRandomNumericCode(newPasswordLength);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public Employee setAdminEmployeePassword(final String mobile, final String newPassword, final Employee userId) {
		Employee updateEmployee = null;
		final List<Employee> employeeList = employeeDAO.getEmployeeByEmpMobileNo(mobile,
				UserSession.getCurrent().getOrganisation(), MainetConstants.IsDeleted.ZERO);
		if (employeeList != null) {
			final Date date = new Date();
			for (final Employee employee : employeeList) {
				if (employee.getEmplType() == null) {
					employee.setAutMob(MainetConstants.Common_Constant.YES);
					employee.setUpdatedDate(date);
					employee.setUpdatedBy(userId.getUserId());
					employee.setEmppassword(Utility.encryptPassword(employee.getEmploginname(), newPassword));
					updateEmployee = employeeDAO.saveEmployee(employee);
				}
			}
		} else {
			return updateEmployee;
		}
		return updateEmployee;
	}

	@Override
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByMobileNo(final String mobileNo, final Long orgId) {
		final List<Employee> employee = employeeJpaRepository.validateEmpMobileNo(mobileNo, orgId);
		return employee;
	}

	@Override
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByUid(final String uid, final Long orgId) {
		final List<Employee> employee = employeeJpaRepository.validateEmpUid(uid, orgId);
		return employee;
	}

	@Override
	@WebMethod(exclude = true)
	public List<Employee> getEmployeeByPancardNo(final String pancardNo, final Long orgId) {
		final List<Employee> employee = employeeJpaRepository.validateEmpPancardNo(pancardNo, orgId);
		return employee;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public int getEmployeeByLocation(Long orgId, Long locId) {
		return employeeJpaRepository.getEmpByLocation(orgId, locId);
	}

	@Override
	@WebMethod(exclude = true)
	public List<Employee> findEmpList(final long orgId) {
		return employeeJpaRepository.getEmpList(orgId);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<Employee> findMappedEmployeeLevel1(final Long empId, final Long orgId, final Long dpDeptid) {
		return employeeDAO.findMappedEmployeeLevel1(empId, orgId, dpDeptid);
	}

	@Override
	@WebMethod(exclude = true)
	public int getTotalEmployeeCountByRoles(List<Long> roleIds, Long orgId) {
		return employeeDAO.getTotalEmployeeCountByRoles(roleIds, orgId);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public boolean updateEmpDetails(Employee emp) {
		return employeeDAO.updateEmpDetails(emp);
	}

	@Override
	@WebMethod(exclude = true)
	public List<Employee> getEmpDetailListByEmpIdList(List<Long> empIds, Long orgId) {
		return employeeJpaRepository.getEmpDetailListByEmpIdList(orgId, empIds);
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getAllActiveEmployee() {
		final List<Employee> entities = employeeJpaRepository.getAllActiveEmployee();
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee employeeEntity : entities) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity));
		}
		return beans;
	}

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getActiveEmployeeByEmpMobileNo(String empMobileNo) {
		final List<Employee> entities = employeeJpaRepository.getActiveEmployeeByEmpMobileNo(empMobileNo);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee employeeEntity : entities) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(employeeEntity));
		}
		return beans;
	}

	@Override
	@WebMethod(exclude = true)
	public Employee findEmployeeByIdAndOrgId(Long empId, Long orgId) {
		return employeeJpaRepository.findEmployeeByIdAndOrgId(empId, orgId);
	}

	/*
	 * getting location wise counter list...method added by manish
	 * chaurasiya-20-06-2019
	 */
	@Override
	@Transactional(readOnly = true)
	public List<LookUp> getCounterListByLocId(Long locId) {
		List<LookUp> counterLookUp = new ArrayList<>(0);
		List<Object[]> counterList = employeeJpaRepository.getCounterListByLocId(locId);
		if (counterList != null && !counterList.isEmpty()) {
			counterList.forEach(counter -> {
				LookUp counterDto = new LookUp();
				counterDto.setLookUpId(Double.valueOf(counter[0].toString()).longValue());
				counterDto.setLookUpCode(counter[1].toString());
				counterLookUp.add(counterDto);
			});
		}
		return counterLookUp;
	}

	@Override
	@Transactional(readOnly = true)
	public String getCounterName(Long ccId) {
		String counterName = MainetConstants.BLANK;
		Object result = employeeJpaRepository.getCounterNameByCcId(ccId);
		if (result != null) {
			counterName = result.toString();
		}
		return counterName;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public boolean updateLockedUser(EmployeeBean employee) {
		Integer updateStatus = 0;
		updateStatus = employeeJpaRepository.updateLockUser(employee.getEmpId(), employee.getOrgid(),
				employee.getLockDate(), employee.getLockUnlock(), employee.getLoggedInAttempt(),
				employee.getEmploginname(),employee.getLoggedIn(),employee.getEmpisecuritykey());
		if (updateStatus > 0) {
			return true;
		} else {
			return false;
		}

	}
	
	// Added by Vidyesh Vanmali on 19-06-2019
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public List<Employee> getEmployeeListByEmpIdAndOrgId(long empId, long orgId) {
        List<Employee> employeeList = employeeJpaRepository.getEmployeeListByEmpIdAndOrgId(empId, orgId);
        return employeeList;
    }

    // Added by Vidyesh Vanmali on 19-06-2019
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public List<Employee> getEmployeeListByGmIdAndOrgId(long gmId, long orgId) {
        List<Employee> employeeList = employeeJpaRepository.getEmployeeListByGmIdAndOrgId(gmId, orgId);
        return employeeList;
    }

	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean> getEmployeeDesgBy(Long locId, Long designId, Long orgid) {
		
		List<Employee> employeeEntity = null;
		employeeEntity=	employeeJpaRepository.findEmployeeDatabyDesg(designId, locId, orgid);
		final List<EmployeeBean> beans = new ArrayList<>();
		for (final Employee empEntity : employeeEntity) {
			beans.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));
		}
		return beans;
	}

	@Override
	@Transactional
	public String findEmployeeSessionId(Long empId, String flag) {
		return employeeDAO.findEmployeeSessionId(empId, flag);
	}

	@Override
	@WebMethod(exclude = true)
	public List<GroupMaster> getGroupDataList(final long orgid, final long deptId) {
		final List<GroupMaster> grpEntity = employeeJpaRepository.getGroupList(orgid, deptId);
		return grpEntity;
	}

	@Override
	@Transactional(rollbackForClassName = { "SQLException" })
	public synchronized void updateEmployeeLoggedInFlag(String no, String sessionId) {
	    Employee employee =employeeDAO.getEmployeeBySessionId(sessionId);
	    //employeeDAO.updateEmployeeLoggedInFlag(no, sessionId);
	    if(employee !=null) {
	    employee.setLoggedIn(MainetConstants.Common_Constant.NO);
	    employee.setLogoutTime(new Date());
            employeeDAO.setEmployeeLoggedInFlag(employee);
            
            EmployeeHistory emp_hist = new EmployeeHistory();                       
            emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
            auditService.createHistory(employee, emp_hist);
	    }
	    
	}

	/*@Override
	public List<Employee> getEmployeeListbyDesgnsShortCodes(Long locId, List<String> desgnShrtCodeList, Long orgid) {
		 List<Employee> employeeList =  employeeJpaRepository.getEmployeeListbyDesgnsShortCodes(desgnShrtCodeList, locId, orgid);
	     return employeeList;
	}*/
	@Override
	@WebMethod(exclude = true)
	public List<EmployeeBean>  getEmployeeListbyDesgnsShortCodes(Long locId, List<String> desgnShrtCodeList, Long orgid) {
		 List<Employee> employeeList =  employeeJpaRepository.getEmployeeListbyDesgnsShortCodes(desgnShrtCodeList, locId, orgid);
		 final List<EmployeeBean> empList = new ArrayList<>();
		 for (final Employee empEntity : employeeList) {
			 empList.add(employeeServiceMapper.mapEmployeeEntityToEmployee(empEntity));
			}
	     return empList;
	}
	
	@Scheduled(cron="0 55 23 ? * ?")
	//@Scheduled(cron="*/5 * * * * ?")
	@Transactional
	public void ShedulerToUpdateEmployeeStatus() {
	   //0 15,45 13 ? 6 Tue
	    logger.info("Fixed delay task");
	    Date todayDate=new Date();
	    List<Employee> employeeList=new ArrayList<Employee>();
	   List<Employee> employees = employeeJpaRepository.getAllActiveEmployeeWithTodateActive();
	   List<Long> empids=new ArrayList();
	   
	   employees.forEach(employee ->{
		   SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		   try {
			  
			Date today2 = sdf.parse(sdf.format(todayDate));
			Date toDateActive = sdf.parse(sdf.format(employee.getTodateActive()));
			logger.info("Fixed delay task in foreach SimpleDateFormat toDateActive ="+ toDateActive +" and today2 date "+ today2 +" result "+ toDateActive.after(today2));
		
		 /*  logger.info("Fixed delay task in foreach"+employee.getTodateActive() +" and today date "+ todayDate);
		   logger.info("Fixed delay task in foreach with todayDate boolean value = " + todayDate.after(employee.getTodateActive()));
		   logger.info("Fixed delay task in foreach with TodateActive boolean value = " + employee.getTodateActive().after(todayDate));*/
		   if( !toDateActive.after(today2) ) {
			   logger.info("ShedulerToUpdateEmployeeStatus method = " + employee.getEmployeeNo() +" end "+ employee.getEmpId());
			   logger.info("Fixed delay task in foreach in if = " + employees.size());
			   //employee.setIsDeleted("1");
			  // employeeList.add(employee); 
			   empids.add(employee.getEmpId());
		   }
		   } catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	   });
       //employeeJpaRepository.save(employeeList);
	   if(empids.size() >0)
	   employeeJpaRepository.updateEmpStatus(empids);
	
	}

    @Override
    @POST
    @Transactional(readOnly = true)
    @Produces(value = { MediaType.APPLICATION_JSON_VALUE })
    @Path(value = "/employee/gmId/{gmId}/orgId/{orgId}")
    public List<Long> getEmployeeIdListByGmIdAndOrgId(@PathParam("gmId")Long gmId,@PathParam("orgId") Long orgId) {        
        return employeeJpaRepository.getEmployeeIdListByGmIdAndOrgId(gmId,orgId);
    }
	
	@Override
	@WebMethod(exclude = true)
	public int validateEmployeeCounterId(final Long counterId) {
		int empCounter = 0;
		final Long count = employeeJpaRepository.validateEmployeeCounterId(counterId);
		if (count !=null) {
			empCounter = count.intValue();
		}
		return empCounter;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public void updateMobiHist(EmployeeBean employee) {
		Employee employeeEntity = new Employee();
		
		
		//
		employeeServiceMapper.mapEmployeeToEmployeeEntity(employee, employeeEntity);
		
		
		//employeeEntity.setEmpmobno(employee.getOldMobNo().trim());
		employeeEntity.setLmodDate(new Date());
		employeeEntity.setIsDeleted(MainetConstants.IsDeleted.ZERO);
		employee.setEmpmobno(employee.getOldMobNo().trim());
		
		/*employeeEntity.setEmpphotopath(employee.getEmpphotoPath());
		employeeEntity.setEmpUidDocName(employee.getEmpUidDocName());
		employeeEntity.setEmpuiddocpath(employee.getEmpuiddocPath());*/
		
		EmployeeHistory emp_hist = new EmployeeHistory();
		Department department=null;
		
		Department dept= new Department();
		dept.setDpDeptid(employee.getDpDeptid());
		
	    emp_hist.setTbDepartment(dept);
	    
	    Designation designation =null;
	    Designation desig =new Designation();
	    desig.setDsgid(employee.getDsgid());
	    emp_hist.setDesignation(desig);
	    
	    LocationMasEntity locationMasEntity  =null;
	    LocationMasEntity loc= new LocationMasEntity();
	    loc.setLocId(employee.getLocId());
	    emp_hist.setTbLocationMas(loc);
	    emp_hist.setEmpuiddocpath(employee.getEmpuiddocPath());
	    
	    Organisation organisation=null;
	    Organisation org=new Organisation();
	    org.setOrgid(employee.getOrgid());
	    emp_hist.setOrganisation(org);
	    
	    emp_hist.setEmppiservername(employee.getLgIpMacUpd());
	    
	    
	 
	    
		emp_hist.setValidToDate(new Date());
	
		emp_hist.setStatus(MainetConstants.InsertMode.UPDATE.getStatus());
        auditService.createHistory(employee, emp_hist);
        
      
      }
/*
	@Override
	public EmployeeBean updateMobileEmployee(EmployeeBean employee, String directry,
			FileNetApplicationClient filenetClient) {
		// TODO Auto-generated method stub,
		return null;
	}*/

    @Override
    @Transactional(readOnly=true)
    public Employee getEmployeeByPayrollNumber(String payRollNumber) {
        return employeeJpaRepository.findbyEmppayrollnumber(payRollNumber);
    }
    
    @Override
    @Transactional(readOnly=true)
	public List<EmployeeDTO> getActiveCRCEmployees(Long locId, String grCode, Long orgId) {
		final List<EmployeeDTO> empList = new ArrayList<>();
		List<Object[]> employeeList = employeeJpaRepository.findActiveCRCEmployees(locId, grCode, orgId);
		if (employeeList != null) {
			for (Object[] row : employeeList) {
	            EmployeeDTO emp = new EmployeeDTO();
	            emp.setEmployeeNo(row[0] != null ? row[0].toString() : null);
	            emp.setEmpname(row[1] != null ? row[1].toString() : null);
	            emp.setEmpLName(row[2] != null ? row[2].toString() : null);
	            emp.setEmploginname(row[3] != null ? row[3].toString() : null);
	            emp.setStatusIS(row[4] != null ? row[4].toString() : null);
	            emp.setEmppayrollnumber(row[5] != null ? row[5].toString() : null);
	            empList.add(emp);
	        }
		}
		return empList;
	}
    
    @Override
    @Transactional
    public void updateClientId(String empNo, String clientId){
    	employeeJpaRepository.updateClientId(empNo, clientId);
    }
    
    @Override
	@WebMethod(exclude = true)
	public int validateClientId(final String empClientId, final Long orgid) {
		int empCounter = 0;
		final Long count = employeeJpaRepository.validateClientId(empClientId, orgid);
		if (count != null) {
			empCounter = count.intValue();
		}
		return empCounter;
	}
}
