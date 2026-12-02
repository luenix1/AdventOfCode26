import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class problem2 {

    public static void main (String[] args) {
        String waypoints = "roygbv";

        int index = 0;
        int count = 0;

        File f = new File("p2Input.txt");
        String path = "";

        try (Scanner scanner = new Scanner(f)){
           path = scanner.nextLine();
            // String path = "roygbv";
            
            for(int i = 0; i < path.length(); i++) {
                int newIndex = waypoints.indexOf(path.substring(i, i+1));

                if (index >= newIndex) {
                    int step = 6 - (index - newIndex);
                    // System.out.println(step);
                    count += (step);
                }
                else {
                    int step = newIndex - index;
                    // System.out.println(step);
                    count += (step);

                }
                
                index = newIndex;
            }

            System.out.println(count);

        }
        catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
        
        HashMap<Integer, String> map = new HashMap<Integer, String>();

        index = 0;

        String newOrder = "";
        int newIndex = 1;

        count = 0;

        int length = path.length();
        System.out.println(length);

        for(int i = 0; i < 1086; i++) {
            
            for(int j = 0; j < waypoints.length(); j++) {
                String target = waypoints.substring(j, j+1);
                if (!path.contains(target)){
                    continue;
                }
                // System.out.println(target);

                newIndex = waypoints.indexOf(target);

                // System.out.println("index: " + index);
                // System.out.println("newindex: " + newIndex);

                if (index >= newIndex) {
                    int step = 6 - (index - newIndex);
                    // System.out.println(step);
                    map.put(step, target);
                }
                else {
                    int step = newIndex - index;
                    // System.out.println(step);
                    map.put(step,target);
                }
            }
            // System.out.println(map.keySet());
            // System.out.println(map.values());
            int n = Collections.max(map.keySet());
            count += n;

            String maxStep = map.get(n);

            newOrder += maxStep;
            path = path.replaceFirst(maxStep, "");
            map.clear();
            index = waypoints.indexOf(maxStep);
        }
        System.out.println(count);
        System.out.println(newOrder);
        // System.out.println("ahsd: " + path);

    }

    

    
    
}
