SELECT supplier_id,
       supplier_name,
       contact_person,
       phone,
       email,
       address,
       date_deleted,
       created_at,
       updated_at
FROM suppliers
WHERE supplier_id = :id
