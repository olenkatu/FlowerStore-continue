package ucu.edu.ua.FlowerStore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.FlowerStore.flower.Flower;
import ucu.edu.ua.FlowerStore.flower.FlowerColor;
import ucu.edu.ua.FlowerStore.flower.FlowerType;

@RestController
@RequestMapping("/api")
public class FlowerController {

    @GetMapping("/flowers")
    public List<Flower> getFlowers() {
        return List.of(
                new Flower(FlowerColor.BLUE, 100, 10, FlowerType.CHAMOMILE));
    }
}