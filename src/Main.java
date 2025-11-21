import java.io.*;
import java.math.BigInteger;
import org.json.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter test case number (1 or 2): ");
        int test = Integer.parseInt(br.readLine());

        
        String file = (test == 1) ? "input1.json" : "input2.json";

        
        String jsonText = readFile(file);

        JSONObject obj = new JSONObject(jsonText);
        JSONObject keys = obj.getJSONObject("keys");

        int n = keys.getInt("n");
        int k = keys.getInt("k");

        BigInteger[] X = new BigInteger[k];
        BigInteger[] Y = new BigInteger[k];

        
        for (int i = 1; i <= k; i++) {
            JSONObject root = obj.getJSONObject(String.valueOf(i));

            int base = Integer.parseInt(root.getString("base"));
            String value = root.getString("value");

           
            BigInteger decoded = new BigInteger(value, base);

            X[i - 1] = BigInteger.valueOf(i); 
            Y[i - 1] = decoded;
        }

        
        BigInteger C = lagrangeConstant(X, Y, k);

        System.out.println("Constant term C = " + C);
    }

    
    private static String readFile(String filename) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null)
            sb.append(line);

        br.close();
        return sb.toString();
    }

    
    private static BigInteger lagrangeConstant(BigInteger[] X, BigInteger[] Y, int k) {
        BigInteger C = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {
            BigInteger term = Y[i];

            for (int j = 0; j < k; j++) {
                if (i != j) {
                    BigInteger num = X[j].negate();        
                    BigInteger den = X[i].subtract(X[j]);  
                    term = term.multiply(num).divide(den);
                }
            }
            C = C.add(term);
        }

        return C;
    }
}
