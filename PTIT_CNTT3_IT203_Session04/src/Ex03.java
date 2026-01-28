import java.time.LocalDateTime;

public class Ex03 {
    public static void main(String[] args) {

        String[] transaction = {
                "BK001-20/01",
                "BK002-20/01",
                "BK003-20/01",
                "BK004-20/01",
                "BK005-20/01"
        };

        long start1 = System.currentTimeMillis();
        String report1 = "Thoi gian lap bao cao: " + LocalDateTime.now() + "\n";
        for (int i = 0; i < transaction.length; i++) {
            report1 = report1 + transaction[i] + "\n";
        }
        long end1 = System.currentTimeMillis();

        long start2 = System.currentTimeMillis();
        StringBuilder report2 = new StringBuilder();
        report2.append("Thoi gian lap bao cao: ").append(LocalDateTime.now()).append("\n");
        for (int i = 0; i < transaction.length; i++) {
            report2.append(transaction[i]).append("\n");
        }
        long end2 = System.currentTimeMillis();

        System.out.println(report1);
        System.out.println("Thoi gian dung String: " + (end1 - start1));

        System.out.println(report2.toString());
        System.out.println("Thoi gian dung StringBuilder: " + (end2 - start2));
    }
}
