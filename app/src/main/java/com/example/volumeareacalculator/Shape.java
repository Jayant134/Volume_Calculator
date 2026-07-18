package com.example.volumeareacalculator;

public class Shape {
    int shapeImage;
    String shapeName;

    public Shape(String shapeName, int shapeImage) {
        this.shapeName = shapeName;
        this.shapeImage = shapeImage;
    }

    public int getShapeImage() {
        return shapeImage;
    }

    public String getShapeName() {
        return shapeName;
    }

    public void setShapeImage(int shapeImage) {
        this.shapeImage = shapeImage;
    }

    public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }
}
