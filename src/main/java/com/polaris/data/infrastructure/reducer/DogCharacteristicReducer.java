package com.polaris.data.infrastructure.reducer;

import com.polaris.data.domain.Dog;
import com.polaris.data.domain.DogKennellingCharacteristic;
import org.jdbi.v3.core.result.LinkedHashMapRowReducer;
import org.jdbi.v3.core.result.RowView;

import java.util.Map;

public class DogCharacteristicReducer implements LinkedHashMapRowReducer<Integer, Dog> {
    @Override
    public void accumulate(final Map<Integer, Dog> container, final RowView rowView) {
        final Dog dog = container.computeIfAbsent(
                rowView.getColumn("dog_id", Integer.class),
                id -> rowView.getRow(Dog.class));
        if (rowView.getColumn("dog_characteristic_id", Integer.class) != null) {
            dog.addCharacteristic(rowView.getRow(DogKennellingCharacteristic.class));
        }
    }
}
