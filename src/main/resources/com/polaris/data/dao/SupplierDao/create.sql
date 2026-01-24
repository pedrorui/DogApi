INSERT INTO suppliers (supplier_name,
                       contact_person,
                       phone,
                       email,
                       address,
                       created_at)
VALUES (:name,
        :contactPerson,
        :phone,
        :email,
        :address,
        :dateCreated)