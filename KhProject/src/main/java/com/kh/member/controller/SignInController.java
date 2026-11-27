package com.kh.member.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/sign-in.do")
public class SignInController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SignInController() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		String memberId = request.getParameter("memberId");
		String memberPwd = request.getParameter("memberPwd");
		
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPwd(memberPwd);
		
		MemberDto loginMember = new MemberService().login(member);
		//System.out.println(loginMember);
		
		//세션방식 로그인 / 토큰방식 로그인
		//로그인된 사용자의 정보를 어딘가에 담아두어야 함 (단, 응답이 끝난 뒤에도 사용할 수 있어야함) 
		//서버측에서 사용할 저장소가 필요하다는뜻
		/*
		 * 서버측에서 사용하는 "임시"저장소 4총사(전부다 Map기반임)
		 * 
		 * 1) application : 웹 애플리케이션 전체에서 사용가능
		 * 
		 * 2) session : 모든 JSP와 Servlet에서 값을 꺼내 쓸 수 있음(Java Web에서)
		 * 				단, session의 값이 지워지기 전까지.
		 * 				세션 종료 시점 : 브라우저 종료, 서버 멈춤, 코드로 삭제
		 * 
		 * 3) request : 클라이언트의 요청으로부터 해당 request를 포워딩한 JSP까지만 쓸 수 있음
		 * 			    요청 => 응답
		 * 
		 * 4) page    : 값을 담은 JSP에서만 쓸 수 있음.
		 * 
		 * => session, request
		 * 
		 */
		
		
		
		if(loginMember !=null) { //로그인 성공시
			// 로그인에 성공한 회원의 정보를 
			// 로그아웃을 하거나 브라우저를 종료하기 전까지는
			// 계속해서 유지하고 사용할 것 => session 에 담을것임
			
			HttpSession session = request.getSession();
			
			request.setAttribute("loginMember", loginMember);
			//request.getRequestDispatcher("/index.jsp")
			//.forward(request, response);
			session.setAttribute("loginMember", loginMember);
			response.sendRedirect("/kh");
		} else { //로그인 실패시
			request.setAttribute("msg", "로그인에 실패하셨습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp")
			.forward(request, response);
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
