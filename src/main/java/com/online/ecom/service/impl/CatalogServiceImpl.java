package com.online.ecom.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.online.ecom.dto.AttributeFilterDto;
import com.online.ecom.dto.AttributeWithValuesDto;
import com.online.ecom.dto.BrandDto;
import com.online.ecom.dto.CategoryAttributesDto;
import com.online.ecom.dto.CategoryDto;
import com.online.ecom.dto.CreateSkuRequestDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.dto.SkuAttributeDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.dto.SubCategoryDto;
import com.online.ecom.exception.DuplicateSkuCodeException;
import com.online.ecom.exception.ResourceNotFoundException;
import com.online.ecom.model.Attribute;
import com.online.ecom.model.AttributeValue;
import com.online.ecom.model.Brand;
import com.online.ecom.model.Category;
import com.online.ecom.model.Product;
import com.online.ecom.model.ProductImage;
import com.online.ecom.model.Sku;
import com.online.ecom.model.SkuAttribute;
import com.online.ecom.model.SubCategory;
import com.online.ecom.repository.AttributeRepository;
import com.online.ecom.repository.AttributeValueRepository;
import com.online.ecom.repository.BrandRepository;
import com.online.ecom.repository.CategoryRepository;
import com.online.ecom.repository.ProductImageRepository;
import com.online.ecom.repository.ProductRepository;
import com.online.ecom.repository.SkuAttributeRepository;
import com.online.ecom.repository.SkuRepository;
import com.online.ecom.repository.SubCategoryRepository;
import com.online.ecom.serviceinterface.CatalogService;
import com.online.ecom.serviceinterface.FileStorageService;
import com.online.ecom.serviceinterface.ProductImageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CatalogServiceImpl implements CatalogService {

    private final CategoryRepository categoryRepo;
    private final SubCategoryRepository subCategoryRepo;
    private final BrandRepository brandRepo;
    private final ProductRepository productRepo;
    private final SkuRepository skuRepo;
    private final SkuAttributeRepository skuAttrRepo;
    private final AttributeRepository attributeRepo;
    private final AttributeValueRepository attributeValueRepo;
    private final ProductImageService productImageService; 
    private final ProductImageRepository productImageRepo;
    private final FileStorageService fileStorageService;
	
   

    public CatalogServiceImpl(CategoryRepository categoryRepo,
                              SubCategoryRepository subCategoryRepo,
                              BrandRepository brandRepo,
                              ProductRepository productRepo,
                              SkuRepository skuRepo,
                              SkuAttributeRepository skuAttrRepo,
                              AttributeRepository attributeRepo,
                              AttributeValueRepository attributeValueRepo,
                              ProductImageService productImageService,
                              ProductImageRepository productImageRepo,
                              FileStorageService fileStorageService
                              ) {
        this.categoryRepo = categoryRepo;
        this.subCategoryRepo = subCategoryRepo;
        this.brandRepo = brandRepo;
        this.productRepo = productRepo;
        this.skuRepo = skuRepo;
        this.skuAttrRepo = skuAttrRepo;
        this.attributeRepo = attributeRepo;
        this.attributeValueRepo = attributeValueRepo;
        this.productImageService = productImageService;
        this.productImageRepo = productImageRepo;
        this.fileStorageService = fileStorageService;
    }

    // ---------------- CATEGORY ----------------
    @Override
    public CategoryDto createCategory(CategoryDto dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        Category saved = categoryRepo.save(category);

//        List<UUID> subCategoryIds = Optional.ofNullable(subCategoryRepo.findByCategoryId(saved.getId()))
//                .orElse(Collections.emptyList())
//                .stream().map(SubCategory::getId).collect(Collectors.toList());
//
//        return new CategoryDto(saved.getId(), saved.getName(), saved.getDescription(), subCategoryIds, null);
        
        List<SubCategory> subCategories = Optional.ofNullable(subCategoryRepo.findByCategoryId(saved.getId()))
                .orElse(Collections.emptyList());

        List<UUID> subCategoryIds = subCategories.stream()
                .map(SubCategory::getId)
                .collect(Collectors.toList());

        List<String> subCategoryNames = subCategories.stream()
                .map(SubCategory::getName)
                .collect(Collectors.toList());

        return new CategoryDto(saved.getId(), saved.getName(), saved.getDescription(), subCategoryIds, subCategoryNames);

    }

//    @Override
//    public List<CategoryDto> getAllCategories() {
//        return Optional.ofNullable(categoryRepo.findAll())
//                .orElse(Collections.emptyList())
//                .stream()
//                .map(c -> {
//                    List<UUID> subCategoryIds = Optional.ofNullable(subCategoryRepo.findByCategoryId(c.getId()))
//                            .orElse(Collections.emptyList())
//                            .stream().map(SubCategory::getId).collect(Collectors.toList());
//                    return new CategoryDto(c.getId(), c.getName(), c.getDescription(), subCategoryIds);
//                })
//                .collect(Collectors.toList());
//    }
    
    
    @Override
    public List<CategoryDto> getAllCategories() {
        return Optional.ofNullable(categoryRepo.findAll())
                .orElse(Collections.emptyList())
                .stream()
                .map(c -> {
                    List<SubCategory> subCategories = Optional.ofNullable(subCategoryRepo.findByCategoryId(c.getId()))
                            .orElse(Collections.emptyList());

                    List<UUID> subCategoryIds = subCategories.stream()
                            .map(SubCategory::getId)
                            .collect(Collectors.toList());

                    List<String> subCategoryNames = subCategories.stream()
                            .map(SubCategory::getName)   // ✅ fetch names
                            .collect(Collectors.toList());

                    return new CategoryDto(c.getId(), c.getName(), c.getDescription(), subCategoryIds, subCategoryNames);
                })
                .collect(Collectors.toList());
    }


    @Override
    public CategoryDto getCategoryById(UUID categoryId) {
        Category category = categoryRepo.findById(categoryId).orElseThrow();
//        List<UUID> subCategoryIds = Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId))
//                .orElse(Collections.emptyList())
//                .stream().map(SubCategory::getId).collect(Collectors.toList());
//        return new CategoryDto(category.getId(), category.getName(), category.getDescription(), subCategoryIds);
        List<SubCategory> subCategories = Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId))
                .orElse(Collections.emptyList());

        List<UUID> subCategoryIds = subCategories.stream()
                .map(SubCategory::getId)
                .collect(Collectors.toList());

        List<String> subCategoryNames = subCategories.stream()
                .map(SubCategory::getName)
                .collect(Collectors.toList());

        return new CategoryDto(category.getId(), category.getName(), category.getDescription(), subCategoryIds, subCategoryNames);

    
    
    }

    @Override
    public CategoryDto updateCategory(UUID categoryId, CategoryDto dto) {
        Category category = categoryRepo.findById(categoryId).orElseThrow();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        Category updated = categoryRepo.save(category);

//        List<UUID> subCategoryIds = Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId))
//                .orElse(Collections.emptyList())
//                .stream().map(SubCategory::getId).collect(Collectors.toList());
//
//        return new CategoryDto(updated.getId(), updated.getName(), updated.getDescription(), subCategoryIds);
    
        List<SubCategory> subCategories = Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId))
                .orElse(Collections.emptyList());

        List<UUID> subCategoryIds = subCategories.stream()
                .map(SubCategory::getId)
                .collect(Collectors.toList());

        List<String> subCategoryNames = subCategories.stream()
                .map(SubCategory::getName)
                .collect(Collectors.toList());

        return new CategoryDto(category.getId(), category.getName(), category.getDescription(), subCategoryIds, subCategoryNames);

    }

    @Override
    public void deleteCategory(UUID categoryId) {
        categoryRepo.deleteById(categoryId);
    }

    // ---------------- SUBCATEGORY ----------------
    @Override
    public SubCategoryDto createSubCategory(UUID categoryId, SubCategoryDto dto) {
        Category category = categoryRepo.findById(categoryId).orElseThrow();
        SubCategory subCategory = new SubCategory();
        subCategory.setName(dto.getName());
        subCategory.setDescription(dto.getDescription());
        subCategory.setCategoryId(category.getId()); // ✅ raw FK
        subCategory.setParentSubCategoryId(dto.getParentSubCategoryId()); // ✅ new field

        SubCategory saved = subCategoryRepo.save(subCategory);

        return new SubCategoryDto(
            saved.getId(),
            saved.getName(),
            saved.getDescription(),
            categoryId,
            saved.getParentSubCategoryId(),   // ✅ include parent
            Collections.emptyList(),          // productIds
            Collections.emptyList()           // children (optional)
        );
    }

    @Override
    public List<SubCategoryDto> getSubCategoriesByCategory(UUID categoryId) {
        return Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId))
                .orElse(Collections.emptyList())
                .stream()
                .map(sc -> new SubCategoryDto(
                    sc.getId(),
                    sc.getName(),
                    sc.getDescription(),
                    categoryId,
                    sc.getParentSubCategoryId(),   // ✅ include parent
                    Collections.emptyList(),
                    Collections.emptyList()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<SubCategoryDto> getAllSubCategories() {
        return Optional.ofNullable(subCategoryRepo.findAll())
                .orElse(Collections.emptyList())
                .stream()
                .map(sc -> new SubCategoryDto(
                    sc.getId(),
                    sc.getName(),
                    sc.getDescription(),
                    sc.getCategoryId(),
                    sc.getParentSubCategoryId(),   // ✅ include parent
                    Collections.emptyList(),
                    Collections.emptyList()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public SubCategoryDto getSubCategoryById(UUID subCategoryId) {
        SubCategory sc = subCategoryRepo.findById(subCategoryId).orElseThrow();
        return new SubCategoryDto(
            sc.getId(),
            sc.getName(),
            sc.getDescription(),
            sc.getCategoryId(),
            sc.getParentSubCategoryId(),   // ✅ include parent
            Collections.emptyList(),
            Collections.emptyList()
        );
    }

    @Override
    public SubCategoryDto updateSubCategory(UUID subCategoryId, SubCategoryDto dto) {
        SubCategory sc = subCategoryRepo.findById(subCategoryId).orElseThrow();
        sc.setName(dto.getName());
        sc.setDescription(dto.getDescription());
        sc.setParentSubCategoryId(dto.getParentSubCategoryId()); // ✅ allow updating parent
        SubCategory updated = subCategoryRepo.save(sc);

        return new SubCategoryDto(
            updated.getId(),
            updated.getName(),
            updated.getDescription(),
            updated.getCategoryId(),
            updated.getParentSubCategoryId(),   // ✅ include parent
            Collections.emptyList(),
            Collections.emptyList()
        );
    }

    @Override
    public void deleteSubCategory(UUID subCategoryId) {
        subCategoryRepo.deleteById(subCategoryId);
    }

    @Override
    public List<SubCategoryDto> filterSubCategories(UUID categoryId) {
        List<SubCategory> subCategories = (categoryId == null)
                ? Optional.ofNullable(subCategoryRepo.findAll()).orElse(Collections.emptyList())
                : Optional.ofNullable(subCategoryRepo.findByCategoryId(categoryId)).orElse(Collections.emptyList());

        return subCategories.stream()
                .map(sc -> new SubCategoryDto(
                    sc.getId(),
                    sc.getName(),
                    sc.getDescription(),
                    sc.getCategoryId(),
                    sc.getParentSubCategoryId(),   // ✅ include parent
                    Collections.emptyList(),
                    Collections.emptyList()
                ))
                .collect(Collectors.toList());
    }

    // ---------------- BRAND ----------------
    @Override
    public BrandDto createBrand(BrandDto dto) {
        Brand brand = new Brand();
        brand.setName(dto.getName());
        brand.setDescription(dto.getDescription());
        Brand saved = brandRepo.save(brand);
        return new BrandDto(saved.getId(), saved.getName(), saved.getDescription(), Collections.emptyList());
    }

    @Override
    public List<BrandDto> getAllBrands() {
        return Optional.ofNullable(brandRepo.findAll())
                .orElse(Collections.emptyList())
                .stream()
                .map(b -> new BrandDto(b.getId(), b.getName(), b.getDescription(), Collections.emptyList()))
                .collect(Collectors.toList());
    }

    @Override
    public BrandDto getBrandById(UUID brandId) {
        Brand brand = brandRepo.findById(brandId).orElseThrow();
        return new BrandDto(brand.getId(), brand.getName(), brand.getDescription(), Collections.emptyList());
    }

    @Override
    public BrandDto updateBrand(UUID brandId, BrandDto dto) {
        Brand brand = brandRepo.findById(brandId).orElseThrow();
        brand.setName(dto.getName());
        brand.setDescription(dto.getDescription());
        Brand updated = brandRepo.save(brand);
        return new BrandDto(updated.getId(), updated.getName(), updated.getDescription(), Collections.emptyList());
    }

    @Override
    public void deleteBrand(UUID brandId) {
        brandRepo.deleteById(brandId);
    }

 // ---------------- PRODUCT ----------------
    @Override
    public ProductDto createProduct(UUID subCategoryId, UUID brandId, ProductDto dto) {
        SubCategory subCategory = subCategoryRepo.findById(subCategoryId).orElseThrow();
        Brand brand = brandRepo.findById(brandId).orElseThrow();

        Product product = new Product();
        product.setCategoryId(subCategory.getCategoryId()); // ✅ raw FK
        product.setSubCategoryId(subCategory.getId());      // ✅ raw FK
        product.setBrandId(brand.getId());                  // ✅ raw FK

        product.setProductTitle(dto.getProductTitle());
        product.setDescription(dto.getDescription());
        product.setIsPrice(dto.getIsPrice());
        product.setWasPrice(dto.getWasPrice());
        product.setColors(dto.getColors());
        product.setAvailableStock(dto.getAvailableStock());
        product.setImages(dto.getImages());
        product.setMetaTitle(dto.getMetaTitle());
        product.setMetaDesc(dto.getMetaDesc());
        product.setStatus(dto.getStatus());

        Product saved = productRepo.save(product);

        // Return DTO using raw FK IDs and empty SKUs list (SKUs created separately)
        return new ProductDto(
        	    saved.getId(),
        	    saved.getCategoryId(),
        	    saved.getSubCategoryId(),
        	    saved.getBrandId(),
        	    categoryRepo.findById(saved.getCategoryId()).map(Category::getName).orElse(null), // ✅ categoryName
        	    subCategory.getName(), // ✅ subCategoryName
        	    brand.getName(),       // ✅ brandName
        	    saved.getProductTitle(),
        	    saved.getDescription(),
        	    saved.getIsPrice(),
        	    saved.getWasPrice(),
        	    Collections.emptyList(), // SKUs handled separately
        	    saved.getColors(),
        	    saved.getAvailableStock(),
        	    saved.getImages(),
        	    saved.getMetaTitle(),
        	    saved.getMetaDesc(),
        	    saved.getStatus()
        	);

    }

    @Override
    public ProductDto getProductById(UUID productId) {
        Product product = productRepo.findById(productId).orElseThrow();

        String categoryName = categoryRepo.findById(product.getCategoryId())
            .map(Category::getName)
            .orElse(null);

        String subCategoryName = subCategoryRepo.findById(product.getSubCategoryId())
            .map(SubCategory::getName)
            .orElse(null);

        String brandName = brandRepo.findById(product.getBrandId())
            .map(Brand::getName)
            .orElse(null);

        return new ProductDto(
            product.getId(),
            product.getCategoryId(),
            product.getSubCategoryId(),
            product.getBrandId(),
            categoryName,          // ✅ new
            subCategoryName,       // ✅ new
            brandName,             // ✅ new
            product.getProductTitle(),
            product.getDescription(),
            product.getIsPrice(),
            product.getWasPrice(),
            Optional.ofNullable(product.getSkus())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toSkuDto)
                .collect(Collectors.toList()),
            new ArrayList<>(Optional.ofNullable(product.getColors()).orElse(Collections.emptyList())),
            product.getAvailableStock(),
            new ArrayList<>(Optional.ofNullable(product.getImages()).orElse(Collections.emptyList())),
            product.getMetaTitle(),
            product.getMetaDesc(),
            product.getStatus()
        );
    }

    public ProductDto updateProduct(UUID productId, ProductDto dto) {
        Product product = productRepo.findById(productId).orElseThrow();

        product.setCategoryId(dto.getCategoryId());
        product.setSubCategoryId(dto.getSubCategoryId());
        product.setBrandId(dto.getBrandId());
        product.setProductTitle(dto.getProductTitle());
        product.setDescription(dto.getDescription());
        product.setIsPrice(dto.getIsPrice());
        product.setWasPrice(dto.getWasPrice());
        product.setColors(dto.getColors());
        product.setAvailableStock(dto.getAvailableStock());
        product.setImages(dto.getImages());
        product.setMetaTitle(dto.getMetaTitle());
        product.setMetaDesc(dto.getMetaDesc());
        product.setStatus(dto.getStatus());

        Product updated = productRepo.save(product);

        String categoryName = categoryRepo.findById(updated.getCategoryId())
            .map(Category::getName)
            .orElse(null);

        String subCategoryName = subCategoryRepo.findById(updated.getSubCategoryId())
            .map(SubCategory::getName)
            .orElse(null);

        String brandName = brandRepo.findById(updated.getBrandId())
            .map(Brand::getName)
            .orElse(null);

        return new ProductDto(
            updated.getId(),
            updated.getCategoryId(),
            updated.getSubCategoryId(),
            updated.getBrandId(),
            categoryName,
            subCategoryName,
            brandName,
            updated.getProductTitle(),
            updated.getDescription(),
            updated.getIsPrice(),
            updated.getWasPrice(),
            Optional.ofNullable(updated.getSkus())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::toSkuDto)
                .collect(Collectors.toList()),
            updated.getColors(),
            updated.getAvailableStock(),
            updated.getImages(),
            updated.getMetaTitle(),
            updated.getMetaDesc(),
            updated.getStatus()
        );
    }


    @Override
    public void deleteProduct(UUID productId) {
        productRepo.deleteById(productId);
    }

    
    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepo.findAll();
        
        if (products.isEmpty()) {
            return Collections.emptyList();
        }
        
        return products.stream()
            .map(this::toProductDto)  // Reuse your existing toProductDto method
            .collect(Collectors.toList());
    }
    
    
    @Override
    public org.springframework.data.domain.Page<ProductDto> getAllProductsPaginated(
            int page, 
            int size, 
            String sortBy, 
            String sortDirection) {
        
//        log.info("Fetching products - page: {}, size: {}, sortBy: {}, direction: {}", 
//            page, size, sortBy, sortDirection);
        
        Sort sort = sortDirection.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : 
            Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepo.findAll(pageable);
        
        return productPage.map(this::toProductDto);
    }
    @Override
    public List<ProductDto> filterProducts(UUID categoryId, UUID subCategoryId, UUID brandId) {
        List<Product> products;

        // Your existing filtering logic remains the same
        if (categoryId != null && brandId != null) {
            List<UUID> subCategoryIds = subCategoryRepo.findByCategoryId(categoryId)
                .stream()
                .map(SubCategory::getId)
                .collect(Collectors.toList());

            products = productRepo.findByBrandIdAndSubCategoryIdIn(brandId, subCategoryIds);

        } else if (subCategoryId != null && brandId != null) {
            products = productRepo.findByBrandIdAndSubCategoryId(brandId, subCategoryId);

        } else if (categoryId != null && subCategoryId != null) {
            products = productRepo.findBySubCategoryId(subCategoryId).stream()
                .filter(p -> p.getCategoryId().equals(categoryId))
                .collect(Collectors.toList());

        } else if (categoryId != null) {
            List<UUID> subCategoryIds = subCategoryRepo.findByCategoryId(categoryId)
                .stream()
                .map(SubCategory::getId)
                .collect(Collectors.toList());

            products = productRepo.findBySubCategoryIdIn(subCategoryIds);

        } else if (subCategoryId != null) {
            products = productRepo.findBySubCategoryId(subCategoryId);

        } else if (brandId != null) {
            products = productRepo.findByBrandId(brandId);

        } else {
            products = productRepo.findAll();
        }

        return products.stream()
            .map(p -> {
                // FIX: Check if IDs are null before calling findById
                String categoryName = null;
                if (p.getCategoryId() != null) {
                    categoryName = categoryRepo.findById(p.getCategoryId())
                        .map(Category::getName)
                        .orElse(null);
                }

                String subCategoryName = null;
                if (p.getSubCategoryId() != null) {
                    subCategoryName = subCategoryRepo.findById(p.getSubCategoryId())
                        .map(SubCategory::getName)
                        .orElse(null);
                }

                String brandName = null;
                if (p.getBrandId() != null) {
                    brandName = brandRepo.findById(p.getBrandId())
                        .map(Brand::getName)
                        .orElse(null);
                }

                return new ProductDto(
                    p.getId(),
                    p.getCategoryId(),
                    p.getSubCategoryId(),
                    p.getBrandId(),
                    categoryName,
                    subCategoryName,
                    brandName,
                    p.getProductTitle(),
                    p.getDescription(),
                    p.getIsPrice(),
                    p.getWasPrice(),
                    p.getSkus() != null
                        ? p.getSkus().stream().map(this::toSkuDto).collect(Collectors.toList())
                        : Collections.emptyList(),
                    p.getColors(),
                    p.getAvailableStock(),
                    p.getImages(),
                    p.getMetaTitle(),
                    p.getMetaDesc(),
                    p.getStatus()
                );
            })
            .collect(Collectors.toList());
    }

	
    @Override
    public List<ProductDto> getProductsBySubCategory(UUID subCategoryId) {
        return Optional.ofNullable(productRepo.findBySubCategoryId(subCategoryId))
            .orElse(Collections.emptyList())
            .stream()
            .map(p -> {
                String categoryName = categoryRepo.findById(p.getCategoryId())
                    .map(Category::getName)
                    .orElse(null);

                String subCategoryName = subCategoryRepo.findById(p.getSubCategoryId())
                    .map(SubCategory::getName)
                    .orElse(null);

                String brandName = brandRepo.findById(p.getBrandId())
                    .map(Brand::getName)
                    .orElse(null);

                return new ProductDto(
                    p.getId(),
                    p.getCategoryId(),
                    p.getSubCategoryId(),
                    p.getBrandId(),
                    categoryName,       // ✅ include category name
                    subCategoryName,    // ✅ include subcategory name
                    brandName,          // ✅ include brand name
                    p.getProductTitle(),
                    p.getDescription(),
                    p.getIsPrice(),
                    p.getWasPrice(),
                    Optional.ofNullable(p.getSkus())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(this::toSkuDto)
                        .collect(Collectors.toList()),
                    p.getColors(),
                    p.getAvailableStock(),
                    p.getImages(),
                    p.getMetaTitle(),
                    p.getMetaDesc(),
                    p.getStatus()
                );
            })
            .collect(Collectors.toList());
    }

	
    @Override
    public List<ProductDto> getProductsByBrand(UUID brandId) {
        return Optional.ofNullable(productRepo.findByBrandId(brandId))
            .orElse(Collections.emptyList())
            .stream()
            .map(p -> {
                String categoryName = categoryRepo.findById(p.getCategoryId())
                    .map(Category::getName)
                    .orElse(null);

                String subCategoryName = subCategoryRepo.findById(p.getSubCategoryId())
                    .map(SubCategory::getName)
                    .orElse(null);

                String brandName = brandRepo.findById(p.getBrandId())
                    .map(Brand::getName)
                    .orElse(null);

                return new ProductDto(
                    p.getId(),
                    p.getCategoryId(),
                    p.getSubCategoryId(),
                    p.getBrandId(),
                    categoryName,       // ✅ include category name
                    subCategoryName,    // ✅ include subcategory name
                    brandName,          // ✅ include brand name
                    p.getProductTitle(),
                    p.getDescription(),
                    p.getIsPrice(),
                    p.getWasPrice(),
                    Optional.ofNullable(p.getSkus())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(this::toSkuDto)
                        .collect(Collectors.toList()),
                    p.getColors(),
                    p.getAvailableStock(),
                    p.getImages(),
                    p.getMetaTitle(),
                    p.getMetaDesc(),
                    p.getStatus()
                );
            })
            .collect(Collectors.toList());
    }

	
	    // ---------------- SKU ----------------
	    
//	    @Override
//	    public SkuDto createSku(UUID productId, SkuDto dto) {
//	        Product product = productRepo.findById(productId).orElseThrow();
//
//	        // Save SKU
//	        Sku sku = new Sku();
//	        sku.setSkuCode(dto.getSkuCode());
//	        sku.setPrice(dto.getPrice());
//	        sku.setStockQuantity(dto.getStockQuantity());
//	        sku.setProductId(product.getId());
//	        Sku savedSku = skuRepo.save(sku);
//
//	        // Save attributes inline
//	        if (dto.getAttributes() != null) {
//	            dto.getAttributes().forEach(attrDto -> {
//	                Attribute attribute = attributeRepo.findById(attrDto.getAttributeId()).orElseThrow();
//	                attrDto.getValues().forEach(val -> {
//	                    SkuAttribute attr = new SkuAttribute();
//	                    attr.setSku(savedSku);
//	                    attr.setAttribute(attribute);
//	                    attr.setValue(val);
//	                    skuAttrRepo.save(attr);
//	                });
//	            });
//	        }
//
//	        // Return DTO with attributes
//	        return toSkuDto(savedSku);
//	    }
	    
	    @Override
	    public SkuDto createSku(UUID productId, SkuDto dto) {
	        // ✅ Ensure product exists
	        Product product = productRepo.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        // ✅ Save SKU
	        Sku sku = new Sku();
	        sku.setSkuCode(dto.getSkuCode());
	        sku.setPrice(dto.getPrice());
	        sku.setStockQuantity(dto.getStockQuantity());
	        sku.setProductId(product.getId());
	        sku.setHexCode(dto.getHexCode());

	        Sku savedSku = skuRepo.save(sku);

	        // ✅ Save attributes inline
	        if (dto.getAttributes() != null) {
	            dto.getAttributes().forEach(attrDto -> {
	                Attribute attribute = attributeRepo.findById(attrDto.getAttributeId())
	                        .orElseThrow(() -> new RuntimeException("Attribute not found"));

	                attrDto.getValues().forEach(val -> {
	                    SkuAttribute attr = new SkuAttribute();
	                    attr.setSku(savedSku);
	                    attr.setAttribute(attribute);
	                    attr.setValue(val);
	                    skuAttrRepo.save(attr);
	                });
	            });
	        }

	        // ✅ Return DTO with attributes + images
	        return toSkuDto(savedSku);
	    }
	    
	    
	    @Override
	    public List<ProductImageDto> uploadSkuImages(UUID skuId, List<MultipartFile> imageFiles) {
	        Sku sku = skuRepo.findById(skuId)
	                .orElseThrow(() -> new RuntimeException("SKU not found"));
	        
	        return imageFiles.stream().map(file -> {
	            try {
	                // Validate file
	                if (file.isEmpty() || file.getSize() == 0) {
	                    throw new RuntimeException("File is empty: " + file.getOriginalFilename());
	                }
	                
	                // Get original filename
	                String originalFileName = file.getOriginalFilename();
	                if (originalFileName == null || originalFileName.trim().isEmpty()) {
	                    originalFileName = "image_" + System.currentTimeMillis() + ".jpg";
	                }
	                
	                // Sanitize filename
	                String sanitizedFileName = originalFileName.replaceAll("[^a-zA-Z0-9._-]", "_");
	                
	                // Generate S3 key (path in bucket)
	                String fileKey = String.format("products/%s/%s/%s", 
	                    sku.getProductId().toString(), 
	                    skuId.toString(), 
	                    sanitizedFileName);
	                
	                // Upload to S3
	                String imageUrl = fileStorageService.uploadFile(file, fileKey);
	                
	                // Save to database
	                ProductImage image = new ProductImage();
	                image.setProductId(sku.getProductId());
	                image.setSkuId(skuId);
	                image.setFileName(sanitizedFileName);
	                image.setS3Key(fileKey); // Store the S3 key for future reference
	                image.setUrl(imageUrl);
	                
	                ProductImage savedImage = productImageRepo.save(image);
	                
	                return convertToDto(savedImage);
	                
	            } catch (IOException e) {
	                throw new RuntimeException("Failed to upload image: " + file.getOriginalFilename(), e);
	            }
	        }).collect(Collectors.toList());
	    }
	    
	    @Override
	    public List<ProductImageDto> getSkuImages(UUID skuId) {
	        // Verify SKU exists
	        skuRepo.findById(skuId)
	                .orElseThrow(() -> new RuntimeException("SKU not found"));
	        
	        return productImageRepo.findBySkuId(skuId).stream()
	                .map(this::convertToDto)
	                .collect(Collectors.toList());
	    }

	    @Override
	    public void deleteSkuImage(UUID imageId) {
	        productImageRepo.deleteById(imageId);
	    }

	    private ProductImageDto convertToDto(ProductImage image) {
	        return new ProductImageDto(
	            image.getId(),
	            image.getProductId(),
	            image.getSkuId(),
	            image.getFileName(),
	            image.getUrl()
	        );
	    }
	    
	    @Override
	    public List<SkuDto> createSkus(UUID productId, List<CreateSkuRequestDto> requests) {
	        Product product = productRepo.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        return requests.stream().map(request -> {
	            // 1. Save SKU
	            Sku sku = new Sku();
	            sku.setSkuCode(request.getSkuCode());
	            sku.setPrice(request.getPrice());
	            sku.setStockQuantity(request.getStockQuantity());
	            sku.setProductId(product.getId());
	            sku.setHexCode(request.getHexCode());
	            Sku savedSku = skuRepo.save(sku);

	            // 2. Save attributes
	            if (request.getAttributes() != null) {
	                request.getAttributes().forEach(attrDto -> {
	                    Attribute attribute = attributeRepo.findById(attrDto.getAttributeId())
	                            .orElseThrow(() -> new RuntimeException("Attribute not found"));

	                    for (String val : attrDto.getValues()) {
	                        Optional<AttributeValue> existing = attributeValueRepo
	                                .findByAttributeIdAndValue(attribute.getId(), val);

	                        AttributeValue av = existing.orElseGet(() -> {
	                            AttributeValue newAv = new AttributeValue();
	                            newAv.setAttribute(attribute);
	                            newAv.setValue(val);
	                            return attributeValueRepo.save(newAv);
	                        });

	                        SkuAttribute sa = new SkuAttribute();
	                        sa.setSku(savedSku);
	                        sa.setAttribute(attribute);
	                        sa.setValue(av.getValue());
	                        skuAttrRepo.save(sa);
	                    }
	                });
	            }
//	            return toSimpleSkuDto(savedSku);
	            return toSkuDto(savedSku);
	        }).collect(Collectors.toList());
	    }

	
	    @Override
	    public List<SkuDto> getSkusByProduct(UUID productId) {
	        return Optional.ofNullable(skuRepo.findByProductId(productId))
	            .orElse(Collections.emptyList())
	            .stream()
            .map(this::toSkuDto)
            .collect(Collectors.toList());
    }

    @Override
    public SkuDto getSkuById(UUID skuId) {
        Sku sku = skuRepo.findById(skuId).orElseThrow();
        return toSkuDto(sku);
    }

//    @Override
//    public SkuDto updateSku(UUID skuId, SkuDto dto) {
//        Sku sku = skuRepo.findById(skuId).orElseThrow();
//        sku.setSkuCode(dto.getSkuCode());
//        sku.setPrice(dto.getPrice());
//        sku.setStockQuantity(dto.getStockQuantity());
//        sku.setHexCode(dto.getHexCode());
//
//        Sku updated = skuRepo.save(sku);
//
//        return toSkuDto(updated); // ✅ return with attributes
//    }

    
    
//    @Override
//    @Transactional
//    public SkuDto updateSku(UUID skuId, SkuDto dto) {
//        // Fetch SKU
//        Sku sku = skuRepo.findById(skuId)
//            .orElseThrow(() -> new RuntimeException("SKU not found: " + skuId));
//        
//        // Update basic fields (only if provided)
//        if (dto.getSkuCode() != null) {
//            // Check uniqueness
//            if (!dto.getSkuCode().equals(sku.getSkuCode())) {
//                skuRepo.findBySkuCode(dto.getSkuCode())
//                    .ifPresent(s -> {
//                        if (!s.getId().equals(skuId)) {
//                            throw new RuntimeException("SKU code already exists: " + dto.getSkuCode());
//                        }
//                    });
//            }
//            sku.setSkuCode(dto.getSkuCode());
//        }
//        
//        if (dto.getPrice() != null) sku.setPrice(dto.getPrice());
//        if (dto.getStockQuantity() != null) sku.setStockQuantity(dto.getStockQuantity());
//        if (dto.getHexCode() != null) sku.setHexCode(dto.getHexCode());
//        
//        // Handle attributes - complete replacement
//        if (dto.getAttributes() != null || dto.getAttributeValueIds() != null) {
//            // Delete old attributes
//            skuAttrRepo.deleteBySkuId(sku.getId());
//            
//            // Add new attributes from value IDs (simpler approach)
//            if (dto.getAttributeValueIds() != null) {
//                for (String valueId : dto.getAttributeValueIds()) {
//                    AttributeValue attrValue = attributeValueRepo.findById(UUID.fromString(valueId))
//                        .orElseThrow(() -> new RuntimeException("Attribute value not found: " + valueId));
//                    
//                    SkuAttribute skuAttr = new SkuAttribute();
//                    skuAttr.setSku(sku);
//                    skuAttr.setAttribute(attrValue.getAttribute());
//                    skuAttr.setValue(attrValue.getValue());
//                    skuAttrRepo.save(skuAttr);
//                }
//            }
//        }
//        
//        // Handle images - complete replacement
//        if (dto.getImageUrls() != null) {
//            // Delete old images
//            productImageRepo.deleteBySkuId(sku.getId());
//            
//            // Add new images
//            for (String url : dto.getImageUrls()) {
//                if (url != null && !url.isEmpty()) {
//                    ProductImage image = new ProductImage();
//                    image.setProductId(sku.getProductId());
//                    image.setSkuId(sku.getId());
//                    image.setUrl(url);
//                    image.setFileName(extractFileNameFromUrl(url));
//                    productImageRepo.save(image);
//                }
//            }
//        }
//        
//        Sku updated = skuRepo.save(sku);
//        return toSkuDto(updated);
//    }
    
    
    @Override
    @Transactional
    public SkuDto updateSku(UUID skuId, SkuDto dto) {
        // 1. Fetch existing SKU
        Sku sku = skuRepo.findById(skuId)
            .orElseThrow(() -> new ResourceNotFoundException("SKU not found with id: " + skuId));
        
        // 2. Update basic fields with validation
        updateBasicSkuFields(sku, dto);
        
        // 3. Update attributes if provided
        if (hasAttributeUpdates(dto)) {
            updateSkuAttributes(sku, dto);
        }
        
        // 4. Update images if provided
        if (dto.getImageUrls() != null) {
            updateSkuImages(sku, dto);
        }
        
        // 5. Save and return
        Sku updated = skuRepo.save(sku);
        return toSkuDto(updated);
    }

    /**
     * Update basic SKU fields with null safety
     */
    private void updateBasicSkuFields(Sku sku, SkuDto dto) {
        // Update SKU code with uniqueness check
        if (dto.getSkuCode() != null && !dto.getSkuCode().equals(sku.getSkuCode())) {
            validateSkuCodeUniqueness(dto.getSkuCode(), sku.getId());
            sku.setSkuCode(dto.getSkuCode());
        }
        
        // Update other fields only if provided
        if (dto.getPrice() != null) {
            validatePrice(dto.getPrice());
            sku.setPrice(dto.getPrice());
        }
        
        if (dto.getStockQuantity() != null) {
            validateStockQuantity(dto.getStockQuantity());
            sku.setStockQuantity(dto.getStockQuantity());
        }
        
        if (dto.getHexCode() != null) {
            sku.setHexCode(dto.getHexCode());
        }
    }

    /**
     * Check if there are any attribute updates
     */
    private boolean hasAttributeUpdates(SkuDto dto) {
        return (dto.getAttributes() != null && !dto.getAttributes().isEmpty()) ||
               (dto.getAttributeValueIds() != null && !dto.getAttributeValueIds().isEmpty());
    }

    /**
     * Update SKU attributes
     */
    private void updateSkuAttributes(Sku sku, SkuDto dto) {
        // Delete existing attributes
        skuAttrRepo.deleteBySkuId(sku.getId());
        
        if (dto.getAttributes() != null && !dto.getAttributes().isEmpty()) {
            // Update using attribute DTOs
            createAttributesFromDtos(sku, dto.getAttributes());
        } else if (dto.getAttributeValueIds() != null && !dto.getAttributeValueIds().isEmpty()) {
            // Update using attribute value IDs
            createAttributesFromValueIds(sku, dto.getAttributeValueIds());
        }
    }

    /**
     * Create attributes from attribute DTOs
     */
    private void createAttributesFromDtos(Sku sku, List<SkuAttributeDto> attributeDtos) {
        for (SkuAttributeDto attrDto : attributeDtos) {
            Attribute attribute = attributeRepo.findById(attrDto.getAttributeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Attribute not found with id: " + attrDto.getAttributeId()));
            
            for (String value : attrDto.getValues()) {
                if (value != null && !value.trim().isEmpty()) {
                    createSkuAttribute(sku, attribute, value);
                    ensureAttributeValueExists(attribute.getId(), value);
                }
            }
        }
    }

    /**
     * Create attributes from attribute value IDs
     */
    private void createAttributesFromValueIds(Sku sku, List<String> attributeValueIds) {
        for (String valueIdStr : attributeValueIds) {
            UUID valueId = UUID.fromString(valueIdStr);
            AttributeValue attributeValue = attributeValueRepo.findById(valueId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Attribute value not found with id: " + valueId));
            
            createSkuAttribute(sku, attributeValue.getAttribute(), attributeValue.getValue());
        }
    }

    /**
     * Create a single SKU attribute
     */
    private void createSkuAttribute(Sku sku, Attribute attribute, String value) {
        SkuAttribute skuAttribute = new SkuAttribute();
        skuAttribute.setSku(sku);
        skuAttribute.setAttribute(attribute);
        skuAttribute.setValue(value);
        skuAttrRepo.save(skuAttribute);
    }

    /**
     * Ensure attribute value exists in reference table
     */
    private void ensureAttributeValueExists(UUID attributeId, String value) {
        Optional<AttributeValue> existing = attributeValueRepo
            .findByAttributeIdAndValue(attributeId, value);
        
        if (existing.isEmpty()) {
            AttributeValue attributeValue = new AttributeValue();
            attributeValue.setAttribute(attributeRepo.getReferenceById(attributeId));
            attributeValue.setValue(value);
            attributeValueRepo.save(attributeValue);
        }
    }

    /**
     * Update SKU images
     */
    private void updateSkuImages(Sku sku, SkuDto dto) {
        // Delete existing images
        productImageRepo.deleteBySkuId(sku.getId());
        
        // Create new images if URLs provided
        if (dto.getImageUrls() != null && !dto.getImageUrls().isEmpty()) {
            createSkuImages(sku, dto);
        }
    }

    /**
     * Create new SKU images
     */
    private void createSkuImages(Sku sku, SkuDto dto) {
        for (int i = 0; i < dto.getImageUrls().size(); i++) {
            String url = dto.getImageUrls().get(i);
            if (url == null || url.trim().isEmpty()) {
                continue;
            }
            
            String fileName = extractFileNameFromUrl(url);
            
            // Use provided filename if available
            if (dto.getImageFileNames() != null && i < dto.getImageFileNames().size()) {
                String providedFileName = dto.getImageFileNames().get(i);
                if (providedFileName != null && !providedFileName.trim().isEmpty()) {
                    fileName = providedFileName;
                }
            }
            
            ProductImage image = new ProductImage();
            image.setProductId(sku.getProductId());
            image.setSkuId(sku.getId());
            image.setUrl(url);
            image.setFileName(fileName);
            productImageRepo.save(image);
        }
    }

    /**
     * Validate SKU code uniqueness
     */
    private void validateSkuCodeUniqueness(String skuCode, UUID currentSkuId) {
        if (skuCode == null || skuCode.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU code cannot be empty");
        }
        
        Optional<Sku> existing = skuRepo.findBySkuCode(skuCode);
        if (existing.isPresent() && !existing.get().getId().equals(currentSkuId)) {
            throw new DuplicateSkuCodeException("SKU code already exists: " + skuCode);
        }
    }

    /**
     * Validate price
     */
    private void validatePrice(Double price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    /**
     * Validate stock quantity
     */
    private void validateStockQuantity(Integer stockQuantity) {
        if (stockQuantity == null) {
            throw new IllegalArgumentException("Stock quantity cannot be null");
        }
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
    }

    /**
     * Extract filename from URL
     */
    private String extractFileNameFromUrl(String url) {
        if (url == null || url.isEmpty()) {
            return "image_" + System.currentTimeMillis() + ".jpg";
        }
        
        try {
            // Try to extract filename from URL
            String fileName = url.substring(url.lastIndexOf('/') + 1);
            if (fileName.contains("?")) {
                fileName = fileName.substring(0, fileName.indexOf('?'));
            }
            if (fileName.isEmpty()) {
                return "image_" + System.currentTimeMillis() + ".jpg";
            }
            return fileName;
        } catch (Exception e) {
            return "image_" + System.currentTimeMillis() + ".jpg";
        }
    }
    @Override
    public void deleteSku(UUID skuId) {
        skuRepo.deleteById(skuId);
    }
    
    public CategoryAttributesDto getAttributesByCategory(UUID categoryId) {
        List<Product> products = productRepo.findByCategoryId(categoryId);
        Map<UUID, AttributeWithValuesDto> attributeMap = new HashMap<>();

        for (Product product : products) {
            List<Sku> skus = skuRepo.findByProductId(product.getId());

            for (Sku sku : skus) {
                List<SkuAttribute> skuAttributes = skuAttrRepo.findBySkuId(sku.getId());

                for (SkuAttribute sa : skuAttributes) {
                    UUID attrId = sa.getAttribute().getId();

                    AttributeWithValuesDto dto = attributeMap.computeIfAbsent(attrId, id ->
                        new AttributeWithValuesDto(attrId, sa.getAttribute().getName(), new ArrayList<>())
                    );

                    if (!dto.getValues().contains(sa.getValue())) {
                        dto.getValues().add(sa.getValue());
                    }
                }
            }
        }

        return new CategoryAttributesDto(
            categoryId,
            categoryRepo.findById(categoryId).map(Category::getName).orElse("Unknown"),
            new ArrayList<>(attributeMap.values())
        );
    }
    
    public List<ProductDto> getProductsByCategoryAndAttribute(UUID categoryId, String attributeName, String value) {
        List<Product> products = productRepo.findByCategoryId(categoryId);

        return products.stream()
            .filter(product -> {
                List<Sku> skus = skuRepo.findByProductId(product.getId());
                return skus.stream().anyMatch(sku -> {
                    List<SkuAttribute> attrs = skuAttrRepo.findBySkuId(sku.getId());
                    return attrs.stream().anyMatch(sa ->
                        sa.getAttribute().getName().equalsIgnoreCase(attributeName)
                        && sa.getValue().equalsIgnoreCase(value)
                    );
                });
            })
            .map(this::toProductDto) // convert to DTO
            .collect(Collectors.toList());
    }
    
    private ProductDto toProductDto(Product product) {
        // Map SKUs
        List<SkuDto> skuDtos = skuRepo.findByProductId(product.getId()).stream()
            .map(this::toSkuDto)
            .collect(Collectors.toList());

        // Collect distinct colors from SKUs
        List<String> colors = skuDtos.stream()
            .map(SkuDto::getHexCode)
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

        // Collect images
        List<String> images = skuDtos.stream()
        		.flatMap(sku -> Optional.ofNullable(sku.getImageUrls())
        		        .orElse(Collections.emptyList())
        		        .stream())
            .distinct()
            .collect(Collectors.toList());

        // Calculate available stock
        Integer availableStock = skuDtos.stream()
            .map(SkuDto::getStockQuantity)
            .filter(Objects::nonNull)
            .reduce(0, Integer::sum);

        // Resolve names via repositories
        String categoryName = product.getCategoryId() != null
                ? categoryRepo.findById(product.getCategoryId()).map(Category::getName).orElse(null)
                : null;

        String subCategoryName = product.getSubCategoryId() != null
                ? subCategoryRepo.findById(product.getSubCategoryId()).map(SubCategory::getName).orElse(null)
                : null;

        String brandName = product.getBrandId() != null
                ? brandRepo.findById(product.getBrandId()).map(Brand::getName).orElse(null)
                : null;

        return new ProductDto(
            product.getId(),
            product.getCategoryId(),
            product.getSubCategoryId(),
            product.getBrandId(),
            categoryName,
            subCategoryName,
            brandName,
            product.getProductTitle(),
            product.getDescription(),
            product.getIsPrice(),
            product.getWasPrice(),
            skuDtos,
            colors,
            availableStock,
            images,
            product.getMetaTitle(),
            product.getMetaDesc(),
            product.getStatus()
        );
    }
    
    @Override
    public List<ProductDto> getProductsByCategoryAndAttributes(UUID categoryId,
                                                               UUID subCategoryId,
                                                               UUID brandId,
                                                               List<AttributeFilterDto> filters) {
        // 1. Fetch products by category/subcategory/brand
        List<Product> products;
        if (subCategoryId != null) {
            products = productRepo.findBySubCategoryId(subCategoryId);
        } else if (brandId != null) {
            products = productRepo.findByBrandId(brandId);
        } else {
            products = productRepo.findByCategoryId(categoryId);
        }

        // 2. Filter products by attributes
        return products.stream()
            .filter(product -> {
                List<Sku> skus = skuRepo.findByProductId(product.getId());
                return skus.stream().anyMatch(sku -> {
                    List<SkuAttribute> attrs = skuAttrRepo.findBySkuId(sku.getId());
                    // SKU matches if ALL filters are satisfied
                    return filters.stream().allMatch(filter ->
                        attrs.stream().anyMatch(sa ->
                            sa.getAttribute().getName().equalsIgnoreCase(filter.getAttributeName())
                            && filter.getValues().contains(sa.getValue())
                        )
                    );
                });
            })
            .map(this::toProductDto)
            .collect(Collectors.toList());
    }





    /**
     * Helper method to convert Sku entity into SkuDto including attributes.
     */
    /**
     * Helper method to convert Sku entity into SkuDto including attributes.
     */
    private SkuDto toSkuDto(Sku s) {
        // Fetch attributes once
        List<SkuAttribute> skuAttributes = skuAttrRepo.findBySkuId(s.getId());

        // Map expanded attributes
        List<SkuAttributeDto> attributeDtos = skuAttributes.stream()
            .map(a -> new SkuAttributeDto(
                a.getId(),
                a.getAttribute().getId(),
                a.getAttribute().getName(),
                a.getSku().getId(),
                List.of(a.getValue())
            ))
            .collect(Collectors.toList());

        // Map attribute value IDs
        List<String> attributeValueIds = skuAttributes.stream()
            .map(a -> attributeValueRepo
                .findByAttributeIdAndValue(a.getAttribute().getId(), a.getValue())
                .map(av -> av.getId().toString())
                .orElse(null)
            )
            .filter(Objects::nonNull)
            .collect(Collectors.toList());

        // Fetch images for this SKU
        List<ProductImageDto> imageDtos = productImageRepo.findBySkuId(s.getId()).stream()
            .map(img -> new ProductImageDto(
                img.getId(),
                img.getProductId(),
                img.getSkuId(),
                img.getFileName(),
                img.getUrl()
            ))
            .collect(Collectors.toList());

        return SkuDto.builder()
                .id(s.getId())
                .skuCode(s.getSkuCode())
                .attributes(attributeDtos)
                .price(s.getPrice())
                .stockQuantity(s.getStockQuantity())
                .productId(s.getProductId())
                .hexCode(s.getHexCode())          // ✅ include hexCode
                .imageDtos(imageDtos)
                .attributeValueIds(attributeValueIds)
                .build();
    }
        

    private SkuDto toSimpleSkuDto(Sku s) {
        // Fetch attributes once
        List<SkuAttribute> skuAttributes = skuAttrRepo.findBySkuId(s.getId());

        // Map expanded attributes
        List<SkuAttributeDto> attributeDtos = skuAttributes.stream()
            .map(a -> new SkuAttributeDto(
                a.getId(),
                a.getAttribute().getId(),
                a.getAttribute().getName(),
                a.getSku().getId(),
                List.of(a.getValue())
            ))
            .collect(Collectors.toList());

        // Map attribute value IDs
        List<String> attributeValueIds = skuAttributes.stream()
            .map(a -> attributeValueRepo
                .findByAttributeIdAndValue(a.getAttribute().getId(), a.getValue())
                .map(av -> av.getId().toString())
                .orElse(null)
            )
            .filter(Objects::nonNull)
            .collect(Collectors.toList());

        return SkuDto.builder()
                .id(s.getId())
                .skuCode(s.getSkuCode())
                .attributes(attributeDtos)
                .price(s.getPrice())
                .stockQuantity(s.getStockQuantity())
                .productId(s.getProductId())
                .hexCode(s.getHexCode())          // ✅ include hexCode
                .imageDtos(Collections.emptyList()) // No images for performance
                .attributeValueIds(attributeValueIds)
                .build();
    }


}