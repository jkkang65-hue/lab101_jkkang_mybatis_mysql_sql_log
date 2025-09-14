package egovframework.example.sample.service.impl;

import java.util.List;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.psl.dataaccess.mapper.Mapper;

// 전자정부프레임워크 + Mybatis 3가지 연동방법
// 1. 기존 DAO 클래스 방식
// 2. Mapper interface 방식
// 3. Annotation 방식
@Mapper("sampleMapper")
public interface SampleMapper {
	
	List<?>		selectSampleList(SampleDefaultVO searchVO) throws Exception;
	
	int			selectSampleListTotCnt(SampleDefaultVO searchVO);
	SampleVO	selectSample(SampleVO vo) throws Exception;
	void		updateSample(SampleVO vo) throws Exception;

	void		deleteSample(SampleVO vo) throws Exception;
}