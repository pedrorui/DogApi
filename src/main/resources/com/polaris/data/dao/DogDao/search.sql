SELECT d.dog_id
FROM dogs AS d
    INNER JOIN breeds AS b ON d.breed_id = b.breed_id
    INNER JOIN suppliers AS s ON d.supplier_id = s.supplier_id
WHERE d.date_deleted IS NULL
  AND (:name IS NULL OR d.name ILIKE '%' || :name || '%')
  AND (:breed IS NULL OR b.breed_name ILIKE '%' || :breed || '%')
  AND (:supplier IS NULL OR s.supplier_name ILIKE '%' || :supplier || '%')
LIMIT :pageLimit OFFSET :pageOffset;