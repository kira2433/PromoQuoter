-- data.sql
-- INSERT INTO products (id, name, category, price, stock) VALUES
-- ('550e8400-e29b-41d4-a716-446655440000', 'Laptop', 'ELECTRONICS', 999.99, 10),
-- ('550e8400-e29b-41d4-a716-446655440001', 'T-Shirt', 'CLOTHING', 19.99, 50),
-- ('550e8400-e29b-41d4-a716-446655440002', 'Coffee Mug', 'HOME', 9.99, 30),
-- ('550e8400-e29b-41d4-a716-446655440003', 'Smartphone', 'ELECTRONICS', 699.99, 15);

INSERT INTO promotions (id, name, type, priority, active) VALUES
('660e8400-e29b-41d4-a716-446655440000', '10% Off Electronics', 'PERCENT_OFF_CATEGORY', 1, true),
('660e8400-e29b-41d4-a716-446655440001', 'Buy 2 Get 1 Free T-Shirts', 'BUY_X_GET_Y', 2, true);

INSERT INTO promotion_parameters (promotion_id, param_key, param_value) VALUES
('660e8400-e29b-41d4-a716-446655440000', 'category', 'ELECTRONICS'),
('660e8400-e29b-41d4-a716-446655440000', 'percentage', '10'),
('660e8400-e29b-41d4-a716-446655440001', 'productId', '550e8400-e29b-41d4-a716-446655440001'),
('660e8400-e29b-41d4-a716-446655440001', 'buyX', '2'),
('660e8400-e29b-41d4-a716-446655440001', 'getY', '1');