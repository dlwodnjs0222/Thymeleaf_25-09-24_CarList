package com.du.carlist.service;


import com.du.carlist.domain.Car;
import com.du.carlist.mapper.CarMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarMapper carMapper;

    public List<Car> AllCar(){
        return carMapper.AllCar();
    }
}
