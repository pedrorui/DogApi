UPDATE suppliers SET supplier_name = :name,
                     contact_person = :contactPerson,
                     phone = :phone,
                     email = :email,
                     address = :adddress,
                     updated_at = :dateUpdated
WHERE supplier_id = :id
