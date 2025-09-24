package com.du.carlist.mapper;


import com.du.carlist.domain.Car;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CarMapper {

    //@Select("select * from car order by id desc")
    List<Car> AllCar();


}
