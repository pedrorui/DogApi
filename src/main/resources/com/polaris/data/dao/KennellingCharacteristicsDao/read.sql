SELECT characteristic_id,
       characteristic_name,
       description
FROM kennelling_characteristics
WHERE characteristic_id = :id
