package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/delete-notice.do")
public class NoticeDeleteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
    public NoticeDeleteController() {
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
		if (noParam == null || noParam.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}

		try {
			long noticeNo = Long.parseLong(noParam.trim());
			int result = new NoticeService().deleteNotice(noticeNo);
			if (result > 0) {
				response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			} else {
				response.sendRedirect(request.getContextPath() + "/notice-detail.do?noticeNo=" + noticeNo);
			}
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
