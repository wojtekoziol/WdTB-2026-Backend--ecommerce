-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('wojciech.koziol@student.merito.pl',   'Wojciech',   'USER',    current_timestamp),
    ('dorian.kita@student.merito.pl',  'Dorian',  'USER',    current_timestamp),
    ('mateusz.frackowiak@example.com',       'Mateusz', 'USER', current_timestamp),
    ('admin@example.com',       'Admin', 'ADMIN',   current_timestamp);

-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);

-- ===== LAB 02 · <tabela 1> =====
insert into product (name, description, product_size, standard_price) values
    ('Bike', 'Sport bike', 'MEDIUM', 1000.00),
    ('Skateboad', 'Cool skateboard', 'SMALL', 150.00),
    ('Ball', 'Soccer ball', 'SMALL', 50.00);

-- ===== LAB 02 · <tabela 2> =====
-- user_account_id: numer konta z sekcji user_account (1 = Wojciech, 2 = Dorian, 3 = Mateusz)
insert into order_header (user_account_id, order_date, requested_delivery_date, status, street, city, postal_code) values
    (1, '2026-10-01', '2026-10-07', 'PENDING', 'Sezamkowa', 'Wrocław', '60-415'),
    (2, '2026-10-25', '2026-10-31', 'PENDING', 'Czekoladowa', 'Wrocław', '39-745'),
    (3, '2026-10-01', '2026-10-02', 'COMPLETED', 'Brązowa', 'Warszawa', '12-215');

-- ===== LAB 02 · <tabela 3> =====
-- order_header_id i product_id wskazują wiersze z sekcji powyżej
insert into order_line (order_header_id, product_id, quantity, price, discount_pct, comment) values
    (1, 3, 5, 50.00, 5, null),
    (1, 1, 1, 1000.00, 0, null),
    (2, 2, 20, 150.00, 20, 'Cool skateboard, nice discount');

-- ===== LAB 03 · invoice =====
-- order_header_id: każda faktura wskazuje inne zamówienie
insert into invoice (order_header_id, invoice_number, issue_date, total_amount) values
    (1, 'FV/2026/10/001', '2026-10-01', 1237.50),
    (2, 'FV/2026/10/002', '2026-10-25', 2400.00),
    (3, 'FV/2026/10/003', '2026-10-01', 0.00);


-- ===== LAB 03 · stock =====
-- product_id: produkt z sekcji product (1 = Bike, 2 = Skateboard, 3 = Ball)
insert into stock (product_id, location, quantity, updated_at) values
    (1, 'A-01',   5, '2026-10-01 08:00:00'),
    (2, 'A-02',  40, '2026-10-01 08:00:00'),
    (3, 'B-03', 120, '2026-10-01 08:00:00'),
    (3, 'B-04',  15, '2026-10-20 12:00:00');