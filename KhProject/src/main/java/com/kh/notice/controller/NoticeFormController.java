package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;

@WebServlet("/notice-form.do")
public class NoticeFormController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeFormController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
		if (loginMember == null) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			return;
		}
		request.getRequestDispatcher("/WEB-INF/views/notice/notice_form.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
