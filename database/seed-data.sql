USE online_book_store_db;

-- After running this base seed, run database/real-book-catalog.sql
-- to replace generated book placeholders with real titles, ISBN cover URLs,
-- authors, publishers, and demo INR prices.

INSERT INTO roles (role_id, role_name, description) VALUES
(1, 'ROLE_ADMIN', 'Administrator role'),
(2, 'ROLE_USER', 'Customer role');

INSERT INTO users (user_id, full_name, email, phone_number, password_hash, enabled, account_non_locked) VALUES
(1, 'System Admin', 'admin@bookstore.com', '9000000001', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true),
(2, 'Aarav Sharma', 'aarav@example.com', '9000000002', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true),
(3, 'Priya Nair', 'priya@example.com', '9000000003', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true),
(4, 'Kabir Mehta', 'kabir@example.com', '9000000004', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true),
(5, 'Meera Iyer', 'meera@example.com', '9000000005', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true),
(6, 'Rohan Das', 'rohan@example.com', '9000000006', '$2a$10$E/yYJLldUUgT6y4/03gQFeeE//MsJtHzeoSIH4np0gKGT6vrmYGIG', true, true);

INSERT INTO user_roles (user_id, role_id) VALUES
(1, 1),
(2, 2),
(3, 2),
(4, 2),
(5, 2),
(6, 2);

INSERT INTO categories (category_id, category_name, slug, description, active) VALUES
(1, 'Fiction', 'fiction', 'Novels and stories', true),
(2, 'Science', 'science', 'Science and discovery', true),
(3, 'Technology', 'technology', 'Programming and IT books', true),
(4, 'Business', 'business', 'Business and management', true),
(5, 'History', 'history', 'History and civilization', true),
(6, 'Biography', 'biography', 'Life stories', true),
(7, 'Self Help', 'self-help', 'Personal growth books', true),
(8, 'Children', 'children', 'Children books', true),
(9, 'Comics', 'comics', 'Graphic novels and comics', true),
(10, 'Academic', 'academic', 'College and academic books', true);

DELIMITER //

CREATE PROCEDURE seed_books()
BEGIN
    DECLARE i INT DEFAULT 1;
    WHILE i <= 100 DO
        INSERT INTO books (
            category_id, title, author, isbn, publisher, price, discount_percent,
            stock_quantity, language, description, image_url, average_rating,
            review_count, availability, publication_date, active
        ) VALUES (
            ((i - 1) MOD 10) + 1,
            CONCAT('Book Title ', i),
            CONCAT('Author ', ((i - 1) MOD 20) + 1),
            CONCAT('9780000000', LPAD(i, 3, '0')),
            CONCAT('Publisher ', ((i - 1) MOD 8) + 1),
            199 + (i * 7),
            (i MOD 5) * 5,
            10 + (i MOD 35),
            CASE WHEN i MOD 4 = 0 THEN 'Hindi' WHEN i MOD 3 = 0 THEN 'Tamil' ELSE 'English' END,
            CONCAT('Detailed description for Book Title ', i, '.'),
            CONCAT('https://picsum.photos/seed/book-', i, '/360/480'),
            ROUND(3.5 + ((i MOD 15) / 10), 2),
            i MOD 30,
            'IN_STOCK',
            DATE_ADD('2018-01-01', INTERVAL i MONTH),
            true
        );
        SET i = i + 1;
    END WHILE;
END//

CALL seed_books()//
DROP PROCEDURE seed_books//

CREATE PROCEDURE seed_orders()
BEGIN
    DECLARE i INT DEFAULT 1;
    WHILE i <= 10 DO
        INSERT INTO orders (
            order_id, user_id, order_number, order_status, subtotal, tax_amount,
            discount_amount, shipping_amount, grand_total, shipping_full_name,
            shipping_phone_number, shipping_address_line1, shipping_city,
            shipping_state, shipping_country, shipping_pincode, tracking_number,
            placed_at
        ) VALUES (
            i,
            (i MOD 5) + 2,
            CONCAT('ORD-SEED-', LPAD(i, 4, '0')),
            CASE WHEN i MOD 5 = 0 THEN 'DELIVERED' WHEN i MOD 4 = 0 THEN 'SHIPPED' WHEN i MOD 3 = 0 THEN 'CONFIRMED' ELSE 'PENDING' END,
            500 + (i * 50),
            25 + (i * 3),
            0,
            49,
            574 + (i * 53),
            CONCAT('Customer ', i),
            CONCAT('90000010', LPAD(i, 2, '0')),
            CONCAT('Street ', i, ', Main Road'),
            'Hyderabad',
            'Telangana',
            'India',
            '500001',
            CONCAT('TRK', LPAD(i, 6, '0')),
            DATE_SUB(NOW(), INTERVAL i DAY)
        );

        INSERT INTO order_items (
            order_id, book_id, book_title, book_author, isbn, quantity,
            unit_price, discount_percent, line_total
        ) VALUES (
            i,
            i,
            CONCAT('Book Title ', i),
            CONCAT('Author ', ((i - 1) MOD 20) + 1),
            CONCAT('9780000000', LPAD(i, 3, '0')),
            1 + (i MOD 2),
            250 + (i * 5),
            0,
            (1 + (i MOD 2)) * (250 + (i * 5))
        );

        INSERT INTO payments (
            order_id, user_id, payment_method, payment_status, transaction_id,
            amount, paid_at
        ) VALUES (
            i,
            (i MOD 5) + 2,
            CASE WHEN i MOD 3 = 0 THEN 'UPI' WHEN i MOD 2 = 0 THEN 'CREDIT_CARD' ELSE 'CASH_ON_DELIVERY' END,
            CASE WHEN i MOD 2 = 0 THEN 'PAID' ELSE 'PENDING' END,
            CONCAT('TXN-SEED-', LPAD(i, 5, '0')),
            574 + (i * 53),
            CASE WHEN i MOD 2 = 0 THEN NOW() ELSE NULL END
        );
        SET i = i + 1;
    END WHILE;
END//

CALL seed_orders()//
DROP PROCEDURE seed_orders//

DELIMITER ;

INSERT INTO reviews (user_id, book_id, order_item_id, rating, review_title, review_comment, approved) VALUES
(2, 1, 1, 5, 'Excellent read', 'A very useful and enjoyable book.', true),
(3, 2, 2, 4, 'Good book', 'Clear language and strong examples.', true),
(4, 3, 3, 5, 'Loved it', 'Highly recommended for students.', true),
(5, 4, 4, 4, 'Worth buying', 'Good quality and useful content.', true),
(6, 5, 5, 3, 'Decent', 'Helpful but could be deeper.', true),
(2, 6, 6, 5, 'Great', 'One of the best in this category.', true);

INSERT INTO cart (user_id, book_id, quantity) VALUES
(2, 11, 1),
(2, 12, 2),
(3, 13, 1);

INSERT INTO wishlist (user_id, book_id) VALUES
(2, 21),
(2, 22),
(3, 23),
(4, 24);
