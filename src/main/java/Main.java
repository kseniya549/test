public class Main {

    public static void main(String[] args) {
        Book book = new Book("Онегин",1823, "А.С.Пушкин", 250);

        System.out.println(book.isBig());

        System.out.println(book.matches(book.author, book.title));

        System.out.println(book.estimatePrice(book.pages));

    }
}