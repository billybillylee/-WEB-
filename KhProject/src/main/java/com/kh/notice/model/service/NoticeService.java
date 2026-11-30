package com.kh.notice.model.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.notice.model.dao.NoticeDao;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.common.Template;

public class NoticeService {

	private NoticeDao noticeDao = new NoticeDao();

	public int selectNoticeCount() {
		SqlSession sqlSession = Template.getSqlSession(); // BoardService의 SqlSession 호출 코드로 교체
		int listCount = noticeDao.selectNoticeCount(sqlSession);
		sqlSession.close();
		return listCount;
	}

	public List<NoticeDto> selectNoticeList(Map<String, Integer> pageInfo) {
		SqlSession sqlSession = Template.getSqlSession(); 
		List<NoticeDto> notices = noticeDao.selectNoticeList(sqlSession, pageInfo);
		sqlSession.close();
		return notices;
	}
	
	public NoticeDto selectNotice(long noticeNo) {
		SqlSession sqlSession = Template.getSqlSession(); 
		NoticeDto notice = null;

		int result = noticeDao.updateNoticeCount(sqlSession, noticeNo);
		if (result > 0) {
			sqlSession.commit();
			notice = noticeDao.selectNotice(sqlSession, noticeNo);
		}

		sqlSession.close();
		return notice;
	}
	
	public int insertNotice(NoticeDto notice) {
		SqlSession sqlSession = Template.getSqlSession();
		int result = noticeDao.insertNotice(sqlSession, notice);
		if (result > 0) {
			sqlSession.commit();
		}
		sqlSession.close();
		return result;
	}
	
	public NoticeDto selectNoticeForUpdate(long noticeNo) {
		SqlSession sqlSession = Template.getSqlSession(); 
		NoticeDto notice = noticeDao.selectNotice(sqlSession, noticeNo);
		sqlSession.close();
		return notice;
	}

	public int updateNotice(NoticeDto notice) {
		SqlSession sqlSession = Template.getSqlSession();
		int result = noticeDao.updateNotice(sqlSession, notice);
		if (result > 0) {
			sqlSession.commit();
		}
		sqlSession.close();
		return result;
	}
	
	public int deleteNotice(long noticeNo) {
		SqlSession sqlSession = Template.getSqlSession();
		int result = noticeDao.deleteNotice(sqlSession, noticeNo);
		if (result > 0) {
			sqlSession.commit();
		}
		sqlSession.close();
		return result;
	}
	
}