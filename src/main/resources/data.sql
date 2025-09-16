-- Insert Barbers
INSERT INTO barber (id, name) VALUES (1, 'Garvish');
INSERT INTO barber (id, name) VALUES (2, 'Devansh');
INSERT INTO barber (id, name) VALUES (3, 'Garvit');
INSERT INTO barber (id, name) VALUES (4, 'Garima');
INSERT INTO barber (id, name) VALUES (5, 'Mustakim');
INSERT INTO barber (id, name) VALUES (6, 'Venkatesh');
INSERT INTO barber (id, name) VALUES (7, 'Neeraj Pepsu');



INSERT INTO service_item (id, barber_id, name, price) VALUES (1, 1, 'Cutting', 300.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (2, 1, 'Beard Cutting', 150.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (3, 1, 'Hair Coloring', 800.00);

INSERT INTO service_item (id, barber_id, name, price) VALUES (4, 2, 'Cutting', 320.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (5, 2, 'Beard Cutting', 160.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (6, 2, 'Hair Coloring', 850.00);

INSERT INTO service_item (id, barber_id, name, price) VALUES (7, 3, 'Cutting', 280.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (8, 3, 'Beard Cutting', 140.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (9, 3, 'Hair Coloring', 750.00);

INSERT INTO service_item (id, barber_id, name, price) VALUES (10, 4, 'Cutting', 350.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (11, 4, 'Beard Cutting', 180.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (12, 4, 'Hair Coloring', 900.00);

INSERT INTO service_item (id, barber_id, name, price) VALUES (13, 5, 'Cutting', 400.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (14, 5, 'Beard Cutting', 280.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (15, 5, 'Hair Coloring', 900.00);

INSERT INTO service_item (id, barber_id, name, price) VALUES (16, 6, 'Cutting', 400.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (17, 6, 'Beard Cutting', 280.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (18, 6, 'Hair Coloring', 900.00);


INSERT INTO service_item (id, barber_id, name, price) VALUES (19, 7, 'Cutting', 400.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (20, 7, 'Beard Cutting', 280.00);
INSERT INTO service_item (id, barber_id, name, price) VALUES (21, 7, 'Hair Coloring', 900.00);


INSERT INTO users (id, username, email, password, role) VALUES
(1, 'admin', 'admin@salon.com', '123', 'ROLE_ADMIN');


INSERT INTO users (id, username, email, password, role) VALUES
(2, 'user', 'user@salon.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'ROLE_USER');