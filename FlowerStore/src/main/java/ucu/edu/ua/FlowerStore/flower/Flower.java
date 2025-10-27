package ucu.edu.ua.FlowerStore.flower;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flower {
    private FlowerColor color;
    private double sepalLength;
    private double price;
    private FlowerType flowertype;

    public Flower(Flower other) {
        this.color = other.color;
        this.sepalLength = other.sepalLength;
        this.price = other.price;
        this.flowertype = other.flowertype;
    }

    public String getColor() {
        return color == null ? null : color.getCode();
    }

    public static class Color {

        public Color() {
        }
    }

}
