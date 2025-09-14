public class Books {
    public static void main(String[] args) {
        Book book1;
        book1 = new Book.BookBuilder()
                .withTitle("All for the Game")
                .withAuthor("Nora Sakavic")
                .withGenre("Young Adult")
                .withPages(336)
                .withPublisher("Scribner")
                .withYear(2013)
                .build();
        System.out.println(book1);
    }
}

