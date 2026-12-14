package com.online.ecom.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.online.ecom.dto.CartDto;
import com.online.ecom.dto.CartSummaryDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.dto.SkuAttributeDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.model.Cart;
import com.online.ecom.model.Product;
import com.online.ecom.model.Sku;
import com.online.ecom.model.Wishlist;
import com.online.ecom.repository.BrandRepository;
import com.online.ecom.repository.CartRepository;
import com.online.ecom.repository.CategoryRepository;
import com.online.ecom.repository.ProductImageRepository;
import com.online.ecom.repository.ProductRepository;
import com.online.ecom.repository.SkuRepository;
import com.online.ecom.repository.SubCategoryRepository;
import com.online.ecom.repository.WishlistRepository;
import com.online.ecom.serviceinterface.CartService;
import com.online.ecom.serviceinterface.CatalogService;

@Service
public class CartServiceImpl implements CartService {

	
	@Autowired
	private CatalogService catalogService;
	
	 @Autowired
	    private ProductImageRepository productImageRepository;
	
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final SkuRepository skuRepository;
    private final WishlistRepository wishlistRepository;
	private final CategoryRepository categoryRepository;
	private final SubCategoryRepository subCategoryRepository;
	private final BrandRepository brandRepository;


    public CartServiceImpl(CartRepository cartRepository,
                           ProductRepository productRepository,
                           SkuRepository skuRepository,
                           WishlistRepository wishlistRepository,
                           CategoryRepository categoryRepository,
                           SubCategoryRepository subCategoryRepository,
                           BrandRepository brandRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.skuRepository = skuRepository;
        this.wishlistRepository = wishlistRepository;
        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
        this.brandRepository = brandRepository;
    }

    @Override
    public CartDto addToCart(UUID userId, UUID productId, UUID skuId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Double price = product.getIsPrice();

        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProductId(productId);
        cart.setSkuId(skuId);
        cart.setQuantity(quantity);
        cart.setPrice(price);
        cart.setCreatedAt(LocalDateTime.now());
        cart.setUpdatedAt(LocalDateTime.now());

        Cart saved = cartRepository.save(cart);
        return toDto(saved);
    }

    @Override
    public void removeFromCart(UUID userId, UUID cartId) {
        cartRepository.findById(cartId)
                .filter(c -> c.getUserId().equals(userId))
                .ifPresent(cartRepository::delete);
    }

//    @Override
//    public List<CartDto> getCartByUser(UUID userId) {
//        return cartRepository.findByUserId(userId).stream()
//                .map(this::toDto)
//                .toList();
//    }
    
    @Override
    public CartSummaryDto getCartByUser(UUID userId) {
        List<CartDto> cartItems = cartRepository.findByUserId(userId).stream()
                .map(this::toDto)
                .toList();

        double grandTotal = cartItems.stream()
                .mapToDouble(CartDto::getTotalItemPrice)
                .sum();

        return new CartSummaryDto(cartItems, grandTotal);
    }


    @Override
    public CartDto moveWishlistItemToCart(UUID userId, String wishlistId, Integer quantity) {
        Wishlist wishlist = wishlistRepository.findById(wishlistId)
                .orElseThrow(() -> new RuntimeException("Wishlist item not found"));

        // Remove from wishlist
        wishlistRepository.delete(wishlist);

        // Add to cart
        return addToCart(userId, wishlist.getProductId(), null, quantity);
    }

    private CartDto toDto(Cart cart) {
        CartDto dto = new CartDto();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUserId());
        dto.setProductId(cart.getProductId());
        dto.setSkuId(cart.getSkuId());
        dto.setQuantity(cart.getQuantity());
        dto.setPrice(cart.getPrice());
        dto.setCreatedAt(cart.getCreatedAt());
        dto.setUpdatedAt(cart.getUpdatedAt());

        // ✅ calculate total for this item
        dto.setTotalItemPrice(cart.getPrice() * cart.getQuantity());

        productRepository.findById(cart.getProductId())
                .ifPresent(product -> dto.setProductDto(toProductDTO(product)));

        if (cart.getSkuId() != null) {
            skuRepository.findById(cart.getSkuId())
                    .ifPresent(sku -> dto.setSkuDto(toSkuDto(sku)));
        }

        return dto;
    }

    
    
    @Override
    public void removeCartItem(UUID userId, UUID cartId) {
        cartRepository.findById(cartId)
                .filter(c -> c.getUserId().equals(userId))
                .ifPresent(cartRepository::delete);
    }

    @Override
    public void clearCart(UUID userId) {
        List<Cart> userCartItems = cartRepository.findByUserId(userId);
        cartRepository.deleteAll(userCartItems);
    }
    
    @Override
    public void removeCartItems(UUID userId, List<UUID> cartIds) {
        List<Cart> carts = cartRepository.findAllById(cartIds);
        carts.stream()
             .filter(c -> c.getUserId().equals(userId))
             .forEach(cartRepository::delete);
    }


    
    private ProductDto toProductDTO(Product product) {
	    ProductDto dto = new ProductDto();
	    dto.setId(product.getId());
	    dto.setCategoryId(product.getCategoryId());
	    dto.setSubCategoryId(product.getSubCategoryId());
	    dto.setBrandId(product.getBrandId());

	    // Resolve category, subcategory, brand names
	    categoryRepository.findById(product.getCategoryId())
	            .ifPresent(cat -> dto.setCategoryName(cat.getName()));
	    subCategoryRepository.findById(product.getSubCategoryId())
	            .ifPresent(sub -> dto.setSubCategoryName(sub.getName()));
	    brandRepository.findById(product.getBrandId())
	            .ifPresent(brand -> dto.setBrandName(brand.getName()));

	    dto.setProductTitle(product.getProductTitle());
	    dto.setDescription(product.getDescription());
	    dto.setIsPrice(product.getIsPrice());
	    dto.setWasPrice(product.getWasPrice());

	    // ✅ Use your existing method to fetch SKUs by productId
	    List<SkuDto> skuDtos = catalogService.getSkusByProduct(product.getId());
	    dto.setSkus(skuDtos);

	    dto.setColors(product.getColors());
	    dto.setAvailableStock(product.getAvailableStock());
	    dto.setImages(product.getImages());
	    dto.setMetaTitle(product.getMetaTitle());
	    dto.setMetaDesc(product.getMetaDesc());
	    dto.setStatus(product.getStatus());

	    return dto;
	}
    
    
   

    private SkuDto toSkuDto(Sku sku) {
        List<ProductImageDto> imageDtos = productImageRepository.findBySkuId(sku.getId())
                .stream()
                .map(img -> new ProductImageDto(
                        img.getId(),
                        img.getProductId(),
                        img.getSkuId(),
                        img.getFileName(),
                        img.getUrl()
                ))
                .toList();

        return SkuDto.builder()
                .id(sku.getId())
                .skuCode(sku.getSkuCode())
                .price(sku.getPrice())
                .stockQuantity(sku.getStockQuantity())
                .productId(sku.getProductId())
                .hexCode(sku.getHexCode())
                .attributes(
                    sku.getAttributes().stream()
                        .map(attr -> new SkuAttributeDto(
                            attr.getId(),
                            attr.getAttributeId(),
                            attr.getAttribute().getName(),
                            sku.getId(),
                            List.of(attr.getValue())
                        ))
                        .toList()
                )
                .imageDtos(imageDtos) // ✅ attach images
                .imageUrls(imageDtos.stream().map(ProductImageDto::getUrl).toList())
                .imageFileNames(imageDtos.stream().map(ProductImageDto::getFileName).toList())
                .build();
    }

    
//    private SkuDto toSkuDto(Sku sku) {
//        return SkuDto.builder()
//                .id(sku.getId())
//                .skuCode(sku.getSkuCode())
//                .price(sku.getPrice())
//                .stockQuantity(sku.getStockQuantity())
//                .productId(sku.getProductId())
//                .hexCode(sku.getHexCode())
//                .attributes(
//                    sku.getAttributes().stream()
//                        .map(attr -> new SkuAttributeDto(
//                            attr.getId(),
//                            attr.getAttributeId(),
//                            attr.getAttribute().getName(), // Attribute entity has getName()
//                            sku.getId(),
//                            List.of(attr.getValue())       // ✅ wrap single String into List<String>
//                        ))
//                        .toList()
//                )
//                // Leave these null for now (not in Sku entity)
//                .imageUrls(null)
//                .imageFileNames(null)
//                .imageDtos(null)
//                .attributeValueIds(null)
//                .build();
//    }


    
}
