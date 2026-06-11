package com.developer.elasticsearch.controller;

import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.developer.elasticsearch.model.Catalog;
import com.developer.elasticsearch.model.Inventory;
import com.developer.elasticsearch.model.Product;
import com.developer.elasticsearch.service.SearchService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/search")
@Validated
@RequiredArgsConstructor
public class SearchController {
	private final SearchService searchService;

	@GetMapping("/products")
	public Page<Product> searchProducts(
		@RequestParam @NotBlank String q,
		@RequestParam(defaultValue = "0") @Min(0) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(200) int size
	) {
		return searchService.searchProducts(q, page, size);
	}

	@GetMapping("/catalogs")
	public Page<Catalog> searchCatalogs(
		@RequestParam @NotBlank String q,
		@RequestParam(defaultValue = "0") @Min(0) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(200) int size
	) {
		return searchService.searchCatalogs(q, page, size);
	}

	@GetMapping("/inventories")
	public Page<Inventory> searchInventories(
		@RequestParam @NotBlank String q,
		@RequestParam(defaultValue = "0") @Min(0) int page,
		@RequestParam(defaultValue = "10") @Min(1) @Max(200) int size
	) {
		return searchService.searchInventories(q, page, size);
	}
}



