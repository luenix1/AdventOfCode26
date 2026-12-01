import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class problem1 {

    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        File file = new File("p1Input.txt");


        try (Scanner scanner = new Scanner(file)){
            while (scanner.hasNextLine()) {
                int current = scanner.nextInt();
                if (!map.containsKey(current)){
                    map.put(current, 1);
                }
                else {
                    map.replace(current, map.get(current) + 1);
                }
            }
            scanner.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
        
        int max1 = Collections.max(map.values());
        int key1 = getKey(max1, map);
        map.remove(key1);

        int max2 = Collections.max(map.values());
        int key2 = getKey(max2, map);
        map.remove(key2);

        int max3 = Collections.max(map.values());
        int key3 = getKey(max3, map);
        map.remove(key3);


        System.out.println(key1*key2*key3);

        int min1 = Collections.min(map.values());
        key1 = getKey(min1, map);
        map.remove(key1);

        int min2 = Collections.min(map.values());
        key2 = getKey(min2, map);
        map.remove(key2);

        int min3 = Collections.min(map.values());
        key3 = getKey(min3, map);
        map.remove(key3);


        System.out.println(key1*key2*key3);
    }

    public static int getKey(int value, HashMap<Integer, Integer> map){
        for (HashMap.Entry<Integer, Integer> n: map.entrySet()) {
            if (n.getValue() == value) {
                return (int) n.getKey();
            }
        }
        return 182371823;
    } 
}