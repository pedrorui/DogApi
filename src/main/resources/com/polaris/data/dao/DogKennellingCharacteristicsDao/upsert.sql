INSERT INTO dog_kennelling_characteristics (
    dog_id,
    characteristic_id,
    notes)
 VALUES(
    :dogId,
    :characteristicId,
    :notes)
-- ON CONFLICT (dog_id, characteristic_id)
-- DO UPDATE SET notes = :notes