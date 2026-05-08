-- Categories
INSERT INTO categories (category_name) VALUES ('Men'), ('Women'), ('Kids');

-- Products: Men
INSERT INTO products (category_id, product_name, description, brand, base_price, discount_percent, main_image, status) VALUES 
(1, 'Oversized Black Tee', 'Premium cotton oversized t-shirt in classic black.', 'UrbanWear', 1299, 15, 'https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Sage Green Hoodie', 'Heavyweight fleece hoodie for ultimate comfort.', 'CozyClub', 2499, 20, 'https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Denim Trucker Jacket', 'Classic indigo denim jacket with a modern fit.', 'DenimCo', 3999, 10, 'https://images.unsplash.com/photo-1576905341935-4204126955d8?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'White Leather Sneakers', 'Clean and minimal sneakers for every occasion.', 'FootStep', 4500, 25, 'https://images.unsplash.com/photo-1549298916-b41d501d3772?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Khaki Cargo Pants', 'Multi-pocket cargo pants in premium twill.', 'StreetSide', 2199, 12, 'https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Midnight Silver Watch', 'Elegant analog watch with stainless steel strap.', 'TimeCraft', 5999, 15, 'https://images.unsplash.com/photo-1524592094714-0f0654e20314?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Slim Fit Chinos', 'Perfectly tailored chinos for semi-formal looks.', 'UrbanWear', 1899, 10, 'https://images.unsplash.com/photo-1624371414361-e6e8ea4c7957?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Graphic Print Sweatshirt', 'Bold graphic print on soft brushed cotton.', 'BoldLine', 1999, 20, 'https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Nylon Bomber Jacket', 'Water-resistant bomber jacket in navy blue.', 'AeroFit', 3499, 15, 'https://images.unsplash.com/photo-1591047139829-d91aecb6caea?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(1, 'Running Performance Shoes', 'Lightweight mesh running shoes for athletes.', 'SwiftRun', 3200, 30, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=800&q=80', 'ACTIVE');

-- Products: Women
INSERT INTO products (category_id, product_name, description, brand, base_price, discount_percent, main_image, status) VALUES 
(2, 'Floral Summer Dress', 'Breathable linen dress with vibrant floral prints.', 'Bloom', 2999, 20, 'https://images.unsplash.com/photo-1572804013307-a9a111dc8240?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'White Crop Top', 'Simple and chic ribbed cotton crop top.', 'Silk&Co', 899, 10, 'https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Leather Crossbody Bag', 'Genuine leather bag with gold-tone hardware.', 'Moda', 4999, 15, 'https://images.unsplash.com/photo-1548036328-c9fa89d128fa?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Nude Stiletto Heels', 'Classic pointed-toe heels for formal events.', 'StepUp', 3500, 25, 'https://images.unsplash.com/photo-1543163521-1bf539c55dd2?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Gold Plated Necklace', 'Minimalist daily wear jewelry piece.', 'Glow', 1599, 10, 'https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'High Waisted Skirt', 'Elegant A-line skirt in premium crepe fabric.', 'Bloom', 1799, 12, 'https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Silk Evening Gown', 'Luxurious silk gown for special occasions.', 'RoyalTouch', 8999, 15, 'https://images.unsplash.com/photo-1566174053879-31528523f8ae?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Denim Skinny Jeans', 'Stretchable denim jeans with a perfect fit.', 'DenimCo', 2499, 20, 'https://images.unsplash.com/photo-1541099649105-f69ad21f3246?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Knit Turtle Neck', 'Soft woolen knit for the winter season.', 'CozyClub', 1999, 15, 'https://images.unsplash.com/photo-1434389677669-e08b4cac3105?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(2, 'Quilted Tote Bag', 'Large capacity tote bag for daily essentials.', 'Moda', 2999, 10, 'https://images.unsplash.com/photo-1584917865442-de89df76afd3?auto=format&fit=crop&w=800&q=80', 'ACTIVE');

-- Products: Kids
INSERT INTO products (category_id, product_name, description, brand, base_price, discount_percent, main_image, status) VALUES 
(3, 'Mickey Mouse T-Shirt', 'Official Disney print on organic cotton.', 'KidsClub', 799, 10, 'https://images.unsplash.com/photo-1519232939144-8535058450e9?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(3, 'Yellow Rain Jacket', 'Bright and waterproof jacket for kids.', 'SafeDry', 1899, 20, 'https://images.unsplash.com/photo-1503944583220-79d8926ad5e2?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(3, 'Light-up Sneakers', 'Fun sneakers with LED lights in the sole.', 'FootStep', 2200, 15, 'https://images.unsplash.com/photo-1514989940723-e8e51635b782?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(3, 'Denim Shorts', 'Comfortable denim shorts with elastic waist.', 'DenimCo', 999, 10, 'https://images.unsplash.com/photo-1519457431-75514b731b73?auto=format&fit=crop&w=800&q=80', 'ACTIVE'),
(3, 'Striped Polo Shirt', 'Classic striped polo for little gentlemen.', 'LittleStars', 1199, 15, 'https://images.unsplash.com/photo-1519278406-1d50f8115967?auto=format&fit=crop&w=800&q=80', 'ACTIVE');

-- Product Variants (Sizes and Stock)
-- Adding for some products as examples
INSERT INTO product_variants (product_id, size, stock_quantity) VALUES 
(1, 'S', 50), (1, 'M', 100), (1, 'L', 80), (1, 'XL', 40),
(2, 'S', 30), (2, 'M', 60), (2, 'L', 50),
(11, 'S', 40), (11, 'M', 70), (11, 'L', 60),
(21, '2-4Y', 30), (21, '4-6Y', 50), (21, '6-8Y', 40);
