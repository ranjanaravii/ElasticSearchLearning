package com.developer.elasticsearch.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.client.elc.QueryBuilders;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import com.developer.elasticsearch.model.Catalog;
import com.developer.elasticsearch.model.Inventory;
import com.developer.elasticsearch.model.Product;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {
	private final ElasticsearchOperations elasticsearchOperations;

	public Page<Product> searchProducts(String queryText, int page, int size) {
		var pageable = PageRequest.of(page, size);
		var nativeQuery = NativeQuery.builder()
			.withQuery(q -> q.multiMatch(mm -> mm
				.query(queryText)
				.fields("name^3", "description^2", "category", "tags")))
			.withPageable(pageable)
			.build();

		SearchHits<Product> hits = elasticsearchOperations.search(nativeQuery, Product.class);
		return toPage(hits, pageable);
	}

	public Page<Catalog> searchCatalogs(String queryText, int page, int size) {
		var pageable = PageRequest.of(page, size);
		var nativeQuery = NativeQuery.builder()
			.withQuery(q -> q.multiMatch(mm -> mm
				.query(queryText)
				.fields("name^3", "description^2")))
			.withPageable(pageable)
			.build();

		SearchHits<Catalog> hits = elasticsearchOperations.search(nativeQuery, Catalog.class);
		return toPage(hits, pageable);
	}

	public Page<Inventory> searchInventories(String queryText, int page, int size) {
		var pageable = PageRequest.of(page, size);
		var nativeQuery = NativeQuery.builder()
			.withQuery(q -> q.multiMatch(mm -> mm
				.query(queryText)
				.fields("sku^3", "location^2", "productId")))
			.withPageable(pageable)
			.build();

		SearchHits<Inventory> hits = elasticsearchOperations.search(nativeQuery, Inventory.class);
		return toPage(hits, pageable);
	}

	private static <T> Page<T> toPage(SearchHits<T> hits, PageRequest pageable) {
		List<T> content = hits.getSearchHits().stream()
			.map(SearchHit::getContent)
			.collect(Collectors.toList());
		return new PageImpl<>(content, pageable, hits.getTotalHits());
	}
}



