-- H2 Database Schema Script

-- 1. Populate Breeds
INSERT INTO breeds (breed_name, description) VALUES
                                                 ('German Shepherd', 'Highly intelligent and versatile working dog, ideal for search and rescue or protection.'),
                                                 ('Belgian Malinois', 'High-energy, intelligent, and hardworking; frequently used in police and military roles.'),
                                                 ('Labrador Retriever', 'Friendly and athletic, commonly used for detection and assistance work.'),
                                                 ('Dutch Shepherd', 'Alert, intelligent, and athletic; excellent for tracking and obedience.'),
                                                 ('Golden Retriever', 'Intelligent, friendly, and reliable for specialized assistance roles.');

-- 2. Populate Suppliers
INSERT INTO suppliers (supplier_name, contact_person, phone, email, address) VALUES
                                                                                 ('Elite K9 Academy', 'John Wick', '555-0101', 'contact@elitek9.com', '123 Training Grounds, Virginia'),
                                                                                 ('Heritage Breeders', 'Sarah Miller', '555-0202', 'info@heritagebreeders.net', '456 Rural Lane, Ohio'),
                                                                                 ('Global Working Dogs', 'Marcus Thorne', '555-0303', 'sales@globaldogs.com', '789 Service Way, Texas'),
                                                                                 ('Rescue Haven', 'Elena Gilbert', '555-0404', 'admin@rescuehaven.org', '101 Compassion Dr, Florida');

-- 3. Populate Kennelling Characteristics
INSERT INTO kennelling_characteristics (characteristic_name, description) VALUES
                                                                              ('Dog Aggressive', 'Must be housed in a single kennel; do not place near other dogs.'),
                                                                              ('Food Guarding', 'Displays aggression during feeding; use caution.'),
                                                                              ('High Drive', 'Requires significant mental and physical stimulation.'),
                                                                              ('Escape Artist', 'Known to attempt climbing or digging out of enclosures.'),
                                                                              ('Quiet', 'Minimal barking in the kennel environment.'),
                                                                              ('Medical Diet', 'Requires specific prescription food and feeding schedule.');

-- 4. Populate Dogs
-- Note: Using subqueries for breed_id and supplier_id for portability
INSERT INTO dogs (name, breed_id, supplier_id, badge_id, gender, birth_date, date_acquired, current_status, leaving_date, leaving_reason) VALUES
                                                                                                                                              ('Rex',
                                                                                                                                               (SELECT breed_id FROM breeds WHERE breed_name = 'German Shepherd'),
                                                                                                                                               (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Elite K9 Academy'),
                                                                                                                                               'K9-1001', 'MALE', '2020-05-15', '2021-06-01', 'IN_SERVICE', NULL, NULL),

                                                                                                                                              ('Bella',
                                                                                                                                               (SELECT breed_id FROM breeds WHERE breed_name = 'Belgian Malinois'),
                                                                                                                                               (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Heritage Breeders'),
                                                                                                                                               'K9-1002', 'FEMALE', '2021-02-10', '2022-03-15', 'IN_TRAINING', NULL, NULL),

                                                                                                                                              ('Max',
                                                                                                                                               (SELECT breed_id FROM breeds WHERE breed_name = 'Labrador Retriever'),
                                                                                                                                               (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Global Working Dogs'),
                                                                                                                                               'K9-1003', 'MALE', '2019-11-20', '2020-12-01', 'IN_SERVICE', NULL, NULL),

                                                                                                                                              ('Luna',
                                                                                                                                               (SELECT breed_id FROM breeds WHERE breed_name = 'German Shepherd'),
                                                                                                                                               (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Elite K9 Academy'),
                                                                                                                                               'K9-1004', 'FEMALE', '2015-04-12', '2016-05-20', 'RETIRED', NULL, NULL),

                                                                                                                                              ('Ghost',
                                                                                                                                               (SELECT breed_id FROM breeds WHERE breed_name = 'Belgian Malinois'),
                                                                                                                                               (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Global Working Dogs'),
                                                                                                                                               'K9-1005', 'MALE', '2018-08-30', '2019-10-10', 'LEFT', '2023-01-15', 'TRANSFERRED'),

                                                                                                                                               ('Shadow',
                                                                                                                                                (SELECT breed_id FROM breeds WHERE breed_name = 'German Shepherd'),
                                                                                                                                                (SELECT supplier_id FROM suppliers WHERE supplier_name = 'Elite K9 Academy'),
                                                                                                                                                'K9-1006', 'MALE', '2017-03-22', '2018-04-10', 'LEFT', '2022-11-05', 'KIA');

-- 5. Populate Dog Kennelling Characteristics (Many-to-Many)
INSERT INTO dog_kennelling_characteristics (dog_id, characteristic_id, notes) VALUES
                                                                                  ((SELECT dog_id FROM dogs WHERE badge_id = 'K9-1001'), (SELECT characteristic_id FROM kennelling_characteristics WHERE characteristic_name = 'Dog Aggressive'), 'Keep at end of row away from other males.'),
                                                                                  ((SELECT dog_id FROM dogs WHERE badge_id = 'K9-1001'), (SELECT characteristic_id FROM kennelling_characteristics WHERE characteristic_name = 'High Drive'), 'Needs toy rotation daily.'),
                                                                                  ((SELECT dog_id FROM dogs WHERE badge_id = 'K9-1002'), (SELECT characteristic_id FROM kennelling_characteristics WHERE characteristic_name = 'Quiet'), 'Very calm handler focus.'),
                                                                                  ((SELECT dog_id FROM dogs WHERE badge_id = 'K9-1003'), (SELECT characteristic_id FROM kennelling_characteristics WHERE characteristic_name = 'Escape Artist'), 'Ensure top latch is locked.'),
                                                                                  ((SELECT dog_id FROM dogs WHERE badge_id = 'K9-1005'), (SELECT characteristic_id FROM kennelling_characteristics WHERE characteristic_name = 'Medical Diet'), 'No treats outside of prescription kibble.');
