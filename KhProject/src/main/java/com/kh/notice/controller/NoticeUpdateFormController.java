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

@WebServlet("/notice-update-form.do")
public class NoticeUpdateFormController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeUpdateFormController() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
		if (loginMember == null || !"admin".equals(loginMember.getMemberId())) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}

		String noParam = request.getParameter("noticeNo");
		if (noParam == null || noParam.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}

		try {
			long noticeNo = Long.parseLong(noParam.trim());
			NoticeDto notice = new NoticeService().selectNoticeForUpdate(noticeNo);
			if (notice == null) {
				response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
				return;
			}
			request.setAttribute("notice", notice);
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_update.jsp").forward(request, response);
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
