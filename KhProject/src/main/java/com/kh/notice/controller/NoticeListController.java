package com.kh.notice.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/notice-list.do")
public class NoticeListController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public NoticeListController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// - 페이징 처리 -
		int listCount;
		int currentPage;
		int pageLimit;
		int boardLimit;

		int maxPage;
		int startPage;
		int endPage;

		NoticeService noticeService = new NoticeService();
		listCount = noticeService.selectNoticeCount();

		// page 값이 없거나 빈 값이면 기본 1페이지로 처리
		String pageParam = request.getParameter("page");
		if (pageParam == null || pageParam.trim().isEmpty()) {
			currentPage = 1;
		} else {
			currentPage = Integer.parseInt(pageParam);
		}

		// 요구사항: 한 페이지 10건, 페이지 버튼 5개
		pageLimit = 5;
		boardLimit = 10;

		maxPage = (int) Math.ceil((double) listCount / boardLimit);
		if (maxPage == 0) {
			maxPage = 1;
		}

		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		endPage = startPage + pageLimit - 1;
		if (endPage > maxPage) {
			endPage = maxPage;
		}

		int offset = (currentPage - 1) * boardLimit;

		Map<String, Integer> pi = Map.of(
				"listCount", listCount,
				"currentPage", currentPage,
				"pageLimit", pageLimit,
				"boardLimit", boardLimit,
				"startPage", startPage,
				"endPage", endPage,
				"maxPage", maxPage,
				"offset", offset
		);

		List<NoticeDto> notices = noticeService.selectNoticeList(pi);

		request.setAttribute("noticeList", notices);
		request.setAttribute("pi", pi);
		request.getRequestDispatcher("WEB-INF/views/notice/notice_list.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}