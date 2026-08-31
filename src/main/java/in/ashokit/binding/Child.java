package in.ashokit.binding;

import java.time.LocalDate;

public class Child {
	
	
	private Integer childId;
	
	private LocalDate childDob;
	
	private Long childSsn;
	
	private Long caseNum;

	public Integer getChildId() {
		return childId;
	}

	public void setChildId(Integer childId) {
		this.childId = childId;
	}

	public LocalDate getChildDob() {
		return childDob;
	}

	public void setChildDob(LocalDate childDob) {
		this.childDob = childDob;
	}

	public Long getChildSsn() {
		return childSsn;
	}

	public void setChildSsn(Long childSsn) {
		this.childSsn = childSsn;
	}

	public Long getCaseNum() {
		return caseNum;
	}

	public void setCaseNum(Long caseNum) {
		this.caseNum = caseNum;
	}

	public Child(Integer childId, LocalDate childDob, Long childSsn, Long caseNum) {
		super();
		this.childId = childId;
		this.childDob = childDob;
		this.childSsn = childSsn;
		this.caseNum = caseNum;
	}

	public Child() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
