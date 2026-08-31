package in.ashokit.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import in.ashokit.binding.Child;
import in.ashokit.binding.DcSummary;
import in.ashokit.binding.Education;
import in.ashokit.binding.Income;
import in.ashokit.binding.PlanSelection;
import in.ashokit.entity.DcCaseEntity;
import in.ashokit.entity.DcEducationEntity;
import in.ashokit.entity.DcIncomeEntity;
import in.ashokit.entity.Dcchildren;
import in.ashokit.entity.PlanEntity;
import in.ashokit.repositoy.DcCaseRepo;
import in.ashokit.repositoy.DcEducationRepo;
import in.ashokit.repositoy.DcIncomeRepo;
import in.ashokit.repositoy.DcchildrenRepo;
import in.ashokit.repositoy.PlanRepository;
import in.ashokit.service.DcService;

public class DcServiceimpl  implements DcService {

	@Autowired
	private DcCaseRepo dccaseRepo;
	
	@Autowired
	private PlanRepository planRepo;
	
	@Autowired
	private DcIncomeRepo incomeRepo;
	
	@Autowired
	private DcEducationRepo eduRepo;
	
	@Autowired
	private DcchildrenRepo childRepo;
	
	@Override
	public Long loadCaseNumb(Integer appId) {
		// TODO Auto-generated method stub
	DcCaseEntity findByAppId = dccaseRepo.findByAppId(appId);
	if(findByAppId != null)	{
		return findByAppId.getCaseNum();
	}
	
		return null;
	}

	@Override
	public List<String> getPlanNames() {
		// TODO Auto-generated method stub
		            List<PlanEntity> findAll = planRepo.findAll();
		            
		            List<String>plans = new ArrayList();
		            
		            for(PlanEntity entity : findAll) {
		            	plans.add(entity.getPlanName());
		            }
		return plans;
	}

	@Override
	public Long savePlanSelection(PlanSelection planSelection) {
		// TODO Auto-generated method stub
		
		DcCaseEntity entity = new DcCaseEntity();
		entity.setPlanId(planSelection.getPlanName());
		entity.setAppId(planSelection.getAppId());
		entity = dccaseRepo.save(entity);
 	if (entity.getCaseNum()!= null)
				{
			
			return entity.getCaseNum();
		}
		
		return null;
	}
	
//	
//	@Override
//	public Long savePlanSelection(PlanSelection planSelection) {
//
//	    // Pehle appId se existing case check karo
//	    DcCaseEntity entity =
//	            dcCaseRepo.findByAppId(planSelection.getAppId());
//
//	    // Agar case already exist hai
//	    if (entity != null) {
//
//	        return entity.getCaseNum();
//	    }
//
//	    // Agar case nahi mila to new entity create karo
//	    entity = new DcCaseEntity();
//
//	    entity.setAppId(planSelection.getAppId());
//
//	    // Agar PlanSelection me planId hai
//	    entity.setPlanId(planSelection.getPlanId());
//
//	    // Save
//	    DcCaseEntity savedEntity = dcCaseRepo.save(entity);
//
//	    return savedEntity.getCaseNum();
//	}
//
	@Override
	public Long saveIncomeData(Income income) {
		// TODO Auto-generated method stub
		
		DcIncomeEntity entity = new DcIncomeEntity();
		
		BeanUtils.copyProperties(income, entity);
		incomeRepo.save(entity);
		
		return income.getCaseNum();
		
		
	}

	@Override
	public Long saveEducation(Education education) {
		// TODO Auto-generated method stub
		DcEducationEntity entity = new DcEducationEntity();
		BeanUtils.copyProperties(education, entity);
		eduRepo.save(entity);
		return null;
	}

	@Override
	public Long saveChildres(List<Child> childs) {
		// TODO Auto-generated method stub
		for (Child c : childs) {
			
			Dcchildren entity = new Dcchildren();
			BeanUtils.copyProperties(c, entity);
			childRepo.save(entity);

			
		}
		return childs.get(0).getCaseNum();
	}

	@Override
	public DcSummary getSummary(Long caseNumber) {
		// TODO Auto-generated method stub
		String planName = "";
		DcIncomeEntity income  = incomeRepo.findByCaseNum(caseNumber);
		DcEducationEntity education = eduRepo.findByCaseNum(caseNumber);
	   List<Dcchildren> childs = childRepo.findByCaseNum(caseNumber);
	   Optional<DcCaseEntity> dcCase = dccaseRepo.findById(caseNumber);
	   if(dcCase.isPresent()) {
		         String planId = dcCase.get().getPlanId();
		         Optional<PlanEntity> plan = planRepo.findById(planId);
		         if(plan.isPresent()) {
		        	   planName = plan.get().getPlanName();
		         }
	   }
		
		return null;
		
	}

}
