-- Sample data for Q5.3. Load it into the database your Main creates:
--   sqlite3 pedalpoint.db < resources/seed.sql
-- It only works if your schema from Q5.2 is correct.

INSERT INTO stations (id, station_code, name, suburb, capacity) VALUES
  (1, 'MAB-01', 'Maboneng Hub',     'Maboneng',     20),
  (2, 'MEL-01', 'Melville Hub',     'Melville',     15),
  (3, 'SAN-01', 'Sandton Hub',      'Sandton',      25),
  (4, 'BRA-01', 'Braamfontein Hub', 'Braamfontein', 10),
  (5, 'PAR-01', 'Parktown Hub',     'Parktown',     12);

INSERT INTO riders (id, email, full_name, phone, membership) VALUES
  (1, 'sipho@example.com',  'Sipho Dlamini',  '0821111111', 'STUDENT'),
  (2, 'zanele@example.com', 'Zanele Mokoena', NULL,         'MEMBER'),
  (3, 'kabelo@example.com', 'Kabelo Nkosi',   '0833333333', 'CASUAL'),
  (4, 'naledi@example.com', 'Naledi Khumalo', '0844444444', 'MEMBER'),
  (5, 'thabo@example.com',  'Thabo Sithole',  '0855555555', 'CASUAL'),
  (6, 'ayesha@example.com', 'Ayesha Patel',   NULL,         'STUDENT');

INSERT INTO bikes (id, bike_tag, kind, model, home_station_id, retired_on) VALUES
  (1, 'CB-101', 'CITY',  'Trek Verve',      1, NULL),
  (2, 'CB-102', 'CITY',  'Trek Verve',      1, NULL),
  (3, 'EB-201', 'EBIKE', 'Giant Explore',   1, NULL),
  (4, 'EB-202', 'EBIKE', 'Giant Explore',   2, NULL),
  (5, 'CG-301', 'CARGO', 'Urban Arrow',     2, NULL),
  (6, 'CB-103', 'CITY',  'Marin Fairfax',   3, NULL),
  (7, 'EB-203', 'EBIKE', 'Specialized Turbo', 3, NULL),
  (8, 'CB-104', 'CITY',  'Marin Fairfax',   3, NULL);

INSERT INTO hires (id, rider_id, bike_id, pickup_station_id, return_station_id, picked_up_at, returned_at, total_charge) VALUES
  (1,  1, 1, 1, 1,    '2026-11-02 08:00', '2026-11-02 17:00', 80.00),
  (2,  1, 3, 1, 2,    '2026-11-09 09:00', '2026-11-10 09:00', 140.00),
  (3,  2, 5, 2, 2,    '2026-11-10 10:00', '2026-11-12 10:00', 270.00),
  (4,  2, 1, 1, 3,    '2026-11-15 08:30', '2026-11-15 18:00', 72.00),
  (5,  3, 4, 2, 2,    '2026-11-20 07:45', '2026-11-21 07:45', 140.00),
  (6,  4, 6, 3, 3,    '2026-11-22 09:00', '2026-11-22 12:00', 72.00),
  (7,  4, 7, 3, NULL, '2026-12-01 08:00', NULL,               NULL),
  (8,  3, 2, 1, NULL, '2026-12-02 11:00', NULL,               NULL),
  (9,  2, 4, 2, NULL, '2026-12-03 07:00', NULL,               NULL),
  (10, 1, 6, 3, 1,    '2026-11-28 10:00', '2026-11-28 14:00', 60.00);
