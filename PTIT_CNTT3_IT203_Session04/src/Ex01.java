import java.util.Scanner;

public class Ex01 {
    public static String capitalizeEachWord(String input) {
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(
                        word.substring(0, 1).toUpperCase()
                                + word.substring(1).toLowerCase()
                ).append(" ");
            }
        }
        return result.toString().trim();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên sách: ");
        String bookName = sc.nextLine();

        System.out.print("Nhập tên tác giả: ");
        String author = sc.nextLine();
        bookName = bookName.trim().replaceAll("\\s+", " ");
        author = author.trim().replaceAll("\\s+", " ");
        bookName = bookName.toUpperCase();
        author = capitalizeEachWord(author);
        String output = bookName + " - Tác giả: " + author;
        System.out.println("\nKết quả:");
        System.out.println(output);
    }
}
