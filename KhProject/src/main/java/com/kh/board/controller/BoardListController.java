package com.kh.board.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/boardlist.do")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
    public BoardListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//- 페이징처리 -
		int listCount;
		// => TB_BOARD테이블에서 COUNT(*) (STATUS = 'N') 조회
		int currentPage; // 현재 사용자가 요청한 페이지
		// => request.getParameter("page")
		int pageLimit; // 페이지 하단에 버튼을 몇 개 보여줄 것인지
		int boardLimit; // 한 페이지에 보여질 게시글의 최대 개수
		
		int maxPage; // 가장 마지막페이지(총 페이지의 개수)
		int startPage; // 페이지 하단에 보여질 페이징바의 시작 값
		int endPage; // 페이지 하단에 보여질 페이징바의 끝 값
		
		listCount = new BoardService().selectBoardCount();
		currentPage = Integer.parseInt(request.getParameter("page"));
		
		pageLimit = 3;
		boardLimit = 5;
		/*
		 * maxPage
		 * 
		 * listCount, boardLimit의 영향을 받음
		 * 공식 -> maxPage = (int)Math.ceil((double)listCount / boardLimit);
		 * 
		 */
		maxPage = (int)Math.ceil((double)listCount / boardLimit);
		// startPage
		/*
		 * currentPage, pageLimit에 영향을 받음
		 * -공식 구하기
		 * 	단, pageLimit이 10이라고 가정
		 * 
		 * startPage : 1, 11, 21, 31.. => 
		 * 공식 -> startPage = (currnetPage -1) / pageLimit * pageLimit +1;
		 */
		startPage = (currentPage -1) / pageLimit * pageLimit + 1;
		//endPage
		/*
		 * startPage 와 pageLimit에 영향을 받음
		 * 
		 * endPage = startPage + pageLimit -1;
		 */
		endPage = startPage + pageLimit - 1;
		if(endPage > maxPage) {
			endPage = maxPage;
		}
		
		int offset = (currentPage -1) * boardLimit;
		
		Map<String, Integer> pageInfo = Map.of("listCount", listCount,
											   "currentPage", currentPage,
											   "pageLimit", pageLimit,
											   "boardLimit", boardLimit,
											   "startPage", startPage,
											   "endPage", endPage,
											   "maxPage", maxPage,
											   "offset", offset);
		
		List<BoardDto> boards = new BoardService().selectBoardList(pageInfo);
		
		request.setAttribute("boards", boards);
		request.getRequestDispatcher("WEB-INF/views/board/board_list.jsp").forward(request, response);
														
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
