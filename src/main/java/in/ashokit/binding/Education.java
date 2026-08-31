package in.ashokit.binding;

public class Education {
	
	private Integer eduId;
	private Long caseNum;
	private String highestQualification;
	private Integer graduationYear;
	public Integer getEduId() {
		return eduId;
	}
	public void setEduId(Integer eduId) {
		this.eduId = eduId;
	}
	public Long getCaseNum() {
		return caseNum;
	}
	public void setCaseNum(Long caseNum) {
		this.caseNum = caseNum;
	}
	public String getHighestQualification() {
		return highestQualification;
	}
	public void setHighestQualification(String highestQualification) {
		this.highestQualification = highestQualification;
	}
	public Integer getGraduationYear() {
		return graduationYear;
	}
	public void setGraduationYear(Integer graduationYear) {
		this.graduationYear = graduationYear;
	}
	public Education(Integer eduId, Long caseNum, String highestQualification, Integer graduationYear) {
		super();
		this.eduId = eduId;
		this.caseNum = caseNum;
		this.highestQualification = highestQualification;
		this.graduationYear = graduationYear;
	}
	public Education() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	
	
	

}
