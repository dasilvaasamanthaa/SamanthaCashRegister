 package com.example.samanthacashregister;

    public class PurchaseHistory {

        String productName;
        int quantity;
        double totalPrice;
        String purchaseDate;

        public PurchaseHistory(String productName, int quantity, double totalPrice, String purchaseDate) {
            this.productName = productName;
            this.quantity = quantity;
            this.totalPrice = totalPrice;
            this.purchaseDate = purchaseDate;
        } //creating a purchase history object

        public String getProductName() { //getter method for product name
            return productName;
        }

        public int getQuantity() { //getter method for product quantity
            return quantity;
        }

        public double getTotalPrice() { //getter method for the total price
            return totalPrice;
        }

        public String getPurchaseDate() { //getter method for purchase date
            return purchaseDate;
        }

        public String toString() { // converting purchase history object to a string
            return productName +
                    "\nQuantity: " + quantity +
                    "\nTotal: $" + String.format("%.2f", totalPrice);
        }
    }

