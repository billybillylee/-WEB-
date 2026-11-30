package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/insert-notice.do")
public class NoticeInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeInsertController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		// 세션의 loginMember에서 memberId 꺼내서 admin 검증 및 작성자 세팅
		// 예: Member loginUser = (Member) session.getAttribute("loginMember");
		// if (loginUser == null || !"admin".equals(loginUser.getMemberId())) { ... return; }

		String noticeTitle = request.getParameter("noticeTitle");
		String noticeContent = request.getParameter("noticeContent");

		NoticeDto notice = new NoticeDto();
		notice.setNoticeTitle(noticeTitle);
		notice.setNoticeContent(noticeContent);
		notice.setMemberId("admin"); // 실제 로그인 객체의 memberId로 세팅

		int result = new NoticeService().insertNotice(notice);
		if (result > 0) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		} else {
			request.setAttribute("errorMsg", "공지사항 등록에 실패했습니다.");
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_form.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
