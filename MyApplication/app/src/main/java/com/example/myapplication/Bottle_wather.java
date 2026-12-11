package com.example.myapplication;

/**
 * classe que define o vazo de agua
 * */

public class Bottle_wather {
    private int meta;
    private float quantity;
    public Bottle_wather(){

    }
    public Bottle_wather(float quantity ,int  meta){
        this.quantity = quantity;
        this.meta = meta;
    }
    public float getQuantity(){return this.quantity; }
    public void setQuantity(float quantity){ this.quantity = quantity;}

    public int getMeta() {
        return meta;
    }

    public String toString(float quantity){
        if (quantity > 1000) {
            float liters ;
            String quantitystring ;
            liters = (quantity/1000);
            quantitystring =     String.valueOf(liters)+"L";

            return quantitystring;

        }else {

            float mls ;
            String quantitystring ;
            mls = (quantity);
            quantitystring =     String.valueOf(mls)+" ml";

            return quantitystring;

        }
    }
}