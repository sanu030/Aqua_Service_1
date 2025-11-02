package com.abm.mainet.water.dto;

import java.io.Serializable;

import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;

public class RTSRequestDTO extends RequestDTO implements Serializable{
    
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long applicationId;
    
    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    
    private RTSCommonDTO rtsDto = new RTSCommonDTO();
    
    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();
    
    private ComplaintWaterPressureDTO complaintWPDTO = new ComplaintWaterPressureDTO();
    
    private ChangeOwnershipDTO chngOwnshpDTO = new ChangeOwnershipDTO();
    
    private ConnectionRestorationDTO connRestorationDTO= new ConnectionRestorationDTO();
    

    public Long getApplicationId() {
        return applicationId;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public RTSCommonDTO getRtsDto() {
        return rtsDto;
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public void setRtsDto(RTSCommonDTO rtsDto) {
        this.rtsDto = rtsDto;
    }

    public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public ComplaintWaterPressureDTO getComplaintWPDTO() {
        return complaintWPDTO;
    }

    public void setComplaintWPDTO(ComplaintWaterPressureDTO complaintWPDTO) {
        this.complaintWPDTO = complaintWPDTO;
    }

    public ChangeOwnershipDTO getChngOwnshpDTO() {
        return chngOwnshpDTO;
    }

    public void setChngOwnshpDTO(ChangeOwnershipDTO chngOwnshpDTO) {
        this.chngOwnshpDTO = chngOwnshpDTO;
    }

    public ConnectionRestorationDTO getConnRestorationDTO() {
        return connRestorationDTO;
    }

    public void setConnRestorationDTO(ConnectionRestorationDTO connRestorationDTO) {
        this.connRestorationDTO = connRestorationDTO;
    }
    
    
    

}
