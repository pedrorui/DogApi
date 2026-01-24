SELECT d.dog_id
FROM dogs AS d
    INNER JOIN breeds AS b ON d.breed_id = b.breed_id
    INNER JOIN suppliers AS s ON d.supplier_id = s.supplier_id
ORDER BY d.dog_id ASC
LIMIT :pageLimit OFFSET :pageOffset;