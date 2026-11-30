insert into user_account (email, display_name, role, created_at) values
    ('jan.nowak@example.com', 'Jan', 'USER', current_timestamp);

insert into order_header (user_account_id, order_date, requested_delivery_date, status, street, city, postal_code) values
    ((select id from user_account where email = 'jan.nowak@example.com'), '2026-09-15', '2026-09-20', 'COMPLETED', 'Kwiatowa', 'Kraków', '30-001'),
    ((select id from user_account where email = 'jan.nowak@example.com'), '2026-11-02', '2026-11-08', 'PENDING', 'Kwiatowa', 'Kraków', '30-001'),
    ((select id from user_account where email = 'jan.nowak@example.com'), '2026-10-10', '2026-10-15', 'COMPLETED', 'Kwiatowa', 'Kraków', '30-001');
