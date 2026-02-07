import java.net.*;
import java.io.*;

public class CurrencyConverter {
    public static void main(String[] args) throws Exception {

        String base = "USD";
        String target = "INR";
        double amount = 1;

        URL url = new URL("https://api.exchangerate-api.com/v4/latest/" + base);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String response = "", line;
        while ((line = in.readLine()) != null) {
            response += line;
        }
        in.close();

        String key = "\"" + target + "\":";
        int start = response.indexOf(key) + key.length();
        int end = response.indexOf(",", start);

        double rate = Double.parseDouble(response.substring(start, end));
        double converted = amount * rate;

        System.out.println(amount + " " + base + " = " + converted + " " + target);
    }
}
