package com.jduenv.live_stream.notice;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

	private final NoticeRepository noticeRepository;

	public NoticeController(NoticeRepository noticeRepository) {
		this.noticeRepository = noticeRepository;
	}

	@GetMapping
	public List<NoticeSummary> list() {
		return noticeRepository.findAllByOrderByCreatedAtDesc()
				.stream()
				.map(NoticeSummary::from)
				.toList();
	}

	@GetMapping("/{id}")
	public NoticeDetail detail(@PathVariable Long id) {
		return noticeRepository.findById(id)
				.map(NoticeDetail::from)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}
}
