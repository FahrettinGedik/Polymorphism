public class NextMain {

    public static void main(String[] args) {

        Movie movie = Movie.getMovie("A", "Jaws");
        movie.watchMovie();

        System.out.println("-----");

        Adventure jaws = (Adventure) Movie.getMovie("A", "Jaws");
        jaws.watchMovie();

        System.out.println("-----");

        Object comedy = Movie.getMovie("C", "Airplane");
        ((Movie) comedy).watchMovie();

        System.out.println("-----");

        Object comedy2 = Movie.getMovie("C", "Three Idiot");
        Comedy comedyMovie = (Comedy) comedy2;
        comedyMovie.watchComedy();

        System.out.println("-----");

        var superFather = Movie.getMovie("C", "Super Father");
        superFather.watchMovie();

        System.out.println("-----");

        var father = new Comedy( "Super Father");
        father.watchMovie();
    }
}
