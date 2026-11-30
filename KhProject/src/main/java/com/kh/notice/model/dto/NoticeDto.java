package com.kh.notice.model.dto;

import java.sql.Date;

public class NoticeDto {
	private long noticeNo;
    private String noticeTitle;
    private String noticeContent;
    private String memberId;      // 조회 시 MEMBER_NAME 별칭으로 이름까지 담김
    private int count;
    private Date createDate;
    private String status;
    
	public NoticeDto() {
		super();
	}

	public NoticeDto(long noticeNo, String noticeTitle, String noticeContent, String memberId, int count,
			Date createDate, String status) {
		super();
		this.noticeNo = noticeNo;
		this.noticeTitle = noticeTitle;
		this.noticeContent = noticeContent;
		this.memberId = memberId;
		this.count = count;
		this.createDate = createDate;
		this.status = status;
	}

	public long getNoticeNo() {
		return noticeNo;
	}

	public void setNoticeNo(long noticeNo) {
		this.noticeNo = noticeNo;
	}

	public String getNoticeTitle() {
		return noticeTitle;
	}

	public void setNoticeTitle(String noticeTitle) {
		this.noticeTitle = noticeTitle;
	}

	public String getNoticeContent() {
		return noticeContent;
	}

	public void setNoticeContent(String noticeContent) {
		this.noticeContent = noticeContent;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
