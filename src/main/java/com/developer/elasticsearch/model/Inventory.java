package com.developer.elasticsearch.model;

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
@Document(indexName = "inventories")
public class Inventory {
	@Id
	private String id;

	@Field(type = FieldType.Keyword)
	private String productId;

	@Field(type = FieldType.Keyword)
	private String sku;

	@Field(type = FieldType.Keyword)
	private String location;

	@Field(type = FieldType.Integer)
	private Integer quantity;

	@Field(type = FieldType.Boolean)
	private Boolean available;
}



