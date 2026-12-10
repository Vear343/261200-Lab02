//680610801 อนุวัช ธัญใจ

public class Main {
    public static void main(String[] args){
        Book pasapatee = new Book("PasaPatee", "Somchai Saetang", 199);
        System.out.println(pasapatee.getDetails() + "\n");
        pasapatee.updatePrice(199);
        System.out.println(pasapatee.getDetails() + "\n");

        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails() + "\n");

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails() + "\n");

        hp1Book.applyDiscount(150);
        System.out.println(hp1Book.getDetails());
    }
}
