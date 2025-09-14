package egovframework.example.sample.service.impl;

import java.util.List;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.psl.dataaccess.mapper.Mapper;

@Mapper("sampleMapper")
public interface SampleMapper {
	
	void insertSample(SampleVO vo) throws Exception;
	void deleteSample(SampleVO vo) throws Exception;
	void updateSample(SampleVO vo) throws Exception;
	SampleVO selectSample(SampleVO vo) throws Exception;
	List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception;	
	int selectSampleListTotCnt(SampleDefaultVO searchVO);
}
