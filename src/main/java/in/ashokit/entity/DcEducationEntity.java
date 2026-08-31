package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DC_EDUCATION")
public class DcEducationEntity {
	
    @Id
    @GeneratedValue
	private Integer eduId;
	private Long caseNum;
	private String highestQualification;
	private Integer graduationYear;
	
	
}
