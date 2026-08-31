package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DC_CASES")
public class DcCaseEntity {
	
	@Id
	@GeneratedValue
	private Long caseNum;
	private Integer appId;
	private String planId;
	
	public Long getCaseNum() {
		return caseNum;
	}
	public void setCaseNum(Long caseNum) {
		this.caseNum = caseNum;
	}
	public Integer getAppId() {
		return appId;
	}
	public void setAppId(Integer appId) {
		this.appId = appId;
	}
	public String getPlanId() {
		return planId;
	}
	public void setPlanId(String planId) {
		this.planId = planId;
	}
	public DcCaseEntity(Integer caseId, Long caseNum, Integer appId, String planId) {
		super();
		this.caseNum = caseNum;
		this.appId = appId;
		this.planId = planId;
	}
	public DcCaseEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
//	public void setPlanId(String planName) {
//		// TODO Auto-generated method stub
//		
//	}
	
	
	

}
