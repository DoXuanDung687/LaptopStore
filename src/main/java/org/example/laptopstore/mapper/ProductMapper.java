package org.example.laptopstore.mapper;

import lombok.RequiredArgsConstructor;
import org.example.laptopstore.dto.response.category.CategoryResponse;
import org.example.laptopstore.dto.response.image.ImageThumbnailResponse;
import org.example.laptopstore.dto.response.product.admin.ProductOptionResponse;
import org.example.laptopstore.dto.response.product.admin.ProductResponse;
import org.example.laptopstore.dto.response.product.admin.ProductVariantResponse;
import org.example.laptopstore.dto.response.product.list.ProductListResponse;
import org.example.laptopstore.dto.response.product.list.ProductOptionListResponse;
import org.example.laptopstore.dto.response.product.user.ProductUserResponse;
import org.example.laptopstore.entity.Product;
import org.example.laptopstore.entity.ProductOption;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductMapper {
    private final ModelMapper modelMapper;
    private final BrandMapper brandMapper;

    public ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }
        ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
        productResponse.setBrand(brandMapper.toResponse(product.getBrand()));
        if(product.getProductOptions()!= null && !product.getProductOptions().isEmpty()){
            productResponse.setOptions(product.getProductOptions().stream().filter(option -> !option.getIsDelete()).map(option -> {
                ProductOptionResponse productOptionResponse = modelMapper.map(option, ProductOptionResponse.class);
                if(productOptionResponse.getProductVariants() != null && !productOptionResponse.getProductVariants().isEmpty()){
                    List<ProductVariantResponse> productVariantResponses = option.getProductVariants().stream().filter(variant -> !variant.getIsDelete()).map(variant -> modelMapper.map(variant, ProductVariantResponse.class)).toList();
                    productOptionResponse.setProductVariants(productVariantResponses);
                }
                return productOptionResponse;
            }).toList());
        }
        productResponse.setCategory(modelMapper.map(product.getCategory(), CategoryResponse.class));
        List<ImageThumbnailResponse> imageThumbnailResponses = product.getImages().stream().map(image -> modelMapper.map(image, ImageThumbnailResponse.class)).toList();
        productResponse.setImages(imageThumbnailResponses);
        return productResponse;
    }

    public ProductUserResponse toProductUserDetail(Product product) {
        if (product == null) {
            return null;
        }
        ProductUserResponse productUserResponse = modelMapper.map(product, ProductUserResponse.class);
        productUserResponse.setBrand(brandMapper.toResponse(product.getBrand()));
        productUserResponse.setCategory(modelMapper.map(product.getCategory(), CategoryResponse.class));
        List<ImageThumbnailResponse> imageThumbnailResponses = product.getImages().stream().map(image -> modelMapper.map(image, ImageThumbnailResponse.class)).toList();
        productUserResponse.setImages(imageThumbnailResponses);
        return productUserResponse;
    }

    public ProductListResponse toProductListResponse(Product product) {
        if (product == null) {
            return null;
        }
        ProductListResponse productListResponse = modelMapper.map(product, ProductListResponse.class);
        productListResponse.setBrand(brandMapper.toResponse(product.getBrand()));
        product.getProductOptions()
                .stream()
                .filter(productOption -> !productOption.getIsDelete())
                .min(Comparator.comparing(ProductOption::getPrice)).ifPresent(minPriceOption -> productListResponse.setProductOption(modelMapper.map(minPriceOption, ProductOptionListResponse.class)));

        productListResponse.setCategory(modelMapper.map(product.getCategory(), CategoryResponse.class));
        List<ImageThumbnailResponse> imageThumbnailResponses = product.getImages().stream().map(image -> modelMapper.map(image, ImageThumbnailResponse.class)).toList();
        productListResponse.setImages(imageThumbnailResponses);
        return productListResponse;
    }

}
