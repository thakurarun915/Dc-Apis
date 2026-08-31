package in.ashokit.service;

import java.util.List;

import in.ashokit.binding.Child;
import in.ashokit.binding.DcSummary;
import in.ashokit.binding.Education;
import in.ashokit.binding.Income;
import in.ashokit.binding.PlanSelection;

public interface DcService {
	
	
	public Long loadCaseNumb(Integer appId);
	
	public List<String> getPlanNames();
	
	public Long savePlanSelection(PlanSelection planSelection);
	
	public Long saveIncomeData(Income income);
	
	public Long saveEducation(Education education);
	
	public Long saveChildres(List<Child>child);
	
	public DcSummary getSummary(Long caseNumber);
	

}
