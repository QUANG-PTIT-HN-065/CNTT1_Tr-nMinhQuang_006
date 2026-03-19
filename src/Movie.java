import java.util.Scanner;

public class Movie {

    String id;
    String movieName;
    int duration;
    int views;
    public Movie(String id, String movieName, int duration, int views) {
        this.id = id;
        this.movieName = movieName;
        this.duration = duration;
        this.views = views;
    }

    Movie() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Movie inputData() {
        String id;
        String movieName;
        int duration;
        int views = 0;
        Movie movie = new Movie();
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Nhập vào Id: ");
            id = sc.nextLine();
            System.out.print("Nhập vào tên phim: ");
            movieName = sc.nextLine();
            System.out.print("Nhập vào tên thời lượng phim: ");
            do {
                duration = sc.nextInt();
                if (duration <= 1) {
                    System.out.print("lượng phim phải lớn hơn 0: ");
                }
            } while (duration <= 0);
            System.out.print("Nhập vào lượng views: ");
            do {
                duration = sc.nextInt();
                if (duration <= 1) {
                    System.out.print("views phải lớn hơn 0: ");
                }
            } while (duration <= 0);
        }
        movie.id = id;
        movie.duration = duration;
        movie.views = views;
        movie.movieName = movieName;

        return movie;
    }

    public void displayData(int duration, String id, String movieName, int views) {
        System.out.print("-----------------------------------");
        System.out.print("ID: " + id);
        System.out.print("Tên Phim: " + movieName);
        System.out.print("Thời Lượng: " + duration);
        System.out.println("Lượt Xem: " + views);
        System.out.print("-----------------------------------");
    }
}
