import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex06 {
    public static void main(String[] args) {
        String[] blackList = {"tệ", "xấu", "phản cảm"};

        String review = "Cuốn sách này nội dung rất hay nhưng phần cuối khá tệ. " +
                "Một số đoạn viết hơi xấu và cách diễn đạt có phần ngu, " +
                "tuy nhiên tổng thể vẫn đáng đọc cho sinh viên CNTT mới bắt đầu.";

        Pattern pattern = Pattern.compile("(?i)\\b(" + String.join("|", blackList) + ")\\b");
        Matcher matcher = pattern.matcher(review);

        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String stars = "*".repeat(matcher.group().length());
            matcher.appendReplacement(sb, stars);
        }
        matcher.appendTail(sb);

        if (sb.length() > 200) {
            int cutIndex = sb.substring(0, 200).lastIndexOf(" ");
            if (cutIndex == -1) cutIndex = 200;
            System.out.println(sb.substring(0, cutIndex) + "...");
        } else {
            System.out.println(sb.toString());
        }
    }
}
