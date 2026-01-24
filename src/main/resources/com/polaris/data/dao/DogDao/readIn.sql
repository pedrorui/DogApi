SELECT
    d.dog_id,
    d.name,
    d.breed_id,
    b.breed_name,
    d.supplier_id,
    s.supplier_name,
    d.badge_id,
    d.gender,
    d.birth_date,
    d.date_acquired,
    d.current_status,
    d.leaving_date,
    d.leaving_reason,
    d.date_deleted,
    dc.dog_characteristic_id,
    c.characteristic_id,
    c.characteristic_name,
    dc.notes
FROM dogs AS d
    INNER JOIN breeds AS b ON d.breed_id = b.breed_id
    INNER JOIN suppliers AS s ON d.supplier_id = s.supplier_id
    LEFT JOIN dog_kennelling_characteristics AS dc ON dc.dog_id = d.dog_id
    LEFT JOIN kennelling_characteristics AS c ON c.characteristic_id = dc.characteristic_id
WHERE d.dog_id IN (<dogIds>)