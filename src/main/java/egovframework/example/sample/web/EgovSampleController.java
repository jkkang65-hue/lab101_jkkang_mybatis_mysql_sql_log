package egovframework.example.sample.web;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import egovframework.example.sample.service.EgovSampleService;
import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.fdl.property.EgovPropertyService;
import egovframework.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

@Controller
public class EgovSampleController {
	
	/** EgovSampleService */
	@Resource(name = "sampleService")
	EgovSampleService sampleService;

	/** EgovPropertyService */
	// @Autowired//(name = "propertiesService")
	@Resource(name = "propertiesService")
	EgovPropertyService propertiesService;
	//
	// public void setPropertiesService(EgovPropertyService propertiesService) {
	// 	this.propertiesService = propertiesService;
	// }

	@RequestMapping(value = "/egovSampleList.do")
	public String selectSampleList(
			@ModelAttribute("searchVO") SampleDefaultVO searchVO, ModelMap model)
			throws Exception {

//		System.out.println("Debug> propertiesService.getInt(\"pageUnit\") = "
//				+ propertiesService.getInt("pageUnit"));

		/** EgovPropertyService.sample */
		searchVO.setPageUnit(propertiesService.getInt("pageUnit"));
		searchVO.setPageSize(propertiesService.getInt("pageSize"));

		/** Paging setting */
		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
		paginationInfo.setPageSize(searchVO.getPageSize());

		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<?> sampleList = sampleService.selectSampleList(searchVO);
		model.addAttribute("resultList", sampleList);

		int totCnt = sampleService.selectSampleListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);
		
//		System.out.println("Debug> totCnt : " + totCnt);
//		System.out.println("Debug> searchVO : " + searchVO);

		// return "sample/hello";
		return "sample/egovSampleList";
	}
	
	// Model : Interface
	// ModelMap : 구현체
	@RequestMapping("/updateSampleView.do")
	public String updateSampleView(@RequestParam("selectedId") String id,
							@ModelAttribute("searchVO") SampleDefaultVO searchVO,
							Model model) throws Exception
	{
	
		System.out.println("Debug> searchVO : " + searchVO);
		System.out.println("Debug> id : " + id);

		SampleVO sampleVO = new SampleVO();
		sampleVO.setId(id);
		
		model.addAttribute(selectSample(sampleVO, searchVO));		
		
		return "sample/egovSampleRegister";
	}
	
	public SampleVO selectSample(SampleVO sampleVO,
							@ModelAttribute("searchVO") SampleDefaultVO searchVO)
							throws Exception
	{

		return sampleService.selectSample(sampleVO);
	}
	
	@RequestMapping("/updateSample.do")
	public String updateSample(@ModelAttribute("searchVO") SampleDefaultVO searchVO,
						SampleVO sampleVO,
						BindingResult bindingResult,
						Model model,
						SessionStatus status) throws Exception
	{
		sampleService.updateSample(sampleVO);
	
		return "forward:/egovSampleList.do";
	}
	
	@RequestMapping("/deleteSample.do")
	public String deleteSample(SampleVO sampleVO,
					@ModelAttribute("searchVO") SampleDefaultVO searchVO, 
					SessionStatus status) throws Exception {
		
		sampleService.deleteSample(sampleVO);
		status.setComplete();
		
		return "forward:/egovSampleList.do";
	}
}
