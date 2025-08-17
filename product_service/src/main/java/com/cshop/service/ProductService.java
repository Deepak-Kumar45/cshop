package com.cshop.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.cshop.dto.ProductRequest;
import com.cshop.dto.ProductResponse;
import com.cshop.model.Product;
import com.cshop.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private Logger logger = LoggerFactory.getLogger(getClass());

	private final ProductRepository productRepository;

	public ProductResponse createProduct(ProductRequest dto) {
		Product product = Product.builder()
				.name(dto.getName())
				.description(dto.getDescription())
				.price(dto.getPrice())
				.build();
		Product savedProduct = this.productRepository.save(product);
		logger.info(String.format("Product created with id -> %s ", savedProduct.getProductId()));
		return this.prodctToProductResponse(savedProduct);
	}

	public List<ProductResponse> getAllProducts() {
		List<Product> allProducts = productRepository.findAll();
		return allProducts.stream().map(product -> prodctToProductResponse(product)).toList();
	}

	private ProductResponse prodctToProductResponse(Product product) {
		return ProductResponse.builder().description(product.getDescription()).name(product.getName())
				.productId(product.getProductId()).price(product.getPrice()).build();
	}
}