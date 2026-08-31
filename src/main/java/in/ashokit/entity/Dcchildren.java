package in.ashokit.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DC_CHILDREN")
public class Dcchildren {
	
	@Id
	@GeneratedValue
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
	public Dcchildren(Integer childId, LocalDate childDob, Long childSsn, Long caseNum) {
		super();
		this.childId = childId;
		this.childDob = childDob;
		this.childSsn = childSsn;
		this.caseNum = caseNum;
	}
	public Dcchildren() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	
}
