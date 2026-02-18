package com.hunter.animalFarm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AnimalFarm {

  public static void main(String[] args) {
    SpringApplication.run(AnimalFarm.class, args);
  }

}
