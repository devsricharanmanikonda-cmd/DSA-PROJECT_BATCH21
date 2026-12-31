import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Module1_Hashing {

    public static void main(String[] args) {
        String[] ids = {"S1", "S2", "S3", "S4", "S5"};
        String[] fingerprints = {
            "alpha", "delta", "delta", "epsilon", "delta"
        };

        if (ids.length != fingerprints.length) {
            System.out.println("Error: Each submission must have a fingerprint.");
            return;
        }

        Map<String, ArrayList<String>> seen = new HashMap<>();

        System.out.println("MINI ONLINE JUDGE");
        System.out.println("Duplicate Submission Detection");
        System.out.println("--------------------------------");

        for (int i = 0; i < ids.length; i++) {
            String fingerprint = fingerprints[i];

            if (seen.containsKey(fingerprint)) {
                ArrayList<String> previous = seen.get(fingerprint);

                for (String id : previous) {
                    System.out.println("Duplicate Found: " + id + " - " + ids[i]);
                }
            }

            seen.putIfAbsent(fingerprint, new ArrayList<>());
            seen.get(fingerprint).add(ids[i]);
        }

        System.out.println("--------------------------------");
        System.out.println("Duplicate checking completed.");
    }
}
