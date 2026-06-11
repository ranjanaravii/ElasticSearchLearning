package com.developer.elasticsearch.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "products")
public class Product {
	@Id
	private String id;

	@Field(type = FieldType.Text)
	private String name;

	@Field(type = FieldType.Text)
	private String description;

	@Field(type = FieldType.Keyword)
	private String category;

	@Field(type = FieldType.Double)
	private BigDecimal price;

	@Field(type = FieldType.Boolean)
	private Boolean available;

	@Field(type = FieldType.Keyword)
	private List<String> tags;

	@Field(type = FieldType.Date)
	private Instant updatedAt;
}



