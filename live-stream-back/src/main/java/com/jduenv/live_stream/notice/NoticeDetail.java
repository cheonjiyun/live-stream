package com.jduenv.live_stream.notice;

import java.time.Instant;

public record NoticeDetail(Long id, String title, String content, Instant createdAt, Instant updatedAt) {

	public static NoticeDetail from(Notice notice) {
		return new NoticeDetail(notice.getId(), notice.getTitle(), notice.getContent(), notice.getCreatedAt(),
				notice.getUpdatedAt());
	}
}
