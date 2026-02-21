import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import org.json.JSONObject;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Program Started");

        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        System.out.println("File Read Successfully");

        JSONObject obj = new JSONObject(content);

        int k = obj.getJSONObject("keys").getInt("k");
        System.out.println("Value of k = " + k);

        ArrayList<BigInteger> xValues = new ArrayList<>();
        ArrayList<BigInteger> yValues = new ArrayList<>();

        for (int i = 1; i <= k; i++) {

            JSONObject point = obj.getJSONObject(String.valueOf(i));

            // 🔥 FIX HERE
            int base = Integer.parseInt(point.get("base").toString().trim());
            String value = point.get("value").toString().trim();

            BigInteger x = BigInteger.valueOf(i);
            BigInteger y = new BigInteger(value, base);

            xValues.add(x);
            yValues.add(y);

            System.out.println("Point " + i + ": x=" + x + " y=" + y);
        }

        System.out.println("Program Finished Successfully");
    }
}