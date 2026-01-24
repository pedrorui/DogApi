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
    d.date_deleted
FROM dogs AS d
    INNER JOIN breeds AS b ON d.breed_id = b.breed_id
    INNER JOIN suppliers AS s ON d.supplier_id = s.supplier_id
ORDER BY d.dog_id ASC
LIMIT :pageLimit OFFSET :pageOffset;