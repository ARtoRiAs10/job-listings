package com.example.joblisting.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.joblisting.model.Post;
import com.example.joblisting.repository.PostRepository;
import com.example.joblisting.repository.SearchRepository;

@WebMvcTest(PostController.class)
class PostControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private PostRepository repo;

	@MockBean
	private SearchRepository srepo;

	private Post sample() {
		Post p = new Post();
		p.setProfile("Java Developer");
		p.setDesc("Build backend services");
		p.setExp(3);
		p.setTechs(new String[] { "Java", "Spring" });
		return p;
	}

	@Test
	void getAllPostsReturnsList() throws Exception {
		when(repo.findAll()).thenReturn(List.of(sample()));
		mockMvc.perform(get("/allPosts"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].profile").value("Java Developer"))
				.andExpect(jsonPath("$[0].techs[0]").value("Java"));
	}

	@Test
	void addPostValidSaves() throws Exception {
		when(repo.save(any(Post.class))).thenAnswer(inv -> inv.getArgument(0));
		mockMvc.perform(post("/post").contentType(MediaType.APPLICATION_JSON)
				.content("{\"profile\":\"Java Developer\",\"desc\":\"Build services\",\"exp\":3,\"techs\":[\"Java\"]}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.profile").value("Java Developer"));
	}

	@Test
	void addPostInvalidBodyReturns400() throws Exception {
		// blank profile + negative exp + empty techs violate @NotBlank/@Min/@NotEmpty
		mockMvc.perform(post("/post").contentType(MediaType.APPLICATION_JSON)
				.content("{\"profile\":\"\",\"desc\":\"\",\"exp\":-1,\"techs\":[]}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void searchDelegatesToRepository() throws Exception {
		when(srepo.findByText("Java")).thenReturn(List.of(sample()));
		mockMvc.perform(get("/posts/Java"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].desc").value("Build backend services"));
	}
}
