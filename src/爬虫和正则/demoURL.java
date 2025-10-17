package 爬虫和正则;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class demoURL {
    public static void main(String[] args) throws IOException {
        //把连接:https://m.sengzan.com/jiaoyu/29104.html?ivk sa=1025883i中所有的身份证号码都爬取出来。
        getPhp("https://www.jiyou.pw/t54720-1-1");
    }
    public static void getPhp(String address) throws IOException {
        URL url = new URL(address);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        String cookie = "_ga=GA1.1.481372496.1751619256; "
                + "mrH1_2132_sid=I13Zqd; "
                + "mrH1_2132_saltkey=zGbMgFSt; "
                + "mrH1_2132_auth=48d05AELcEHs9CS33UcWxz5bTL%2FJ%2BAG3BduBMFIJy%2BLCEYrTJCg3rVLKiO6e4GNvh9C9c1jg%2FhSGvfR5UiDB%2Bx0ZaQ";
        // 设置请求属性
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/117.0.0.0 Safari/537.36 Edg/117.0.2045.60");
        con.setRequestProperty("Cookie", cookie);
        con.setConnectTimeout(10000); // 10秒连接超时
        con.setReadTimeout(10000);    // 10秒读取超时
        int responseCode = con.getResponseCode();
        System.out.println("初始响应码: " + responseCode);

        // 如果是308，手动获取Location并重新请求
        if (responseCode == 308) {
            String newLocation = con.getHeaderField("Location");
            System.out.println("重定向到: " + newLocation);

            if (newLocation != null) {
                con = (HttpURLConnection) new URL(newLocation).openConnection();
                con.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/117.0.0.0 Safari/537.36 Edg/117.0.2045.60");
                con.setRequestProperty("Cookie", cookie);
                responseCode = con.getResponseCode();
                System.out.println("重定向后响应码: " + responseCode);
            }
        }

        if (responseCode == HttpURLConnection.HTTP_OK) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                String line;
                Pattern p = Pattern.compile(" .{5,100}\\.(jpg|png)");
                while ((line = br.readLine()) != null) {
                    Matcher m = p.matcher(line);
                    while (m.find()) {
                        System.out.println(m.group());
                    }
                    //System.out.println(line);
                }
            }
        } else {
            System.err.println("最终请求失败，响应码: " + responseCode);
        }

    }

}