import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // Parse JSON file to get roots and base
        JSONParser parser = new JSONParser();
        JSONObject jsonObj = (JSONObject) parser.parse(new FileReader("input.json"));
        
        JSONObject keys = (JSONObject) jsonObj.get("keys");
        int n = ((Long) keys.get("n")).intValue();
        int k = ((Long) keys.get("k")).intValue();

        List<Integer> roots = new ArrayList<>();

        // Extract and convert roots from JSON
        for (int i = 1; i <= n; i++) {
            JSONObject rootObj = (JSONObject) jsonObj.get(String.valueOf(i));
            if (rootObj != null) {
                String baseStr = String.valueOf(rootObj.get("base"));
                String valStr = String.valueOf(rootObj.get("value"));

                // Convert to decimal integer
                int decimalRoot = Integer.parseInt(valStr, Integer.parseInt(baseStr));
                roots.add(decimalRoot);
            }
        }

        // Use first k roots to build polynomial
        if (roots.size() < k) {
            System.out.println("Not enough roots in the input.");
            return;
        }
        List<Integer> selectedRoots = roots.subList(0, k);

        // Build polynomial coefficients
        int[] coeffs = {1};
        for (int root : selectedRoots) {
            coeffs = multiplyPolynomialByRoot(coeffs, root);
        }

        System.out.print("Polynomial coefficients: [");
        for (int i = 0; i < coeffs.length; i++) {
            System.out.print(coeffs[i]);
            if (i != coeffs.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    // Multiplies current polynomial by (x - root)
    static int[] multiplyPolynomialByRoot(int[] coeffs, int root) {
        int deg = coeffs.length;
        int[] newCoeffs = new int[deg + 1];
        for (int i = 0; i < deg; i++) {
            newCoeffs[i] += -root * coeffs[i];
            newCoeffs[i + 1] += coeffs[i];
        }
        return newCoeffs;
    }
}