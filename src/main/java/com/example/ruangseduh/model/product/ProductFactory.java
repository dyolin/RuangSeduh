package com.example.ruangseduh.model.product;

public class ProductFactory {

    public static Product createProduct(
            String name,
            int quantity,
            double price,
            String type,
            String description,
            byte[] image) {
        switch (type){
            case "Americano":
                return new Americano(name, quantity, price, type, description, image);
            case "Cappuccino":
                return new Cappuccino(name, quantity, price, type, description, image);
            case "Cold Brew":
                return new ColdBrew(name, quantity, price, type, description, image);
            case "Espresso":
                return new Espresso(name, quantity, price, type, description, image);
            case "Latte":
                return new Latte(name, quantity, price, type, description, image);
            case "Macchiato":
                return new Macchiato(name, quantity, price, type, description, image);
            case "Mocha":
                return new Mocha(name, quantity, price, type, description, image);
            case "Specialty":
                return new Specialty(name, quantity, price, type, description, image);
            default:
                return null;
        }
    }
}
