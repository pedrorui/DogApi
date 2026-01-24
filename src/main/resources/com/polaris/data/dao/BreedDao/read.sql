SELECT  breed_id,
        breed_name,
        description,
        date_deleted,
        created_at,
        updated_at
FROM breeds WHERE breed_id = :id
