UPDATE kennelling_characteristics SET characteristic_name = :name,
                  description = :description,
                  updated_at = : dateUpdated
WHERE characteristic_id = :id