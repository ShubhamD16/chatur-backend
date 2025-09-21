package com.majestic.chatur.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/first")
    public String testMethod()
    {
        return "Heyy Guys";
    }

    @GetMapping("/first/{id}")
    public String testMethodwithData(@PathVariable("id") String id)
    {
        return "Heyy Guys"+ id;
    }


    @GetMapping("/first/params")
    public String testMethodwithParameters(@RequestParam("id") Long id)
    {
        return "Heyy Guys params"+ id;
    }






}
