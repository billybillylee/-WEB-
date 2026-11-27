package com.kh.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/update-member.do")
public class UpdateMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public UpdateMemberController() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		String memberName = request.getParameter("memberName");
		String email = request.getParameter("email");
		/*
		 * 이 시점에 계획이 다 세워져있어야함.
		 * 
		 * DB -> SQL문 실행 -> 무슨SQL문을 쓰지? (미리 다 생각해놔야함)
		 * 
		 * 순서 1. 화면을 만든다 2. SQL문을 짠다 3. 코드를 짠다.
		 */
		MemberDto member = (MemberDto) request.getSession().getAttribute("loginMember");

		String memberId = member.getMemberId();
		// MemberDto로 가는것이 좋음 => 회원정보수정을 만드시오
		Map<String, String> map = Map.of("memberId", memberId,

										 "email", email,

										 "memberName", memberName);

		int result = new MemberService().updateMember(map);
		
		if(result > 0) {
			response.sendRedirect(request.getContextPath() + "/mypage.do");
			
			/*
			request.getRequestDispatcher("WEB-INF/views/member/mypage.jsp")
				   .forward(request, response);
			*/
		} else {
			request.setAttribute("msg", "정보 수정에 실패했습니다. 잠시 후 다시 시도하세요.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp")
				   .forward(request, response);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

}
