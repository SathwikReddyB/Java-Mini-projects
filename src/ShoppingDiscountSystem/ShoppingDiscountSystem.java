package ShoppingDiscountSystem;

import java.util.*;

class Product{
    protected String productName;
    protected double price;
    protected int quantity;

    Product(String productName, double price, int quantity){
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalAmount(){
        return price*quantity;
    }

    public void displayProduct(){
        System.out.println("Name of the Product:" + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: "+ quantity);
    }
}   

class CustomerPurchase extends Product{
    private String customerType;
    private double finalAmount;
    private double totalAmount;

    CustomerPurchase(String productName, double price, int quantity,String customerType){
        super(productName, price, quantity);
        this.customerType = customerType;
        this.totalAmount = price * quantity;
        // this.finalAmount = finalAmount;
    }

    public double getTotalAmount(){
        return totalAmount;
    }

    public void setTotalAmount(){
        this.totalAmount = totalAmount;
    }

        double regularDiscountAmount(double totalAmount){
            if(totalAmount < 1000){
                finalAmount = totalAmount * 0.05;
            }
            else if(totalAmount >= 1000){
                finalAmount = totalAmount *0.10;
            }
            return finalAmount;
        }

        double premiumDiscountAmount(double totalAmount){
            if(totalAmount < 1000){
                finalAmount = totalAmount * 0.15;
            }
            else if(totalAmount >= 1000){
                finalAmount = totalAmount *0.20;
            }
            return finalAmount;
        }

        double wholesaleDiscountAmount(double totalAmount){
            if(totalAmount < 1000){
                finalAmount = totalAmount * 0.30;
            }
            else if(totalAmount >= 1000){
                finalAmount = totalAmount *0.25;
            }
            return finalAmount;
        }

        double regularDiscount(double totalAmount){
            if(totalAmount < 1000){
                finalAmount = totalAmount * 0.95;
            }
            else if(totalAmount >= 1000){
                finalAmount = totalAmount *0.90;
            }
            return finalAmount;
        }

        double premiumDiscount(double totalAmount){
            if(totalAmount < 2000){
                finalAmount = totalAmount * 0.85;
            }
            else if(totalAmount >= 2000){
                finalAmount = totalAmount * 0.80;
            }
            return finalAmount;
        }

        double wholesaleDiscount(double totalAmount){
            if(totalAmount >= 5000){
                finalAmount = totalAmount * 0.70;
            }
            else if (totalAmount < 5000){
                finalAmount = totalAmount * 0.75;
            }
            return finalAmount;
        }
}

public class ShoppingDiscountSystem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        while(true){
            System.out.println("Enter customer type:  ");
            String customerType = sc.next();

            System.out.println("Enter product name: ");
            String productName = sc.next();

            System.out.println("Enter product price");
            double price = sc.nextDouble();

            System.out.println("Enter quantity: ");
            int quantity = sc.nextInt(); 

            CustomerPurchase cp = new CustomerPurchase(productName, price, quantity, customerType);
            cp.displayProduct();
            System.out.println("Totla amount without discount: "+ cp.getTotalAmount());

            switch(customerType){
                case "Regular":
                    System.out.println("Discount applied: " + cp.regularDiscountAmount(cp.getTotalAmount())); 
                    System.out.println("Final amount: " + cp.regularDiscount(cp.getTotalAmount()));
                    break;
                case "Premium":
                    System.out.println("Discount applied: " + cp.premiumDiscountAmount(cp.getTotalAmount())); 
                    System.out.println("Final amount: " + cp.premiumDiscount(cp.getTotalAmount()));
                    break;
                case "Wholesale":
                    System.out.println("Discount applied: " + cp.wholesaleDiscountAmount(cp.getTotalAmount())); 
                    System.out.println("Final amount: " + cp.wholesaleDiscount(cp.getTotalAmount()));
                    break;
                default:
                    System.out.println("invalid input");
            }
        }
    }
}
