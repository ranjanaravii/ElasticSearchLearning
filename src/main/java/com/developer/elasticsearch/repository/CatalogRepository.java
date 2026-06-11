package com.developer.elasticsearch.repository;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import com.developer.elasticsearch.model.Catalog;

@Repository
public interface CatalogRepository extends ElasticsearchRepository<Catalog, String> {
}



