package com.hunter.animalFarm.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MainService {

  public String hello() {
    return "Hello from my first solo deployed API!";
  }
}
