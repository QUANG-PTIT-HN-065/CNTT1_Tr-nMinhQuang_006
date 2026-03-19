
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        List<Movie> dataMovie = new ArrayList<>();
        Movie movie = new Movie();
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("**********Quản Lý Danh Mục Phim **********");
                System.out.println("1. Hiển thị danh sách toàn bộ phim");
                System.out.println("2. thêm mới phim");
                System.out.println("3. cập nhật thông tin theo mã phim");
                System.out.println("4. xoá phim theo tên");
                System.out.println("5. tìm kiếm phim theo tên ");
                System.out.println("6. lọc danh sách phim tinh hành (lượt xem => 10.000");
                System.out.println("7. Sắp xếp danh sách phim giảm dần theo lượt xem");
                System.out.println("8. thoát");
                System.out.print("lựa chọn của bạn: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1 -> {
                        for (int i = 0; i < dataMovie.size(); i++) {
                            System.out.println(dataMovie.get(i));
                        }
                        break;
                    }
                    case 2 -> {
                        Movie newMovie = movie.inputData();
                        dataMovie.add(newMovie);
                        choice = 0;
                        break;
                    }
                    case 3 -> {
                        break;
                    }
                    case 4 -> {
                        break;
                    }
                    case 5 -> {
                        break;
                    }
                    case 6 -> {
                        break;
                    }
                    case 7 -> {
                        break;
                    }
                    case 8 -> {
                        System.out.print("Thoát chương trình");
                        return;
                    }
                    default ->
                        System.out.println("Lựa chọn không hợp lệ! . vui lòng nhập lại");
                }

            } while (choice < 1 || choice > 8);
        }
    }
}
