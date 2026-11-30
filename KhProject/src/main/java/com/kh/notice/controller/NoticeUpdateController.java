package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/update-notice.do")
public class NoticeUpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeUpdateController() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();
		MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
		if (loginMember == null || !"admin".equals(loginMember.getMemberId())) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}

		String noParam = request.getParameter("noticeNo");
		String noticeTitle = request.getParameter("noticeTitle");
		String noticeContent = request.getParameter("noticeContent");

		if (noParam == null || noticeTitle == null || noticeTitle.trim().isEmpty() || noticeContent == null || noticeContent.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}

		try {
			long noticeNo = Long.parseLong(noParam.trim());

			NoticeDto notice = new NoticeDto();
			notice.setNoticeNo(noticeNo);
			notice.setNoticeTitle(noticeTitle.trim());
			notice.setNoticeContent(noticeContent.trim());

			int result = new NoticeService().updateNotice(notice);
			if (result > 0) {
				response.sendRedirect(request.getContextPath() + "/notice-detail.do?noticeNo=" + noticeNo);
			} else {
				request.setAttribute("errorMsg", "공지사항 수정에 실패했습니다.");
				request.setAttribute("notice", notice);
				request.getRequestDispatcher("/WEB-INF/views/notice/notice_update.jsp").forward(request, response);
			}
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
