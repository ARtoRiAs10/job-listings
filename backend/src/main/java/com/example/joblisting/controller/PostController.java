package com.example.joblisting.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.joblisting.model.Post;
import com.example.joblisting.repository.PostRepository;
import com.example.joblisting.repository.SearchRepository;

@RestController
@CrossOrigin(origins = "${CORS_ORIGIN:http://localhost:3000}")
public class PostController {

	private final PostRepository repo;
	private final SearchRepository srepo;

	public PostController(PostRepository repo, SearchRepository srepo) {
		this.repo = repo;
		this.srepo = srepo;
	}

	@RequestMapping(value = "/")
	public void redirect(HttpServletResponse response) throws IOException {
		response.sendRedirect("/swagger-ui.html");
	}

	@GetMapping("/allPosts")
	public List<Post> getAllPosts() {
		return repo.findAll();
	}

	@PostMapping("/post")
	public Post addPost(@Valid @RequestBody Post post) {
		return repo.save(post);
	}

	@GetMapping("/posts/{text}")
	public ResponseEntity<List<Post>> search(@PathVariable String text) {
		if (text == null || text.isBlank()) {
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok(srepo.findByText(text.trim()));
	}
}
