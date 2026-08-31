package in.ashokit.binding;


public class PlanSelection {
	
	private Long caseNum;
	
	private String planName;
	
	private Integer appId;

	public Long getCaseNum() {
		return caseNum;
	}

	public void setCaseNum(Long caseNum) {
		this.caseNum = caseNum;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public Integer getAppId() {
		return appId;
	}

	public void setAppId(Integer appId) {
		this.appId = appId;
	}

	public PlanSelection(Long caseNum, String planName, Integer appId) {
		super();
		this.caseNum = caseNum;
		this.planName = planName;
		this.appId = appId;
	}

	public PlanSelection() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	

}
