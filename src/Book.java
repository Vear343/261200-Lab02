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
}