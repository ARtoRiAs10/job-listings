package com.example.joblisting.repository;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import com.example.joblisting.model.Post;

/**
 * Text search over techs/desc/profile.
 * Previously used Atlas-only `$search` against a hard-coded database/collection;
 * now a portable case-insensitive regex query via MongoTemplate (works on local
 * MongoDB too), sorted by experience, capped at 5 results (original behaviour).
 */
@Component
public class SearchRepositoryImpl implements SearchRepository {

	private final MongoTemplate mongoTemplate;

	@Value("${joblisting.collection:JobPost}")
	private String collection;

	public SearchRepositoryImpl(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	@Override
	public List<Post> findByText(String text) {
		return mongoTemplate.find(buildQuery(text), Post.class, collection);
	}

	/** Pure query construction (unit-tested without a MongoTemplate mock). */
	public static Query buildQuery(String text) {
		Pattern pattern = Pattern.compile(Pattern.quote(text), Pattern.CASE_INSENSITIVE);
		Criteria criteria = new Criteria().orOperator(
				Criteria.where("techs").regex(pattern),
				Criteria.where("desc").regex(pattern),
				Criteria.where("profile").regex(pattern));
		return new Query(criteria).with(Sort.by(Sort.Direction.ASC, "exp")).limit(5);
	}
}
