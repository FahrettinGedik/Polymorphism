import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter Type(A for Adventure, C for Comedy, S for ScienceFiction, T for Turtles, or Q for Quit): ");
            String type = scanner.nextLine();
            if (type.equals("Q") || type.equals("q") || "Qq".contains(type)) {
                break;
            }
            System.out.print("Enter Movie Title: ");
            String title = scanner.nextLine();
            Movie theMovie = Movie.getMovie(type, title);
            theMovie.watchMovie();
        }


//        Movie theMovie = Movie.getMovie("Adventure", "Star Wars");
//        theMovie.watchMovie();

//        Movie.getMovie("T", "The Godfather").watchMovie();
//        System.out.println("-----");
//        Movie.getMovie("A", "Dune").watchMovie();
//        System.out.println("-----");
//
//        Movie myMovie = Movie.getMovie("C", "Simpsons");
//        myMovie.watchMovie();
//
//        Movie aMovie = new Movie("The Godfather");
//        aMovie.watchMovie();
//
//        System.out.println("-----");
//
//        Movie theMovie1 = new Adventure("Star Wars");
//        theMovie1.watchMovie();
//
//        System.out.println("-----");
//
//        Movie theMovie2 = new Comedy("Star Wars");
//        theMovie2.watchMovie();
//
//        System.out.println("-----");
//
//        Movie theMovie3 = new ScienceFiction("Star Wars");
//        theMovie3.watchMovie();
//
//        System.out.println("-----");
//
//        Movie theMovie4 = new Turtles("Star Wars");
//        theMovie4.watchMovie();
    }
}
