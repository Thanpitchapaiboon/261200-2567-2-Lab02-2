public class Book {
    String title;
    String author;
    double price;

    public Book(){
        this("Unknown", "Unknown",0.0);
//        this.title = "Unknown";
//        this.author = "Unknown";
//        this.price = 0.0;

    }
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price ;

        // TODO: Complete the rest of this constructor.
    }
    void displayDetails(){
        System.out.println("title: " + title);
        System.out.println("author: " + author);
        System.out.println("price: " + price);
    }
    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }
    public void applyDiscount(double discountPercentage){
        if(discountPercentage > 0.00 && discountPercentage < 100.00 ){
            double x = price*((100-discountPercentage)/100);
            this.updatePrice(x);
            System.out.println( discountPercentage );
            System.out.println("price: " + price);
        }
        else{
            System.out.println("Error");

        }

    }
}
