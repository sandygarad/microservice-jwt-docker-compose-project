package com.product.product_service.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product.product_service.dao.ProductRequest;
import com.product.product_service.dao.ProductResponse;
import com.product.product_service.exception.ProductAlreadyPresentException;
import com.product.product_service.exception.ProductNotFoundException;
import com.product.product_service.model.Product;
import com.product.product_service.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductService {
	public static final Logger log = LoggerFactory.getLogger(ProductService.class);

	private final ProductRepository repo;
	private final ModelMapper mapper;
	
	public ProductService(ProductRepository repo, ModelMapper mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}
	
	@Transactional
	public ProductResponse createProduct(ProductRequest request) {
		log.info("Creating product with SKU: {}", request.getSkuCode());
		if(repo.existsBySkuCode(request.getSkuCode())) {
			throw new ProductAlreadyPresentException("Product already present with SKU: " + request.getSkuCode());
		}
		Product product = mapToEntity(request);
		repo.save(product);
		log.info("Product created successfully with product id {} " + product.getId());
		return mapToResponse(product);
	}
	private ProductResponse mapToResponse(Product product) {
		return new ProductResponse(
				product.getId(),
				product.getName(),product.getDescription(),product.getSkuCode(),product.getPrice());
				
	}
	private Product mapToEntity(ProductRequest request) {
		return mapper.map(request, Product.class);
	}
	public ProductResponse getProductByProductId(int id) {
		Product product = repo.findById(id)
							  .orElseThrow(() -> 
								  new ProductNotFoundException("Product is not present with id {} " + id + " in database")
							  );
		return mapToResponse(product);
	}
	public boolean isProductExists(String skuCode) {
		
		return repo.existsBySkuCode(skuCode);
	}
	public void deleteProductByProductId(int id) {
		if(!repo.existsById(id)) {
			throw new ProductNotFoundException("Produt not found with id {} " + id);
		}
		repo.deleteById(id);
		log.info("Product with id {} " + id + " deleted successfully");
		
	}
	public List<ProductResponse> getAllProducts() {
		List<Product> products = repo.findAll();
		if(products.isEmpty()) {
			throw new ProductNotFoundException("currrently Products are not there.");
		}
		return products.stream()
				.map(this::mapToResponse)
				.toList();
	}
	
}
