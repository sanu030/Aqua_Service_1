package com.abm.mainet.common.master.repository;

import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.GroupMaster;

/**
 * Repository : Employee.
 */
public interface EmployeeJpaRepository extends PagingAndSortingRepository<Employee, Long> {

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ " and e.designation.dsgid =:designId  and e.tbLocationMas.locId =:locId and e.isDeleted=:isDeleted ") //and e.isDeleted='0'
    List<Employee> findEmployeeData(@Param("deptId") Long deptId,
            @Param("locId") Long locId, @Param("designId") Long designId,
            @Param("orgid") Long orgid,@Param("isDeleted") String isDeleted);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId ") // and e.isDeleted='0' 
    List<Employee> findEmployeeData(@Param("deptId") Long deptId,
            @Param("orgid") Long orgid);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ " and e.designation.dsgid =:designId ") //and e.isDeleted='0'
    List<Employee> findEmployeeDatabyDesign(@Param("deptId") Long deptId,
            @Param("designId") Long designId, @Param("orgid") Long orgid);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ "  and e.tbLocationMas.locId =:locId  ") //and e.isDeleted='0'
    List<Employee> findEmployeeDataByLocID(@Param("deptId") Long deptId,
            @Param("locId") Long locId, @Param("orgid") Long orgid);
	
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ "  and e.tbLocationMas.locId =:locId and e.isDeleted=:isDeleted") 
    List<Employee> findEmployeeDataByLocIDAndDeletedFlag(@Param("deptId") Long deptId,
            @Param("locId") Long locId, @Param("orgid") Long orgid,@Param("isDeleted") String isDeleted);
	
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ " and e.designation.dsgid =:designId and e.isDeleted=:isDeleted") 
    List<Employee> findEmployeeDatabyDesignAndDeletedFlag(@Param("deptId") Long deptId,
            @Param("designId") Long designId, @Param("orgid") Long orgid,@Param("isDeleted") String isDeleted);
	
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId and e.isDeleted=:isDeleted ") 
    List<Employee> findEmployeeByDeptIdAndDeletedFlag(@Param("deptId") Long deptId,
            @Param("orgid") Long orgid,@Param("isDeleted") String isDeleted);
	
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbDepartment.dpDeptid=:deptId "
			+ " and e.designation.dsgid =:designId  and e.tbLocationMas.locId =:locId ") //and e.isDeleted='0'
    List<Employee> findEmployeeDataByDeptIdAndDesgIdAndLocId(@Param("deptId") Long deptId,
            @Param("locId") Long locId, @Param("designId") Long designId,
            @Param("orgid") Long orgid);

	@Modifying
	@Transactional
	@Query("UPDATE Employee e set e.isDeleted='1' where e.organisation.orgid=:orgid and e.empId=:empid")
	void deleteEmployee(@Param("empid") Long empid, @Param("orgid") Long orgid);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.empmobno=:empmobno "
			+ "  and e.isDeleted='0' and e.emplType is null ")
    List<Employee> getRegisterdMobile(@Param("empmobno") String empmobno,
            @Param("orgid") Long orgid);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.empemail=:empemail "
			+ " and e.isDeleted='0' and e.emplType is null ")
    List<Employee> getRegisterdEmail(@Param("empemail") String empemail,
            @Param("orgid") Long orgid);

	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.emploginname=:emploginname "
			+ " and e.isDeleted='0' and e.emplType is null ")
    List<Employee> getRegisterdLoginName(
            @Param("emploginname") String emploginname,
            @Param("orgid") Long orgId);

	@Query("select rl from GroupMaster rl where rl.orgId.orgid=:orgid and rl.grStatus='A'")
	List<GroupMaster> getGroupList(@Param("orgid") long orgid);

	// ********************************************
	@Query("select bd from Employee bd where bd.organisation.orgid=:orgId ") // and bd.isDeleted ='0'
	List<Employee> getAllEmployee(@Param("orgId") Long orgId);

	@Query("select count(bd.empId) from Employee bd where bd.emploginname = :emploginname and bd.organisation.orgid=:orgId and bd.isDeleted ='0'")
    Long validateEmployee(@Param("emploginname") String emploginname,
            @Param("orgId") Long orgid);

	@Query("select e.empId,e.empname from Employee e  where e.organisation.orgid=:orgId")
	List<Object[]> getAllEmployeeNames(@Param("orgId") Long orgId);

	@Query("SELECT e.empname,e.empmname,e.emplname,e.empId,e.designation.dsgname "
			+ "FROM Employee e  WHERE e.organisation.orgid=?1 and e.isDeleted = '0' order by e.empname asc")
	List<Object[]> findAllEmpByOrg(Long orgId);

	@Query("SELECT employee"
			+ " FROM Employee employee WHERE employee.emploginname=:empName and employee.organisation.orgid=:orgid")
	Employee findEmployeeByName(@Param("empName") String empName, @Param("orgid") Long orgId);

	@Query("select e.empId,e.empname,e.empmname,e.emplname from Employee e  where e.organisation.orgid=:orgId and e.designation.dsgid=:desgId")
	List<Object[]> getAllEmpByDesignation(@Param("desgId") Long desgId, @Param("orgId") Long orgId);

	@Query("SELECT e FROM Employee e  WHERE e.organisation.orgid=?1 and  e.tbDepartment.dpDeptid =?2 and e.isDeleted = '0' order by e.empId asc")
	List<Employee> findAllEmployeeByDept(Long orgId, Long deptId);

	@Query("SELECT e FROM Employee e  WHERE e.tbLocationMas.locId =:locId")
	List<Employee> findAllEmployeeByLocation(@Param("locId") Long locId);

	/**
	 * This method will return all employees belonging in given list of locations
	 * 
     * @param locIds Set of location ID
	 * @return
	 */
	@Query("SELECT distinct e.empId FROM Employee e  WHERE e.tbLocationMas.locId in (:locIds) order by e.empId asc")
	List<Long> findAllEmployeeByLocation(@Param("locIds") Set<Long> locIds);

	@Query("select bd from Employee bd where bd.organisation.orgid=:orgId and bd.isDeleted ='0' and bd.empId not in (:empId)")
	List<Employee> getAllEmployeeWithLoggedInEmployeeNotPresent(@Param("orgId") Long orgId, @Param("empId") Long empId);

    @Query("SELECT employee"
            + " FROM Employee employee WHERE employee.isDeleted='0' and employee.gmid=:gmid")
	List<Employee> getByGmId(@Param("gmid") Long gmid);

    @Query("SELECT employee"
            + " FROM Employee employee WHERE employee.isDeleted='0' and employee.gmid in (:gmids)")
	List<Employee> getByGmId(@Param("gmids") List<Long> gmids);

	@Query("SELECT e.empname,e.empmname,e.emplname,e.empId "
			+ "FROM Employee e  WHERE e.organisation.orgid=?1 and e.tbDepartment.dpDeptid =?2 and e.tbLocationMas.locId in (?3) and e.isDeleted = '0' order by e.empname asc")
	List<Object[]> findAllEmpByLocation(Long orgId, Long deptId, List<Long> locationId);

	@Query("SELECT distinct g.gmId,g.grDescEng,g.grDescReg "
			+ "FROM Employee e , GroupMaster g  WHERE e.gmid = g.gmId and e.organisation.orgid=?1 and e.tbDepartment.dpDeptid =?2 and e.tbLocationMas.locId in (?3) and e.isDeleted = '0' order by e.empname asc")
	List<Object[]> findAllRoleByLocation(Long orgId, Long deptId, List<Long> locationId);

	@Query("SELECT employee FROM Employee employee "
			+ "WHERE employee.empmobno=:mobileNo and employee.organisation.orgid=:orgid")
	List<Employee> validateEmpMobileNo(@Param("mobileNo") String mobileNo, @Param("orgid") Long orgid);

	@Query("SELECT employee FROM Employee employee "
			+ "WHERE employee.empuid=:empuid and employee.organisation.orgid=:orgid")
	List<Employee> validateEmpUid(@Param("empuid") String empuid, @Param("orgid") Long orgid);

	@Query("SELECT employee FROM Employee employee "
			+ "WHERE employee.panNo=:panNo and employee.organisation.orgid=:orgid")
	List<Employee> validateEmpPancardNo(@Param("panNo") String panNo, @Param("orgid") Long orgid);

	@Query("SELECT e.empId, e.empname,e.empmname, e.emplname FROM Employee e WHERE e.tbDepartment.dpDeptid=:dpDeptid AND e.organisation.orgid=:orgId AND e.authStatus='A' ORDER BY e.empname ASC")
	List<Object[]> findActiveEmployeeByDeptId(@Param("dpDeptid") Long dpDeptid, @Param("orgId") Long orgId);

	@Query("select COUNT(e) from Employee e  where e.organisation.orgid=:orgId and e.tbLocationMas.locId=:locId")
	int getEmpByLocation(@Param("orgId") Long orgId, @Param("locId") Long locId);

	@Query("select emp from Employee emp where emp.organisation.orgid = :orgId ")
	List<Employee> getEmpList(@Param("orgId") Long orgId);

	@Query("select emp from Employee emp where emp.organisation.orgid = :orgId and emp.empId in :empIds ")
	List<Employee> getEmpDetailListByEmpIdList(@Param("orgId") Long orgId, @Param("empIds") List<Long> empId);

	@Query("select emp from Employee emp where emp.isDeleted='0' ")
	List<Employee> getAllActiveEmployee();

	@Query("select emp from Employee emp where emp.isDeleted='0' and emp.empmobno=:mobileNo")
	List<Employee> getActiveEmployeeByEmpMobileNo(@Param("mobileNo") String empMobileNo);

	@Query("select dept.dpDeptdesc, desg.dsgname, loc.locNameEng, org.ONlsOrgname, gp.grCode from Department dept, Designation desg, LocationMasEntity loc, "
			+ " Organisation org, GroupMaster gp where dept.dpDeptid=:deptId and desg.dsgid=:desigId and loc.locId=:locId and org.orgid=:orgId and gp.gmId=:gmId")
	List<Object[]> getDescriptionDetailsByIds(@Param("deptId") Long deptId, @Param("desigId") Long desigId,
			@Param("locId") Long locId, @Param("orgId") Long orgId, @Param("gmId") Long gmId);

	@Query("select emp from Employee emp where emp.organisation.orgid = :orgId and emp.empId = :empId ")
    Employee findEmployeeByIdAndOrgId(@Param("empId") Long empId, @Param("orgId") Long orgId);

    @Query("select rl from GroupMaster rl where rl.orgId.orgid=:orgid and rl.dpDeptId=:dpDeptId and rl.grStatus='A'")
    List<GroupMaster> getGroupList(@Param("orgid") long orgid, @Param("dpDeptId") long dpDeptId);

	/* Add query For Getting Counter List-Manish Chaurasiya */
	@Query(value = "select CC_ID,CC_NAME from abm_collection_center where CC_LOC_ID=:locId", nativeQuery = true)
	List<Object[]> getCounterListByLocId(@Param("locId") Long locId);
	/* end */

	/* add query for getting counter name by counter id-Manish Chaurasiya */
	@Query(value = " select cc_name from abm_collection_center where cc_id=:ccId", nativeQuery = true)
	Object getCounterNameByCcId(@Param("ccId") Long ccId);
	/* end */

	@Modifying
	@Transactional
	@Query("UPDATE Employee e set e.lockDate=:lockDate,e.lockUnlock=:lockUnlock,loggedInAttempt=:loggedInAttempt,loggedIn=:loggedIn,empisecuritykey=:empisecuritykey where e.organisation.orgid=:orgid and e.empId=:empid and e.emploginname=:emploginname")
	Integer updateLockUser(@Param("empid") Long empid, @Param("orgid") Long orgid, @Param("lockDate") Date lockDate,
			@Param("lockUnlock") String lockUnlock, @Param("loggedInAttempt") Integer loggedInAttempt,
			@Param("emploginname") String emploginname,@Param("loggedIn") String loggedIn,@Param("empisecuritykey") String empisecuritykey);
			
	 // Added by Vidyesh Vanmali on 19-06-2019
    @Query("select employee from Employee employee where employee.gmid=(select employee1.gmid from Employee employee1 where employee1.empId=:empId) and employee.organisation.orgid=:orgId")
    List<Employee> getEmployeeListByEmpIdAndOrgId(@Param("empId") long empId, @Param("orgId") Long orgId);

    @Query("select employee from Employee employee where employee.gmid=:gmId and employee.organisation.orgid=:orgId")
    List<Employee> getEmployeeListByGmIdAndOrgId(@Param("gmId") long gmid, @Param("orgId") long orgId);		
    
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbLocationMas.locId =:locId"
			+ " and e.designation.dsgid =:designId and e.isDeleted='0' and e.userActive='A'")
	List<Employee> findEmployeeDatabyDesg(@Param("designId") Long designId,@Param("locId") Long locId,@Param("orgid") Long orgid);
	
	@Query("select e from Employee e  where e.organisation.orgid=:orgid and e.tbLocationMas.locId =:locId"
            + " and e.designation.dsgshortname in (:designshrtCodes) and e.isDeleted='0'")
	List<Employee> getEmployeeListbyDesgnsShortCodes(@Param("designshrtCodes") List<String> designshrtCodes,@Param("locId") Long locId,@Param("orgid") Long orgid);
	
	@Query("select emp from Employee emp where emp.isDeleted='0' and emp.todateActive is not null ")
	List<Employee> getAllActiveEmployeeWithTodateActive();
	
	@Modifying
	@Transactional
	@Query("UPDATE Employee e set e.isDeleted='1' where  e.empId in (:empids) ")
	Integer updateEmpStatus(@Param("empids") List<Long> empids);
	
	@Query("select employee.empId from Employee employee where employee.gmid=:gmId and employee.organisation.orgid=:orgId")
	List<Long> getEmployeeIdListByGmIdAndOrgId(@Param("gmId") long gmid, @Param("orgId") long orgId); 
	
	@Query("select e from Employee e where  e.empmobno =:empmobno And e.emploginname =:emploginname And e.userActive='A' And e.isDeleted='0'")
	Employee checkPassword(@Param("empmobno")  String empmobno,@Param("emploginname")  String emploginname);
	
	@Query("select COUNT(e.counterId) from Employee e where counterId=:counterId and userActive='A'and e.isDeleted='0' ")
	Long validateEmployeeCounterId(@Param("counterId") Long counterId);
	
	@Query("SELECT employee FROM Employee employee WHERE employee.emppayrollnumber=:emppayrollnumber and employee.isDeleted='0'")
	Employee findbyEmppayrollnumber(@Param("emppayrollnumber") String emppayrollnumber);
	
	@Query(value = "SELECT e.EMPLOYEE_NO, e.EMPNAME, e.EMPLNAME, e.EMPLOGINNAME, a.CC_NAME, e.EMPPAYROLLNUMBER FROM employee e " +
	        "JOIN tb_group_mast g ON e.GM_ID = g.GM_ID " +
	        "JOIN abm_collection_center a ON e.COUNTER_ID = a.CC_ID " +
	        "WHERE e.LOCID = :locId AND g.GR_CODE = :grCode AND e.ORGID = :orgId " +
	        "AND e.COUNTER_ID IS NOT NULL AND e.USER_ACTIVE = 'A' AND e.ISDELETED = '0'", nativeQuery = true)
	List<Object[]> findActiveCRCEmployees(@Param("locId") Long locId, @Param("grCode") String grCode, @Param("orgId") Long orgId);
	
	@Modifying
	@Transactional
	@Query("UPDATE Employee e set e.emppayrollnumber=:clientId where e.employeeNo=:empNo")
	void updateClientId(@Param("empNo") String empNo, @Param("clientId") String clientId);
	
	@Query("select count(bd.empId) from Employee bd where bd.emppayrollnumber = :empClientId and bd.organisation.orgid=:orgId and bd.isDeleted ='0' and bd.userActive='A'")
    Long validateClientId(@Param("empClientId") String empClientId, @Param("orgId") Long orgid);
}
