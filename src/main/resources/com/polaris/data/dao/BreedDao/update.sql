UPDATE breeds SET breed_name = :name,
                  description = :description,
                  updated_at = : dateUpdated
WHERE breed_id = :id