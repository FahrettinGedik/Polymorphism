public class Movie {

    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public void watchMovie() {
        String instanceType = this.getClass().getSimpleName();
        System.out.println(title + " is a " + instanceType + " film");
    }

    public static Movie getMovie(String type, String title) {
        return switch (type.toUpperCase().charAt(0)) {
            case 'A' -> new Adventure(title);
            case 'C' -> new Comedy(title);
            case 'S' -> new ScienceFiction(title);
            case 'T' -> new Turtles(title);
            case 'D' -> new Documentary(title);
            default -> new Movie(title);
        };
    }
}

class Adventure extends Movie {

    public Adventure(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        // System.out.println("Adventure movie");
        System.out.printf(".. %s%n".repeat(3),
                "Pleasant Scene",
                "Scary Music",
                "Something Bad Happens");
        System.out.println("Adventure movie ends");
    }

    public void watchAdventure() {
        System.out.println("Watching Adventure");
    }
}

class Comedy extends Movie {

    public Comedy(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        // System.out.println("Comedy movie");
        System.out.printf(".. %s%n".repeat(3),
                "Something funny happens",
                "Something even funnier happens",
                "Happy Ending");
        System.out.println("Comedy movie ends");
    }

    public void watchComedy() {
        System.out.println("Watching Comedy");
    }
}

class ScienceFiction extends Movie {

    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        // System.out.println("Science Fiction movie");
        System.out.printf(".. %s%n".repeat(3),
                "Bad Aliens do Bad Stuff",
                "Space Guys Chase Aliens",
                "Planet Blows Up");
        System.out.println("Science movie ends");
    }

    public void watchScienceFiction() {
        System.out.println("Watching Science Fiction");
    }
}

class Turtles extends Movie {

    public Turtles(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        // System.out.println("Turtles movie");
        System.out.printf("... %s%n".repeat(4),
                "Turtles are coming",
                "Turtles are going",
                "Where are the turtles",
                "Turtles are not dead");
    }

    public void watchTurtles() {
        System.out.println("Watching Turtles");
    }
}

class Documentary extends Movie {

    public Documentary(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        // System.out.println("Documentary movie");
        System.out.printf(".. %s%n".repeat(3),
                "Documentary",
                "History of the World   ",
                "Learn something new");
        System.out.println("Documentary ends");
    }

    public void watchDocumentary() {
        System.out.println("Watching Documentary");
    }
}
