package com.example.joblisting.model;

import java.util.Arrays;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "JobPost")
public class Post {

	@NotBlank(message = "profile is required")
	@Size(max = 120)
	private String profile;

	@NotBlank(message = "desc is required")
	@Size(max = 2000)
	private String desc;

	@Min(value = 0, message = "exp must be >= 0")
	private int exp;

	@NotEmpty(message = "techs is required")
	private String[] techs;

	public String getProfile() { return profile; }
	public void setProfile(String profile) { this.profile = profile; }
	public String getDesc() { return desc; }
	public void setDesc(String desc) { this.desc = desc; }
	public int getExp() { return exp; }
	public void setExp(int exp) { this.exp = exp; }
	public String[] getTechs() { return techs; }
	public void setTechs(String[] techs) { this.techs = techs; }

	public Post() {}

	@Override
	public String toString() {
		return "Post [profile=" + profile + ", desc=" + desc + ", exp=" + exp + ", techs=" + Arrays.toString(techs) + "]";
	}
}
