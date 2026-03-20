import java.util.*;
import java.util.regex.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();
        
        // Regex for hashtags: # followed by letters or digits
        Pattern pattern = Pattern.compile("#[a-zA-Z0-9]+");
        
        // Process each line
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            Matcher matcher = pattern.matcher(line);
            List<String> hashtags = new ArrayList<>();
            
            while (matcher.find()) {
                hashtags.add(matcher.group());
            }
            
            // Build JSON string for this line
            StringBuilder json = new StringBuilder();
            json.append("{\"hashtags\":[");
            for (int i = 0; i < hashtags.size(); i++) {
                json.append("\"").append(hashtags.get(i)).append("\"");
                if (i < hashtags.size() - 1) json.append(",");
            }
            json.append("]}");
            
            results.add(json.toString());
        }
        
        scanner.close();
        
        // Print final JSON array
        System.out.print("[");
        for (int i = 0; i < results.size(); i++) {
            System.out.print(results.get(i));
            if (i < results.size() - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}
