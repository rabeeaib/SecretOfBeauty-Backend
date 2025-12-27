package com.secretofbeauty.backend.config;

import com.secretofbeauty.backend.model.Product;
import com.secretofbeauty.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            // Makeup Products (1-10)
            productRepository.save(new Product(null, "Matte Lipstick - Red Velvet", "makeup", 24.99, "/images/products/Lipstick-Red.jpg", 15, "Long-lasting matte finish"));
            productRepository.save(new Product(null, "Liquid Foundation - Natural Beige", "makeup", 35.99, "/images/products/Liquid-Foundation.jpg", 20, "Natural coverage foundation"));
            productRepository.save(new Product(null, "Eyeshadow Palette - Nude Shades", "makeup", 45.00, "/images/products/Eyeshadow.jpg", 12, "12-shade nude palette"));
            productRepository.save(new Product(null, "Mascara - Volume & Length", "makeup", 18.50, "/images/products/Mascara.jpg", 30, "Volumizing mascara"));
            productRepository.save(new Product(null, "Blush Powder - Pink Glow", "makeup", 22.00, "/images/products/Blush-Powder.jpg", 25, "Natural pink blush"));
            productRepository.save(new Product(null, "Eyeliner Pencil - Black", "makeup", 12.99, "/images/products/Eyeliner.jpg", 40, "Waterproof eyeliner"));
            productRepository.save(new Product(null, "Lip Gloss - Shimmer Pink", "makeup", 15.99, "/images/products/Lip-Gloss.jpg", 18, "Shimmery lip gloss"));
            productRepository.save(new Product(null, "Setting Spray - Long Lasting", "makeup", 28.00, "/images/products/Setting-Spray.jpg", 22, "All-day setting spray"));
            productRepository.save(new Product(null, "Concealer - Light Coverage", "makeup", 19.99, "/images/products/Concealer.jpg", 28, "Lightweight concealer"));
            productRepository.save(new Product(null, "Bronzer - Sun Kissed", "makeup", 26.50, "/images/products/Bronzer.jpg", 16, "Matte bronzer"));

            // Skincare Products (11-20)
            productRepository.save(new Product(null, "Hydrating Face Cream", "skincare", 28.50, "/images/products/Face-Cream.jpg", 24, "Deep hydration cream"));
            productRepository.save(new Product(null, "Gentle Cleanser", "skincare", 19.99, "/images/products/Gentle-Cleanser.jpg", 30, "Gentle daily cleanser"));
            productRepository.save(new Product(null, "Vitamin C Serum", "skincare", 42.00, "/images/products/Vitamin-C-Serum.jpg", 18, "Brightening serum"));
            productRepository.save(new Product(null, "Night Repair Cream", "skincare", 38.99, "/images/products/Night-Repair-Cream.jpg", 20, "Overnight repair cream"));
            productRepository.save(new Product(null, "Eye Cream - Anti-Aging", "skincare", 32.50, "/images/products/Eye-Cream.jpg", 22, "Reduces fine lines"));
            productRepository.save(new Product(null, "Facial Toner", "skincare", 16.99, "/images/products/Facial-Toner.jpg", 35, "Balancing toner"));
            productRepository.save(new Product(null, "Exfoliating Scrub", "skincare", 21.99, "/images/products/Exfoliating-Scrub.jpg", 28, "Gentle exfoliator"));
            productRepository.save(new Product(null, "Face Mask - Clay", "skincare", 14.50, "/images/products/Face-Mask.jpg", 40, "Purifying clay mask"));
            productRepository.save(new Product(null, "Sunscreen SPF 50", "skincare", 24.99, "/images/products/Sunscreen-SPF-50.jpg", 32, "Broad spectrum protection"));
            productRepository.save(new Product(null, "Micellar Water", "skincare", 13.99, "/images/products/Micellar-Water.jpg", 45, "Makeup remover"));

            // Bodycare Products (21-30)
            productRepository.save(new Product(null, "Body Lotion - Shea Butter", "bodycare", 18.99, "/images/products/Body-Lotion.jpg", 30, "Moisturizing body lotion"));
            productRepository.save(new Product(null, "Shower Gel - Vanilla", "bodycare", 16.50, "/images/products/Shower-Gel.jpg", 25, "Vanilla scented gel"));
            productRepository.save(new Product(null, "Body Scrub - Coffee", "bodycare", 24.00, "/images/products/Body-Scrub.jpg", 20, "Exfoliating coffee scrub"));
            productRepository.save(new Product(null, "Hand Cream - Rose", "bodycare", 12.99, "/images/products/Hand-Cream.jpg", 40, "Rose scented hand cream"));
            productRepository.save(new Product(null, "Body Oil - Coconut", "bodycare", 22.50, "/images/products/Body-Oil.jpg", 18, "Nourishing body oil"));
            productRepository.save(new Product(null, "Bath Salts - Lavender", "bodycare", 15.99, "/images/products/Bath-Salts.jpg", 35, "Relaxing bath salts"));
            productRepository.save(new Product(null, "Deodorant - Natural", "bodycare", 9.99, "/images/products/Deodorant.jpg", 50, "Natural deodorant"));
            productRepository.save(new Product(null, "Body Butter - Mango", "bodycare", 20.99, "/images/products/Body-Butter.jpg", 22, "Rich body butter"));
            productRepository.save(new Product(null, "Foot Cream - Mint", "bodycare", 14.99, "/images/products/Foot-Cream.jpg", 28, "Cooling foot cream"));
            productRepository.save(new Product(null, "Body Wash - Citrus", "bodycare", 17.50, "/images/products/Body-Wash.jpg", 32, "Refreshing body wash"));

            System.out.println("✅ 30 products added to database!");
        }
    }
}