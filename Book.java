public class Book {
    private final String title;
    private final String author;
    private final String genre;
    private final int pages;
    private final String publisher;
    private final int year;

    private Book(BookBuilder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.genre = builder.genre;
        this.pages = builder.pages;
        this.publisher = builder.publisher;
        this.year = builder.year;
    }

        @Override
        public String toString() {
            return "Book{" +
                    "title='" + title + '\'' +
                    ", author='" + author + '\'' +
                    ", genre='" + genre + '\'' +
                    ", pages=" + pages +
                    ", publisher='" + publisher + '\'' +
                    ", year=" + year +
                    '}';

        }

    public static class BookBuilder {
        private String title;
        private String author;
        private String genre;
        private int pages;
        private String publisher;
        private int year;

        public BookBuilder withTitle(String title) {
            this.title = title;
            return this;
        }

        public BookBuilder withAuthor(String author) {
            this.author = author;
            return this;
        }

        public BookBuilder withGenre(String genre) {
            this.genre = genre;
            return this;
        }

        public BookBuilder withPages(int pages) {
            this.pages = pages;
            return this;
        }

        public BookBuilder withPublisher(String publisher) {
            this.publisher = publisher;
            return this;
        }

        public BookBuilder withYear(int year) {
            this.year = year;
            return this;
        }


        public Book build() {
            return new Book(this);
        }
    }
}
