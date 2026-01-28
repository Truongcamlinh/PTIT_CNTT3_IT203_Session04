public class Ex02 {
    public static void main(String[] args) {
        String description = "Sach lap trinh Java co ban, Kệ: A12, phu hop cho nguoi moi hoc";

        if (description.contains("Kệ:")) {
            int start = description.indexOf("Kệ:") + 3;
            int end = description.indexOf(",", start);
            String position;
            if (end == -1) {
                position = description.substring(start).trim();
            } else {
                position = description.substring(start, end).trim();
            }
            System.out.println("Ma vi tri ke sach: " + position);

            String newDescription = description.replace("Kệ:", "Vị trí lưu trữ:");
            System.out.println(newDescription);
        } else {
            System.out.println("Khong tim thay thong tin ke sach");
        }
    }
}
