//680610801 อนุวัช ธัญใจ

public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0){
            this.price = price;
        }
    }

    public String getDetails(){
        return "Title: " + this.title +
                "\nAuthor: " + this.author +
                "\nPrice: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
        } else {
            System.out.println("\n!!INVALID PRICE CHANGE!!\n");
        }
    }

    public void applyDiscount(double dscunt_per){
        System.out.println("DISCOUNT: " + dscunt_per + "%");
        if (dscunt_per > 0 && dscunt_per < 100){
            this.price = this.price * (1 - dscunt_per/100);
        }else{
            System.out.println("--------------------------------------------------");
            System.out.println("ERROR: DISCOUNT MUST BE BETWEEN 0 AND 100!!");
            if (dscunt_per == 100){
                System.out.println("You're not allowed to give away books for free!");
            } else if (dscunt_per == 0) {
                System.out.println("It the same price bruh!");
            }
            System.out.println("--------------------------------------------------");
        }
    }
}