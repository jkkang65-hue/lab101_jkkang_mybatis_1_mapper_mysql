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
import egovframework.rte.fdl.idgnr.EgovIdGnrService;

@Service("sampleService")
public class EgovSampleServiceImpl extends EgovAbstractServiceImpl implements
		EgovSampleService {

	static final Logger LOGGER = LoggerFactory.getLogger(EgovSampleServiceImpl.class);
	
	/** SampleDAO */
	// TODO ibatis 사용
//	@Resource(name = "sampleDAO")
//	SampleDAO sampleDAO;
	
	// 2. TODO mybatis 사용 : Mapper 방식
	//    SampleMapper.java 사용
	@Resource(name="sampleMapper")
	SampleMapper sampleDAO;
	
	// 3. TODO mybatis 사용 : Dao 방식
	//    SampleDAO.java 사용
//	@Resource(name="sampleDAO")
//	SampleDAO sampleDAO;	
	
	
	/** ID Generation */
	@Resource(name = "egovIdGnrService")
	private EgovIdGnrService egovIdGnrService;	
	
	/**
	 * 글을 등록한다.
	 * @param vo - 등록할 정보가 담긴 SampleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSample(SampleVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		/** ID Generation Service */
		String id = egovIdGnrService.getNextStringId();
		vo.setId(id);
		LOGGER.debug(vo.toString());

		sampleDAO.insertSample(vo);
		return id;
	}
	
	
	@Override
	public SampleVO selectSample(SampleVO vo) throws Exception {
	
		SampleVO resultVO = sampleDAO.selectSample(vo);
		
		if (resultVO == null)
			throw processException("info.nodata.msg");
		
		return resultVO;
	}
	
	@Override
	public List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {

		return sampleDAO.selectSampleList(searchVO);
	}

	@Override
	public int selectSampleListTotCnt(SampleDefaultVO searchVO) {
		
		return sampleDAO.selectSampleListTotCnt(searchVO);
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
