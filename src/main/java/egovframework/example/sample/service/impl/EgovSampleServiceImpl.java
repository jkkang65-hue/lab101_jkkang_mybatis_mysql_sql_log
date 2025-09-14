package egovframework.example.sample.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.example.sample.service.EgovSampleService;
import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

@Service("sampleService")
public class EgovSampleServiceImpl extends EgovAbstractServiceImpl implements
		EgovSampleService {

	static final Logger LOGGER = LoggerFactory.getLogger(EgovSampleServiceImpl.class);
	
	/** SampleDAO */
	// TODO ibatis 사용
//	@Resource(name = "sampleDAO")
//	SampleDAO sampleDAO;
	
	// @Resource를 사용하는 경우 참조되는 Bean은 변수명을 Bean Name으로 하여 Spring
	// 컨테이너에 의해 자동으로 인지되는데, 변수명을 이용하여 참조관계에 놓인 Bean
	// 을 찾았는데 해당 Bean이 없는 경우에는 클래스 타입을 이용하게 된다. 참조관계에
	// 놓인 Bean의 Name을 직접 명시하고자 하는 경우에는 다음과 같이 'name' 속성을 부여
	// 할 수 있다.
	// @Resource는 표준 Java 지원, javax.annotation.Resource
	// byName먼저, 못찾으면 byType
	
	// TODO mybatis 사용
	// sampleDAO = interface SampleMapper 를 injection
	// 1. Interface 방식
	// @Resource(name="sampleMapper")
	//SampleMapper sampleDAO;
	
	// 2. Mapper 방식
	@Resource(name="sampleDAO")
	SampleDAO sampleDAO;
//	
//	public void setSampleDAO(SampleMapper sampleDAO) {
//		this.sampleDAO = sampleDAO;
//	}

	@Override
	public List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {

		return sampleDAO.selectSampleList(searchVO);
	}

	@Override
	public int selectSampleListTotCnt(SampleDefaultVO searchVO) {
		
		return sampleDAO.selectSampleListTotCnt(searchVO);
	}

	@Override
	public SampleVO selectSample(SampleVO vo) throws Exception {

		SampleVO resultVO = sampleDAO.selectSample(vo);
		
		if (resultVO == null)
			throw processException("info.nodata.msg");
		
		return resultVO;
	}

	@Override
	public void updateSample(SampleVO vo) throws Exception {

		sampleDAO.updateSample(vo);	
	}

	@Override
	public void deleteSample(SampleVO vo) throws Exception {
		
		sampleDAO.deleteSample(vo);
	}	
}