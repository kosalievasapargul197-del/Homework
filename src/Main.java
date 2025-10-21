//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Book book1 = new Book(1,"Война и Мир", 1000,"Роман",java.time.LocalDate.of(1863, 2,1 ));
        Book book2 = new Book(2,"Маленький принц", 500,"Сказка",java.time.LocalDate.of(1942, 8,17 ));
        Book book3 = new Book(3,"Гарри Поттер", 1500,"Фантастика",java.time.LocalDate.of(1997, 7,13 ));
        Book book4 = new Book(4,"Преступление и Наказание", 2000,"Роман",java.time.LocalDate.of(1865, 5,23 ));
        Book book5 = new Book(5,"Мастер и Маргарита", 1900,"Роман",java.time.LocalDate.of(1928, 9,30 ));

        Library library1 = new Library(1,"Библиотека для подросков", "Токтогулова 12", new Book[] {book1,book3});
        Library library2 = new Library(2,"Библиотека для детей", "Байтик Баатыра 1/2", new Book[] {book2,book3});
        Library library3 = new Library(3,"Библиотека для взрослых", "Боконбаева 6/1", new Book[] {book4,book5});

        Library[] libraries = {library1,library2,library3};

        LibraryManeger maneger = new LibraryManeger(libraries);
        Book[] booksInLibrary1 = maneger.getBooksByLibrary(2);
        if(booksInLibrary1 != null){
            for(Book book : booksInLibrary1){
                book.getBookInfo();
            }
        }else {
            System.out.println("Библиотека не найдена");
        }
    }
}