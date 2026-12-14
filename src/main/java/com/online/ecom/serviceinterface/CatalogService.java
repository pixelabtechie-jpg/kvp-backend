package com.online.ecom.serviceinterface;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import com.online.ecom.dto.AttributeFilterDto;
import com.online.ecom.dto.BrandDto;
import com.online.ecom.dto.CategoryDto;
import com.online.ecom.dto.CreateSkuRequestDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.dto.SubCategoryDto;

public interface CatalogService {

    // Category
    CategoryDto createCategory(CategoryDto categoryDto);
    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(UUID categoryId);
    CategoryDto updateCategory(UUID categoryId, CategoryDto dto);
    void deleteCategory(UUID categoryId);

    // SubCategory
    SubCategoryDto createSubCategory(UUID categoryId, SubCategoryDto subCategoryDto);
    List<SubCategoryDto> getSubCategoriesByCategory(UUID categoryId);
	SubCategoryDto getSubCategoryById(UUID subCategoryId);
	SubCategoryDto updateSubCategory(UUID subCategoryId, SubCategoryDto dto);
	void deleteSubCategory(UUID subCategoryId);
	List<SubCategoryDto> getAllSubCategories();
	List<SubCategoryDto> filterSubCategories(UUID categoryId);


    // Brand
    BrandDto createBrand(BrandDto brandDto);
    List<BrandDto> getAllBrands();
    BrandDto getBrandById(UUID brandId);
    BrandDto updateBrand(UUID brandId, BrandDto dto);
	void deleteBrand(UUID brandId);

    // Product
    ProductDto createProduct(UUID subCategoryId, UUID brandId, ProductDto productDto);
    List<ProductDto> getProductsBySubCategory(UUID subCategoryId);
    List<ProductDto> getProductsByBrand(UUID brandId);
    ProductDto getProductById(UUID productId);
	ProductDto updateProduct(UUID productId, ProductDto dto);
	void deleteProduct(UUID productId);
	// In CatalogService.java interface
	List<ProductDto> getAllProducts();

    // SKU
    SkuDto createSku(UUID productId, SkuDto skuDto);
    List<SkuDto> getSkusByProduct(UUID productId);
	SkuDto getSkuById(UUID skuId);
	SkuDto updateSku(UUID skuId, SkuDto dto);
	void deleteSku(UUID skuId);
	List<ProductDto> filterProducts(UUID categoryId, UUID subCategoryId, UUID brandId);
//	List<SkuDto> createSkus(UUID productId, List<SkuDto> dtos);
	List<SkuDto> createSkus(UUID productId, List<CreateSkuRequestDto> requests);
	void deleteSkuImage(UUID imageId);
	List<ProductImageDto> getSkuImages(UUID skuId);
	List<ProductImageDto> uploadSkuImages(UUID skuId, List<MultipartFile> imageFiles);
	List<ProductDto> getProductsByCategoryAndAttribute(UUID categoryId, String attributeName, String value);
	List<ProductDto> getProductsByCategoryAndAttributes(UUID categoryId,
            UUID subCategoryId,
            UUID brandId,
            List<AttributeFilterDto> filters);
	Page<ProductDto> getAllProductsPaginated(int page, int size, String sortBy, String sortDirection);

	
	
	
	
}
