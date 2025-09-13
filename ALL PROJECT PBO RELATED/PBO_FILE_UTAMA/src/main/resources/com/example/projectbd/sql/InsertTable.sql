-- Payment
INSERT INTO payment (payment_type) VALUES ('Cash'),('Petra Bank')
INSERT INTO payment (id_payment, payment_type) VALUES (0, 'none')
-- Untuk default sementara karena id_payment memiliki constraint not null (akan diupdate saat mengisi order details)

-- Add Ons
INSERT INTO add_ons (name_addons) VALUES
('Caramel Sauce'),
('Strawberry Sauce'),
('Chocolate Sprinkle'),
('Hazelnut Syrup'),
('Whipped Cream'),
('Ice Cream');

-- Size Add Ons
INSERT INTO size_add_ons (size_ao) VALUES
('Small'),
('Medium'),
('Large');

-- Size Beverages
INSERT INTO size_bev (size_bev) VALUES
('Small'),
('Medium'),
('Large');

-- Category Beverages
INSERT INTO category_bev (category_name) VALUES
('Coffee'),
('Cream'),
('Tea'),
('Smoothie');

-- Beverages
INSERT INTO beverage (name_beverage, category_bev_id_category) VALUES
('Americano', 1),
('Coffee Latte', 1),
('Cappuccino', 1),
('Dark Mocha', 1),
('Vanilla Cream', 2),
('Green Tea Cream', 2),
('Lychee Tea', 3),
('Milk Tea', 3),
('Strawberry Smoothie', 4),
('Banana Smoothie', 4);

-- Cashiers
INSERT INTO cashier (name_cashier, username, password) VALUES
('Fifi Davis', 'fifi7y7', 'f1f123'),
('Jane Kia', 'janeskiki', 'kkjane33'),
('Aqin Young', 'younggqin', 'youngq1n'),
('Emily Han', 'emilyham', 'emilyemi'),
('Yona Wilson', 'yowilson', 'wilsonyow'),
('Jessica Este', 'jessicast', 'jc123jc'),
('David Matt', 'davidmattt', 'davidmed'),
('Sarah Hino', 'sarahino', 'sarahinos'),
('Findy Anderson', 'finderson', 'andrspwd'),
('Laura Harin', 'lauraharin', 'laurapass');

-- Memberships
INSERT INTO membership (member_name, phone_number, total_point) VALUES
('Alice Winar', '081235456788', 100),
('Bobby Harrison', '082236489789', 200),
('Charlie Plight', '082375891467', 150),
('Diana Bluer', '081467937480', 180),
('Ethan Andy', '085241278905', 170),
('Fiona Jennifer', '085824906481', 220),
('George Sho', '086783941790', 90),
('Hannah Benedict', '085673982371', 130),
('Ian Jose', '089327645189', 110),
('Jasmin Aldin', '081578463500', 140);

-- Price Add Ons
INSERT INTO price_add_ons (price_ao, add_ons_id_addons, size_add_ons_id_size_ao) VALUES
(5000, 1, 1),
(7000, 1, 2),
(10000, 1, 3),
(5000, 2, 1),
(7000, 2, 2),
(10000, 2, 3),
(5000, 3, 1),
(7000, 3, 2),
(10000, 3, 3),
(5000, 4, 1),
(7000, 4, 2),
(10000, 4, 3),
(5000, 5, 1),
(7000, 5, 2),
(10000, 5, 3),
(5000, 6, 1),
(7000, 6, 2),
(10000, 6, 3);

-- Price Beverages
INSERT INTO price_bev (price_bev, beverage_id_beverage, size_bev_id_size_bev) VALUES
(20000, 1, 1),
(30000, 1, 2),
(50000, 1, 3),
(27000, 2, 1),
(45000, 2, 2),
(53000, 2, 3),
(38000, 3, 1),
(47000, 3, 2),
(58000, 3, 3),
(30000, 4, 1),
(40000, 4, 2),
(60000, 4, 3),
(50000, 5, 1),
(55000, 5, 2),
(61000, 5, 3),
(50000, 6, 1),
(55000, 6, 2),
(61000, 6, 3),
(30000, 7, 1),
(40000, 7, 2),
(50000, 7, 3),
(28000, 8, 1),
(35000, 8, 2),
(42000, 8, 3),
(25000, 9, 1),
(30000, 9, 2),
(35000, 9, 3),
(30000, 10, 1),
(40000, 10, 2),
(50000, 10, 3);

-- Promos
INSERT INTO promo (promo_name, start_date, end_date, discount_pct, beverage_id_beverage, category_bev_id_category, payment_id_payment) VALUES
('Coffee Time with PetraBank 15%', '2024-02-01', '2024-02-29', 15, NULL, 1, 2),
('Cash 10%', '2024-03-01', '2024-03-31', 10, NULL, NULL, 1),
('Americano 10% (PetraBank)', '2024-03-01', '2024-03-31', 10, 1, NULL, 2),
('Smoothie Week 25% (cash only)', '2024-04-14', '2024-04-21', 25, NULL, 4, 1),
('Green Tea Day 50%', '2024-05-31', '2024-05-31', 50, 6, NULL, NULL);

--ORDER
INSERT INTO "order" (
    number_order, cust_name, "date", "time", total_price, "change", "point",
    cashier_id_cashier, payment_id_payment, payment_amount,
    membership_id_member, status_aktif
) VALUES
    (1, 'Ian Jose', '2024-03-02', '12:01:08.963981', 732000, 0, 73, 10, 1, 732000, 9, 1),
    (3, 'Clarisa', '2024-03-02', '12:02:58.265162', 112500, 0, 0, 10, 1, 112500, null, 1),
    (4, 'Fiora', '2024-03-02', '12:03:56.702479', 55000, 0, 0, 5, 1, 55000, null, 1),
    (5, 'Fiora', '2024-03-03', '12:04:14.288452', 150000, 0, 0, 6, 1, 150000, null, 1),
    (6, 'YonatanGanteng', '2024-03-03', '12:04:36.730606', 25500, 0, 0, 9, 2, 25500, null, 1),
    (7, 'NexCarlos', '2024-03-04', '12:05:08.912716', 105000, 95000, 0, 5, 1, 200000, null, 1),
    (8, 'Fiona Jennifer', '2024-03-04', '12:05:57.194663', 30000, 20000, 3, 1, 1, 50000, 6, 1),
    (9, 'Alice Winar', '2024-03-04', '12:06:20.606229', 400000, 0, 40, 10, 2, 400000, 1, 1),
    (10, 'Bobby Harrison', '2024-03-05', '12:07:23.396355', 93750, 6250, 9, 9, 1, 100000, 2, 1),
    (11, 'Pocky', '2024-03-05', '12:08:05.745251', 51000, 0, 5, 10, 2, 51000, null, 1),
    (12, 'Jasmin Aldin', '2024-03-05', '12:08:50.734930', 160650, 0, 16, 10, 2, 160650, 10, 1),
    (13, 'Ian Jose', '2024-04-09', '12:09:34.603679', 455000, 45000, 45, 6, 1, 500000, 9, 1),
    (15, 'Hannah Benedict', '2024-04-09', '12:13:23.929801', 183800, 16200, 18, 5, 1, 200000, 8, 1),
    (16, 'George Sho', '2024-04-09', '12:14:53.939516', 159300, 40700, 15, 10, 1, 200000, 7, 1),
    (17, 'Ethan Andy', '2024-04-09', '12:26:46.533132', 60000, 40000, 6, 8, 1, 100000, 5, 1);

--ORDERDETAIL
INSERT INTO order_detail (
    id_detail, jumlah, note, price_bev_after_disc, price_ao, disc_bev_amount,
    promo_id_promo, order_number_order, price_bev_id_price_bev,
    price_add_ons_id_price_ao, status_aktif
) VALUES
    (1, 12, '', 732000, NULL, 0, NULL, 1, 15, NULL, 1),
    (2, 3, 'less sugar mas', 112500, 5000, 25, 4, 3, 30, 4, 1),
    (3, 1, '', 55000, NULL, 0, NULL, 4, 14, NULL, 1),
    (4, 5, '', 150000, NULL, 25, 4, 5, 29, NULL, 1),
    (5, 1, '', 25500, 10000, 15, 1, 6, 10, 3, 1),
    (6, 3, '', 105000, 5000, 0, NULL, 7, 23, 16, 1),
    (7, 1, '', 30000, NULL, 0, NULL, 8, 19, NULL, 1),
    (8, 16, 'less sugar bro', 400000, NULL, 50, 5, 9, 16, NULL, 1),
    (9, 5, 'less sugar', 93750, 10000, 25, 4, 10, 25, 12, 1),
    (10, 3, 'hai', 51000, 10000, 15, 1, 11, 1, 18, 1),
    (11, 7, '', 160650, 10000, 15, 1, 12, 4, 9, 1),
    (12, 13, '', 455000, NULL, 0, NULL, 13, 23, NULL, 1),
    (14, 2, '', 60000, 10000, 25, 4, 15, 29, 9, 1),
    (15, 3, '', 91500, NULL, 50, 5, 15, 18, NULL, 1),
    (16, 1, '', 32300, NULL, 15, 1, 15, 7, NULL, 1),
    (17, 1, '', 49300, NULL, 15, 1, 16, 9, NULL, 1),
    (18, 1, '', 20000, NULL, 0, NULL, 16, 1, NULL, 1),
    (19, 3, '', 90000, NULL, 0, NULL, 16, 19, NULL, 1),
    (20, 2, '', 60000, NULL, 0, NULL, 17, 19, NULL, 1);

--ALTER SEQUENCE AGAR SERIAL YANG ADA DI PROGRAM TERSINKRONISASI DENGAN SERIAL SQL
ALTER SEQUENCE order_detail_id_detail_seq RESTART WITH 21;
ALTER SEQUENCE order_number_order_seq RESTART WITH 18;