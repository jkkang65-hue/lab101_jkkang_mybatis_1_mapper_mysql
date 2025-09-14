package egovframework.example.sample.service.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.example.sample.service.SampleVO;
import egovframework.rte.psl.dataaccess.EgovAbstractDAO;

// DAO에는 @Repository를 붙인다.
@Repository("sampleDAO")
public class SampleDAO extends EgovAbstractDAO {

	/**
	 * 글을 등록한다.
	 * @param vo - 등록할 정보가 담긴 SampleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	public String insertSample(SampleVO vo) throws Exception {
		return (String) insert("sampleDAO.insertSample", vo);
	}
	
	public SampleVO selectSample(SampleVO vo) throws Exception {
	
		return (SampleVO) select("sampleDAO.selectSample", vo);

	}
	
	public void updateSample(SampleVO vo) throws Exception {
		update("sampleDAO.updateSample", vo);
	}
	
	public void deleteSample(SampleVO vo) throws Exception {
		delete("sampleDAO.deleteSample", vo);
	}	
	
	public List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {
		
		return list("sampleDAO.selectSampleList", searchVO);
	}
	
	public int selectSampleListTotCnt(SampleDefaultVO searchVO) {
	
		return (Integer)select("sampleDAO.selectSampleListTotCnt", searchVO);
	}
}