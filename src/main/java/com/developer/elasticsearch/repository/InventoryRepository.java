package com.developer.elasticsearch.repository;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import com.developer.elasticsearch.model.Inventory;

@Repository
public interface InventoryRepository extends ElasticsearchRepository<Inventory, String> {
}



