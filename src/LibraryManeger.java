public class LibraryManeger {
    Library[] libraries;

    public LibraryManeger(Library[] libraries){
        this.libraries = libraries;
    }

    public Book[] getBooksByLibrary(int libraryId){
        for(Library library : libraries){
            if(library.id == libraryId){
                return library.books;
            }
        }
        return null;
    }
}
