package egovframework.example.sample.service.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

// ibatis 설정
//public class SampleDAO extends EgovAbstractDAO

// mybatis 설정
@Repository("sampleDAO")
public class SampleDAO extends EgovAbstractMapper {
	
	List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {

		return selectList("selectSampleList", searchVO);
	}

	int selectSampleListTotCnt(SampleDefaultVO searchVO) {
		
		return selectOne("selectSampleListTotCnt", searchVO);
	}

	SampleVO selectSample(SampleVO vo) throws Exception {
		
		return selectOne("selectSample", vo);
	}

	void updateSample(SampleVO vo) throws Exception {
		
		update("updateSample", vo);
	}

	void deleteSample(SampleVO vo) throws Exception {
		
		delete("deleteSample", vo);
	}

}
