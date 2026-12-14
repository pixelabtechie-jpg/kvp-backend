package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.BrandDto;
import com.online.ecom.dto.CategoryDto;
import com.online.ecom.dto.CreateSkuRequestDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.ProductFilterRequest;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.dto.SubCategoryDto;
import com.online.ecom.serviceinterface.CatalogService;
import com.online.ecom.serviceinterface.ProductImageService;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final CatalogService catalogService;
    
    @Autowired
    private ProductImageService productImageService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    // ---------------- CATEGORY ----------------
    @PostMapping("/categories")
    public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@RequestBody CategoryDto dto) {
        CategoryDto category = catalogService.createCategory(dto);
        ApiResponse<CategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "Category created successfully", category
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllCategories() {
        List<CategoryDto> categories = catalogService.getAllCategories();
        ApiResponse<List<CategoryDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Categories fetched successfully", categories
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<ApiResponse<CategoryDto>> getCategoryById(@PathVariable UUID id) {
        CategoryDto category = catalogService.getCategoryById(id);
        ApiResponse<CategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Category fetched successfully", category
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<ApiResponse<CategoryDto>> updateCategory(@PathVariable UUID id, @RequestBody CategoryDto dto) {
        CategoryDto updated = catalogService.updateCategory(id, dto);
        ApiResponse<CategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Category updated successfully", updated
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable UUID id) {
        catalogService.deleteCategory(id);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Category deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }

    // ---------------- SUBCATEGORY ----------------
    @PostMapping("/categories/{categoryId}/subcategories")
    public ResponseEntity<ApiResponse<SubCategoryDto>> createSubCategory(@PathVariable UUID categoryId,
                                                                         @RequestBody SubCategoryDto dto) {
        SubCategoryDto subCategory = catalogService.createSubCategory(categoryId, dto);
        ApiResponse<SubCategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "SubCategory created successfully", subCategory
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    @GetMapping("/categories/{categoryId}/subcategories")
    public ResponseEntity<ApiResponse<List<SubCategoryDto>>> getSubCategoriesByCategory(@PathVariable UUID categoryId) {
        List<SubCategoryDto> subCategories = catalogService.getSubCategoriesByCategory(categoryId);
        ApiResponse<List<SubCategoryDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SubCategories fetched successfully", subCategories
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/subcategories/{id}")
    public ResponseEntity<ApiResponse<SubCategoryDto>> getSubCategoryById(@PathVariable UUID id) {
        SubCategoryDto subCategory = catalogService.getSubCategoryById(id);
        ApiResponse<SubCategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SubCategory fetched successfully", subCategory
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/subcategories/{id}")
    public ResponseEntity<ApiResponse<SubCategoryDto>> updateSubCategory(@PathVariable UUID id, @RequestBody SubCategoryDto dto) {
        SubCategoryDto updated = catalogService.updateSubCategory(id, dto);
        ApiResponse<SubCategoryDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SubCategory updated successfully", updated
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/subcategories/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSubCategory(@PathVariable UUID id) {
        catalogService.deleteSubCategory(id);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SubCategory deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/subcategories/all")
    public ResponseEntity<ApiResponse<List<SubCategoryDto>>> getAllSubCategories() {
        List<SubCategoryDto> subCategories = catalogService.getAllSubCategories();
        ApiResponse<List<SubCategoryDto>> response = new ApiResponse<>(
            200,
            "SUCCESS",
            "All subcategories fetched successfully",
            subCategories
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/subcategories/filter")
    public ResponseEntity<ApiResponse<List<SubCategoryDto>>> filterSubCategories(
            @RequestParam(required = false) UUID categoryId) {

        List<SubCategoryDto> subCategories = catalogService.filterSubCategories(categoryId);

        ApiResponse<List<SubCategoryDto>> response = new ApiResponse<>(
            200,
            "SUCCESS",
            categoryId == null
                ? "All subcategories fetched successfully"
                : "Subcategories for category " + categoryId + " fetched successfully",
            subCategories
        );

        return ResponseEntity.ok(response);
    }
    
    // ---------------- BRAND ----------------
    @PostMapping("/brands")
    public ResponseEntity<ApiResponse<BrandDto>> createBrand(@RequestBody BrandDto dto) {
        BrandDto brand = catalogService.createBrand(dto);
        ApiResponse<BrandDto> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "Brand created successfully", brand
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    @GetMapping("/brands")
    public ResponseEntity<ApiResponse<List<BrandDto>>> getAllBrands() {
        List<BrandDto> brands = catalogService.getAllBrands();
        ApiResponse<List<BrandDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Brands fetched successfully", brands
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/brands/{id}")
    public ResponseEntity<ApiResponse<BrandDto>> getBrandById(@PathVariable UUID id) {
        BrandDto brand = catalogService.getBrandById(id);
        ApiResponse<BrandDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Brand fetched successfully", brand
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/brands/{id}")
    public ResponseEntity<ApiResponse<BrandDto>> updateBrand(@PathVariable UUID id, @RequestBody BrandDto dto) {
        BrandDto updated = catalogService.updateBrand(id, dto);
        ApiResponse<BrandDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Brand updated successfully", updated
        );
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/brands/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBrand(@PathVariable UUID id) {
        catalogService.deleteBrand(id);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Brand deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }

 // ---------------- PRODUCT ----------------
    @PostMapping("/subcategories/{subCategoryId}/brands/{brandId}/products")
    public ResponseEntity<ApiResponse<ProductDto>> createProduct(@PathVariable UUID subCategoryId,
                                                                 @PathVariable UUID brandId,
                                                                 @RequestBody ProductDto dto) {
        ProductDto product = catalogService.createProduct(subCategoryId, brandId, dto);
        ApiResponse<ProductDto> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "Product created successfully", product
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductDto>> getProductById(@PathVariable UUID id) {
        ProductDto product = catalogService.getProductById(id);
        ApiResponse<ProductDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Product fetched successfully", product
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductDto>> updateProduct(@PathVariable UUID id,
                                                                 @RequestBody ProductDto dto) {
        ProductDto updated = catalogService.updateProduct(id, dto);
        ApiResponse<ProductDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Product updated successfully", updated
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable UUID id) {
        catalogService.deleteProduct(id);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Product deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/subcategories/{subCategoryId}/products")
    public ResponseEntity<ApiResponse<List<ProductDto>>> getProductsBySubCategory(@PathVariable UUID subCategoryId) {
        List<ProductDto> products = catalogService.getProductsBySubCategory(subCategoryId);
        ApiResponse<List<ProductDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Products fetched successfully", products
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/brands/{brandId}/products")
    public ResponseEntity<ApiResponse<List<ProductDto>>> getProductsByBrand(@PathVariable UUID brandId) {
        List<ProductDto> products = catalogService.getProductsByBrand(brandId);
        ApiResponse<List<ProductDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Products fetched successfully", products
        );
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<ProductDto>>> getAllProducts() {
        List<ProductDto> products = catalogService.getAllProducts();
        
        String message = products.isEmpty() ? 
            "No products found" : 
            "Products retrieved successfully";
        
        ApiResponse<List<ProductDto>> response = new ApiResponse<>(
            200,
            "SUCCESS",
            message,
            products
        );
        
        return ResponseEntity.ok(response);
    }

    // Optional: Paginated endpoint
    @GetMapping("/products/paginated")
    public ResponseEntity<ApiResponse<Page<ProductDto>>> getAllProductsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "productTitle") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        
        Page<ProductDto> products = catalogService.getAllProductsPaginated(page, size, sortBy, sortDirection);
        
        ApiResponse<Page<ProductDto>> response = new ApiResponse<>(
            200,
            "SUCCESS",
            "Products retrieved successfully",
            products
        );
        
        return ResponseEntity.ok(response);
    }
    
 // ---------------- SKU ----------------
    
//    @PostMapping("/products/{productId}/skus/bulk")
//    public ResponseEntity<ApiResponse<List<SkuDto>>> createSkus(
//            @PathVariable UUID productId,
//            @RequestBody List<SkuDto> dtos) {
//        List<SkuDto> created = catalogService.createSkus(productId, dtos);
//        return ResponseEntity.status(HttpStatus.SC_CREATED)
//                .body(new ApiResponse<>(200, "SUCCESS", "SKUs created successfully", created));
//    }
    
 // ---------------- Single SKU ----------------
    @PostMapping("/products/{productId}/skus")
    public ResponseEntity<ApiResponse<SkuDto>> createSku(@PathVariable UUID productId,
                                                         @RequestBody SkuDto dto) {
        SkuDto sku = catalogService.createSku(productId, dto);
        ApiResponse<SkuDto> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "SKU created successfully", sku
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    // ---------------- Bulk SKUs ----------------
    @PostMapping("/products/{productId}/skus/bulk")
    public ResponseEntity<ApiResponse<List<SkuDto>>> createSkus(
            @PathVariable UUID productId,
            @RequestBody List<CreateSkuRequestDto> requests) {

        List<SkuDto> created = catalogService.createSkus(productId, requests);
        ApiResponse<List<SkuDto>> response = new ApiResponse<>(
            HttpStatus.SC_CREATED, "SUCCESS", "SKUs created successfully", created
        );
        return ResponseEntity.status(HttpStatus.SC_CREATED).body(response);
    }

    // ---------------- SKU Images ----------------
    @PostMapping(value = "/{skuId}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<List<ProductImageDto>>> uploadSkuImages(
            @PathVariable UUID skuId,
            @RequestParam("images") List<MultipartFile> images) {
        
        List<ProductImageDto> uploadedImages = catalogService.uploadSkuImages(skuId, images);
        ApiResponse<List<ProductImageDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Images uploaded successfully", uploadedImages
        );
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{skuId}/images")
    public ResponseEntity<ApiResponse<List<ProductImageDto>>> getSkuImages(
            @PathVariable UUID skuId) {
        
        List<ProductImageDto> images = catalogService.getSkuImages(skuId);
        ApiResponse<List<ProductImageDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Images retrieved successfully", images
        );
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{skuId}/images/{imageId}")
    public ResponseEntity<ApiResponse<Void>> deleteSkuImage(
            @PathVariable UUID skuId,
            @PathVariable UUID imageId) {
        
        catalogService.deleteSkuImage(imageId);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "Image deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }   


    @GetMapping("/skus/{id}")
    public ResponseEntity<ApiResponse<SkuDto>> getSkuById(@PathVariable UUID id) {
        SkuDto sku = catalogService.getSkuById(id);
        ApiResponse<SkuDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SKU fetched successfully", sku
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/skus/{id}")
    public ResponseEntity<ApiResponse<SkuDto>> updateSku(@PathVariable UUID id,
                                                         @RequestBody SkuDto dto) {
        SkuDto updated = catalogService.updateSku(id, dto);
        ApiResponse<SkuDto> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SKU updated successfully", updated
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/skus/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSku(@PathVariable UUID id) {
        catalogService.deleteSku(id);
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SKU deleted successfully", null
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{productId}/skus")
    public ResponseEntity<ApiResponse<List<SkuDto>>> getSkusByProduct(@PathVariable UUID productId) {
        List<SkuDto> skus = catalogService.getSkusByProduct(productId);
        ApiResponse<List<SkuDto>> response = new ApiResponse<>(
            HttpStatus.SC_OK, "SUCCESS", "SKUs fetched successfully", skus
        );
        return ResponseEntity.ok(response);
    }
    
//    
//    @GetMapping("/products/filter")
//    public List<ProductDto> filterProducts(
//            @RequestParam(required = false) UUID categoryId,
//            @RequestParam(required = false) UUID subCategoryId,
//            @RequestParam(required = false) UUID brandId) {
//        return catalogService.filterProducts(categoryId, subCategoryId, brandId);
//    }

    
    
    @GetMapping("/products/filter")
    public ResponseEntity<ApiResponse<List<ProductDto>>> filterProducts(
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID subCategoryId,
            @RequestParam(required = false) UUID brandId) {

        List<ProductDto> products = catalogService.filterProducts(categoryId, subCategoryId, brandId);
        ApiResponse<List<ProductDto>> response = new ApiResponse<>(
            200,
            "SUCCESS",
            "Products fetched successfully",
            products
        );
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/categories/{categoryId}/products")
    public ResponseEntity<ApiResponse<List<ProductDto>>> getFilteredProducts(
            @PathVariable UUID categoryId,
            @RequestParam String attributeName,
            @RequestParam String value) {

        List<ProductDto> products = catalogService.getProductsByCategoryAndAttribute(categoryId, attributeName, value);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Filtered products fetched successfully", products));
    }
    
    @PostMapping("/categories/{categoryId}/products/filter")
    public ResponseEntity<ApiResponse<List<ProductDto>>> filterProducts(
            @PathVariable UUID categoryId,
            @RequestBody ProductFilterRequest request) {

        List<ProductDto> products = catalogService.getProductsByCategoryAndAttributes(
            categoryId,
            request.getSubCategoryId(),
            request.getBrandId(),
            request.getFilters()
        );

        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Filtered products fetched successfully", products));
    }



 }