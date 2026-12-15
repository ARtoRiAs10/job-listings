package com.example.joblisting.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.core.query.Query;

class SearchRepositoryImplTest {

	@Test
	void buildQueryHasTextRegexSortAndLimit() {
		Query q = SearchRepositoryImpl.buildQuery("Java");
		assertEquals(5, q.getLimit());
		assertTrue(q.getSortObject().toString().contains("exp"), q.getSortObject().toString());
		String queryString = q.getQueryObject().toString();
		assertTrue(queryString.contains("Java"), queryString);
		assertTrue(queryString.contains("techs") && queryString.contains("desc") && queryString.contains("profile"), queryString);
	}

	@Test
	void buildQueryQuotesRegexMetacharacters() {
		Query q = SearchRepositoryImpl.buildQuery("C++");
		String queryString = q.getQueryObject().toString();
		assertTrue(queryString.contains("\\QC++\\E"), queryString); // Pattern.quote form
	}
}
