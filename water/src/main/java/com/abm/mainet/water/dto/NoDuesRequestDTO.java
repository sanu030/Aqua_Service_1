package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;

public class NoDuesRequestDTO extends RequestDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long applicationId;

    private List<NoDuesPlanDetails> planDetails = new ArrayList<>();

    private List<NoDuesConnectionDetails> connDetails = new ArrayList<>();
    
    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    
    private Date applicationDate;

    public List<NoDuesPlanDetails> getPlanDetails() {
        return planDetails;
    }

    public void setPlanDetails(List<NoDuesPlanDetails> planDetails) {
        this.planDetails = planDetails;
    }

    public List<NoDuesConnectionDetails> getConnDetails() {
        return connDetails;
    }

    public void setConnDetails(List<NoDuesConnectionDetails> connDetails) {
        this.connDetails = connDetails;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }

}
