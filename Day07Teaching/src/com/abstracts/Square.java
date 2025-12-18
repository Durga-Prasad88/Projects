package com.abstracts;

public class Square extends Shape {
    private Float side;

    public Square(Float side) {
        this.side = side;
    }

    public Float getSide() {
        return side;
    }

    public void setSide(Float side) {
        this.side = side;
    }

    @Override
    public Double calculatePerimeter() {
        return (double) (4* side);
    }
}
