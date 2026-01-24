package com.polaris.data.dao;

import com.polaris.data.domain.DogKennellingCharacteristic;
import com.polaris.data.domain.filter.DogPageableCriteria;
import com.polaris.data.domain.Breed;
import com.polaris.data.domain.Dog;
import com.polaris.data.domain.Supplier;
import com.polaris.data.domain.filter.PageableCriteria;
import com.polaris.data.infrastructure.reducer.DogCharacteristicReducer;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMappers;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.customizer.BindList;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.UseRowReducer;

import java.util.List;

@RegisterConstructorMappers({
        @RegisterConstructorMapper(Dog.class),
        @RegisterConstructorMapper(Breed.class),
        @RegisterConstructorMapper(Supplier.class),
        @RegisterConstructorMapper(DogKennellingCharacteristic.class)})
public interface DogDao extends CrudDao<Integer, Dog> {
    @Override
    @SqlQuery
    @UseRowReducer(DogCharacteristicReducer.class)
    Dog read(@Bind("id") Integer id);

    @SqlQuery
    @UseRowReducer(DogCharacteristicReducer.class)
    List<Dog> readIn(@BindList("dogIds") List<Integer> dogIds);

    @SqlQuery
    List<Integer> search(@BindBean DogPageableCriteria criteria);

    @SqlQuery
    List<Integer> listIds(@BindBean PageableCriteria criteria);
}
