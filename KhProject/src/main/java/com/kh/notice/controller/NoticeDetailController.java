package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/notice-detail.do")
public class NoticeDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeDetailController() {
        super();
     
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String noParam = request.getParameter("noticeNo");
		NoticeDto notice = null;

		if (noParam != null && !noParam.trim().isEmpty()) {
			try {
				long noticeNo = Long.parseLong(noParam.trim());
				NoticeService noticeService = new NoticeService();
				notice = noticeService.selectNotice(noticeNo);
			} catch (NumberFormatException e) {
				notice = null;
			}
		}

		request.setAttribute("notice", notice);
		request.getRequestDispatcher("/WEB-INF/views/notice/notice_detail.jsp").forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
