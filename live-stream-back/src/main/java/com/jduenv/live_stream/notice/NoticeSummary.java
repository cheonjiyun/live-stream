package com.jduenv.live_stream.notice;

import java.time.Instant;

public record NoticeSummary(Long id, String title, Instant createdAt) {

	public static NoticeSummary from(Notice notice) {
		return new NoticeSummary(notice.getId(), notice.getTitle(), notice.getCreatedAt());
	}
}
