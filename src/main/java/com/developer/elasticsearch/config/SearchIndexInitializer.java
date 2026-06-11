package com.developer.elasticsearch.config;

import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Component;

import com.developer.elasticsearch.model.Catalog;
import com.developer.elasticsearch.model.Inventory;
import com.developer.elasticsearch.model.Product;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SearchIndexInitializer {
	private final ElasticsearchOperations elasticsearchOperations;

	@PostConstruct
	public void initializeIndices() {
		createIndexIfMissing(Product.class);
		createIndexIfMissing(Catalog.class);
		createIndexIfMissing(Inventory.class);
	}

	private <T> void createIndexIfMissing(Class<T> entityClass) {
		IndexOperations indexOps = elasticsearchOperations.indexOps(entityClass);
		if (!indexOps.exists()) {
			indexOps.create();
			indexOps.putMapping(indexOps.createMapping(entityClass));
		}
	}
}



