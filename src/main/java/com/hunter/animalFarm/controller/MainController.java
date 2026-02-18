package com.hunter.animalFarm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hunter.animalFarm.service.MainService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MainController {
  private final MainService mainService;

  @GetMapping("/hello")
  public String hello() {
    return mainService.hello();
  }
}
