//package com.online.ecom.service.impl;
//
//import java.util.List;
//import java.util.UUID;
//import java.util.stream.Collectors;
//
//import org.springframework.stereotype.Service;
//
//import com.online.ecom.dto.BrandDto;
//import com.online.ecom.dto.CategoryDto;
//import com.online.ecom.dto.ProductDto;
//import com.online.ecom.dto.SkuDto;
//import com.online.ecom.dto.SubCategoryDto;
//import com.online.ecom.mapper.CatalogMapper;
//import com.online.ecom.model.Brand;
//import com.online.ecom.model.Category;
//import com.online.ecom.model.Product;
//import com.online.ecom.model.Sku;
//import com.online.ecom.model.SubCategory;
//import com.online.ecom.repository.BrandRepository;
//import com.online.ecom.repository.CategoryRepository;
//import com.online.ecom.repository.ProductRepository;
//import com.online.ecom.repository.SkuRepository;
//import com.online.ecom.repository.SubCategoryRepository;
//import com.online.ecom.serviceinterface.CatalogService;
//
//import jakarta.transaction.Transactional;
//
//@Service
//@Transactional
//public class CatalogServiceImplHybridApproach implements CatalogService {
//
//    private final CategoryRepository categoryRepo;
//    private final SubCategoryRepository subCategoryRepo;
//    private final BrandRepository brandRepo;
//    private final ProductRepository productRepo;
//    private final SkuRepository skuRepo;
//    private final CatalogMapper catalogMapper; // inject mapper
//
//    public CatalogServiceImplHybridApproach(CategoryRepository categoryRepo,
//                              SubCategoryRepository subCategoryRepo,
//                              BrandRepository brandRepo,
//                              ProductRepository productRepo,
//                              SkuRepository skuRepo,
//                              CatalogMapper catalogMapper) {
//        this.categoryRepo = categoryRepo;
//        this.subCategoryRepo = subCategoryRepo;
//        this.brandRepo = brandRepo;
//        this.productRepo = productRepo;
//        this.skuRepo = skuRepo;
//        this.catalogMapper = catalogMapper;
//    }
//
//    // ---------------- CATEGORY ----------------
//    @Override
//    public CategoryDto createCategory(CategoryDto dto) {
//        Category category = catalogMapper.toCategoryEntity(dto);
//        Category saved = categoryRepo.save(category);
//        return catalogMapper.toCategoryDto(saved, subCategoryRepo.findByCategoryId(saved.getId()));
//    }
//
//    @Override
//    public List<CategoryDto> getAllCategories() {
//        return categoryRepo.findAll().stream()
//            .map(c -> catalogMapper.toCategoryDto(c, subCategoryRepo.findByCategoryId(c.getId())))
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public CategoryDto getCategoryById(UUID categoryId) {
//        Category category = categoryRepo.findById(categoryId).orElseThrow();
//        return catalogMapper.toCategoryDto(category, subCategoryRepo.findByCategoryId(categoryId));
//    }
//
//    @Override
//    public CategoryDto updateCategory(UUID categoryId, CategoryDto dto) {
//        Category category = categoryRepo.findById(categoryId).orElseThrow();
//        catalogMapper.updateCategoryEntity(category, dto);
//        Category updated = categoryRepo.save(category);
//        return catalogMapper.toCategoryDto(updated, subCategoryRepo.findByCategoryId(categoryId));
//    }
//
//    @Override
//    public void deleteCategory(UUID categoryId) {
//        categoryRepo.deleteById(categoryId);
//    }
//
//    // ---------------- SUBCATEGORY ----------------
//    @Override
//    public SubCategoryDto createSubCategory(UUID categoryId, SubCategoryDto dto) {
//        SubCategory subCategory = catalogMapper.toSubCategoryEntity(dto, categoryId);
//        SubCategory saved = subCategoryRepo.save(subCategory);
//        return catalogMapper.toSubCategoryDto(saved);
//    }
//
//    @Override
//    public List<SubCategoryDto> getSubCategoriesByCategory(UUID categoryId) {
//        return subCategoryRepo.findByCategoryId(categoryId).stream()
//            .map(catalogMapper::toSubCategoryDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<SubCategoryDto> getAllSubCategories() {
//        return subCategoryRepo.findAll().stream()
//            .map(catalogMapper::toSubCategoryDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public SubCategoryDto getSubCategoryById(UUID subCategoryId) {
//        SubCategory sc = subCategoryRepo.findById(subCategoryId).orElseThrow();
//        return catalogMapper.toSubCategoryDto(sc);
//    }
//
//    @Override
//    public SubCategoryDto updateSubCategory(UUID subCategoryId, SubCategoryDto dto) {
//        SubCategory sc = subCategoryRepo.findById(subCategoryId).orElseThrow();
//        catalogMapper.updateSubCategoryEntity(sc, dto);
//        SubCategory updated = subCategoryRepo.save(sc);
//        return catalogMapper.toSubCategoryDto(updated);
//    }
//
//    @Override
//    public void deleteSubCategory(UUID subCategoryId) {
//        subCategoryRepo.deleteById(subCategoryId);
//    }
//
//    @Override
//    public List<SubCategoryDto> filterSubCategories(UUID categoryId) {
//        List<SubCategory> subCategories = (categoryId == null)
//            ? subCategoryRepo.findAll()
//            : subCategoryRepo.findByCategoryId(categoryId);
//        return subCategories.stream()
//            .map(catalogMapper::toSubCategoryDto)
//            .collect(Collectors.toList());
//    }
//
//    // ---------------- BRAND ----------------
//    @Override
//    public BrandDto createBrand(BrandDto dto) {
//        Brand brand = catalogMapper.toBrandEntity(dto);
//        Brand saved = brandRepo.save(brand);
//        return catalogMapper.toBrandDto(saved);
//    }
//
//    @Override
//    public List<BrandDto> getAllBrands() {
//        return brandRepo.findAll().stream()
//            .map(catalogMapper::toBrandDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public BrandDto getBrandById(UUID brandId) {
//        Brand brand = brandRepo.findById(brandId).orElseThrow();
//        return catalogMapper.toBrandDto(brand);
//    }
//
//    @Override
//    public BrandDto updateBrand(UUID brandId, BrandDto dto) {
//        Brand brand = brandRepo.findById(brandId).orElseThrow();
//        catalogMapper.updateBrandEntity(brand, dto);
//        Brand updated = brandRepo.save(brand);
//        return catalogMapper.toBrandDto(updated);
//    }
//
//    @Override
//    public void deleteBrand(UUID brandId) {
//        brandRepo.deleteById(brandId);
//    }
//
//    // ---------------- PRODUCT ----------------
//    @Override
//    public ProductDto createProduct(UUID subCategoryId, UUID brandId, ProductDto dto) {
//        SubCategory subCategory = subCategoryRepo.findById(subCategoryId).orElseThrow();
//        Brand brand = brandRepo.findById(brandId).orElseThrow();
//        Product product = catalogMapper.toProductEntity(dto, subCategory.getCategoryId(), subCategoryId, brandId);
//        Product saved = productRepo.save(product);
//        return catalogMapper.toProductDto(saved);
//    }
//
//    @Override
//    public List<ProductDto> getProductsBySubCategory(UUID subCategoryId) {
//        return productRepo.findBySubCategoryId(subCategoryId).stream()
//            .map(catalogMapper::toProductDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<ProductDto> getProductsByBrand(UUID brandId) {
//        return productRepo.findByBrandId(brandId).stream()
//            .map(catalogMapper::toProductDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public ProductDto getProductById(UUID productId) {
//        Product product = productRepo.findById(productId).orElseThrow();
//        return catalogMapper.toProductDto(product);
//    }
//
//    @Override
//    public ProductDto updateProduct(UUID productId, ProductDto dto) {
//        Product product = productRepo.findById(productId).orElseThrow();
//        catalogMapper.updateProductEntity(product, dto);
//        Product updated = productRepo.save(product);
//        return catalogMapper.toProductDto(updated);
//    }
//
//    @Override
//    public void deleteProduct(UUID productId) {
//        productRepo.deleteById(productId);
//    }
//
//    @Override
//    public List<ProductDto> filterProducts(UUID categoryId, UUID subCategoryId, UUID brandId) {
//        List<Product> products;
//        if (categoryId != null && brandId != null) {
//            List<UUID> subCategoryIds = subCategoryRepo.findByCategoryId(categoryId)
//                .stream().map(SubCategory::getId).collect(Collectors.toList());
//            products = productRepo.findByBrandIdAndSubCategoryIdIn(brandId, subCategoryIds);
//        } else if (subCategoryId != null && brandId != null) {
//            products = productRepo.findByBrandIdAndSubCategoryId(brandId, subCategoryId);
//        } else if (categoryId != null) {
//            List<UUID> subCategoryIds = subCategoryRepo.findByCategoryId(categoryId)
//                .stream().map(SubCategory::getId).collect(Collectors.toList());
//            products = productRepo.findBySubCategoryIdIn(subCategoryIds);
//        } else if (subCategoryId != null) {
//            products = productRepo.findBySubCategoryId(subCategoryId);
//        } else if (brandId != null) {
//            products = productRepo.findByBrandId(brandId);
//        } else {
//            products = productRepo.findAll();
//        }
//        return products.stream()
//            .map(catalogMapper::toProductDto)
//            .collect(Collectors.toList());
//    }
//
//    // ---------------- SKU ----------------
//    @Override
//    public SkuDto createSku(UUID productId, SkuDto dto) {
//        Product product = productRepo.findById(productId).orElseThrow();
//        Sku sku = catalogMapper.toSkuEntity(dto, productId);
//        Sku saved = skuRepo.save(sku);
//        return catalogMapper.toSkuDto(saved);
//    }
//
//    @Override
//    public List<SkuDto> getSkusByProduct(UUID productId) {
//        return skuRepo.findByProductId(productId).stream()
//            .map(catalogMapper::toSkuDto)
//            .collect(Collectors.toList());
//    }
//
//    @Override
//    public SkuDto getSkuById(UUID skuId) {
//        Sku sku = skuRepo.findById(skuId).orElseThrow();
//        return catalogMapper.toSkuDto(sku);
//    }
//
//    @Override
//    public SkuDto updateSku(UUID skuId, SkuDto dto) {
//        Sku sku = skuRepo.findById(skuId).orElseThrow();
//
//        // ✅ update fields from DTO
//        sku.setSkuCode(dto.getSkuCode());
//        sku.setPrice(dto.getPrice());
//        sku.setStockQuantity(dto.getStockQuantity());
//
//        Sku updated = skuRepo.save(sku);
//
//        return catalogMapper.toSkuDto(updated);
//    }
//
//    @Override
//    public void deleteSku(UUID skuId) {
//        skuRepo.deleteById(skuId);
//    }
//}