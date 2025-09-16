package com.deepika.Inheritance;

public class BoxWeight extends Box{
    double weight;

    public BoxWeight(double weight) {
        this.weight=weight;
    }

    public BoxWeight(double l, double h , double w, double weight) {
        super(l,h,w);
        this.weight = weight;


    }
    public BoxWeight(BoxWeight old){
        super(old);
        weight=old.weight;
    }


    public BoxWeight() {
        this.weight=-1;
    }

    public BoxWeight(double side, double weight) {
        super(side);
        this.weight=weight;
    }
}
