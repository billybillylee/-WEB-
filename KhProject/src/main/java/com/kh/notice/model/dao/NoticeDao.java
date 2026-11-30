package com.kh.notice.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.notice.model.dto.NoticeDto;

public class NoticeDao {
	
	public int selectNoticeCount(SqlSession sqlSession) {
		return sqlSession.selectOne("noticeMapper.selectNoticeCount");
	}

	public List<NoticeDto> selectNoticeList(SqlSession sqlSession, Map<String, Integer> pageInfo) {
		return sqlSession.selectList("noticeMapper.selectNoticeList", pageInfo);
	}
	
	public int updateNoticeCount(SqlSession sqlSession, long noticeNo) {
		return sqlSession.update("noticeMapper.updateNoticeCount", noticeNo);
	}

	public NoticeDto selectNotice(SqlSession sqlSession, long noticeNo) {
		return sqlSession.selectOne("noticeMapper.selectNotice", noticeNo);
	}
	
	public int insertNotice(SqlSession sqlSession, NoticeDto notice) {
		return sqlSession.insert("noticeMapper.insertNotice", notice);
	}
	
	public int updateNotice(SqlSession sqlSession, NoticeDto notice) {
		return sqlSession.update("noticeMapper.updateNotice", notice);
	}
	
	public int deleteNotice(SqlSession sqlSession, long noticeNo) {
		return sqlSession.update("noticeMapper.deleteNotice", noticeNo);
	}
}