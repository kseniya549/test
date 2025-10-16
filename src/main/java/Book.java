public class Book {
    public String title;
    public int releaseYear;
    public String author;
    public int pages;

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;

    }

    public boolean isBig() {
        if (pages > 500) {
            System.out.println("Книга большая");
            return true;
        } else {
            return false;
        }
    }
    public boolean matches(String author, String title) {

        if (author.contains("word") || title.contains("word")) {

            return true;
        } else {
            return false;
        }
    }


    public int estimatePrice(int pages) {
        int price = pages * 3;
        System.out.println("Стоимость книги:" + price + "руб.");
        if (price < 250) {
            price = 250;
        }
        return price;

    }



}


