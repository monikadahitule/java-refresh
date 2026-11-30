package org.example.week3;

public class CartCase extends TestCase{
    public CartCase(String name){
        super(name);
    }
    @Override
    public void execute(){
        System.out.println("Adding a product to the cart");
    }
}
