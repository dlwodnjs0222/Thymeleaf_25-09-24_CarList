package com.du.carlist.controller;


import com.du.carlist.mapper.CarMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CarController {

    private final CarMapper carMapper;

    @GetMapping("/")
    public String Cars(Model model){
        model.addAttribute("cars",carMapper.AllCar());
        return "cars";
    }
}
