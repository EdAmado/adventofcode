import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class part1 {
    public static void main(String[] args) {

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        int sqrCounter = 0;
        int l = 0;
        
        try (BufferedReader reader = Files.newBufferedReader(Path.of("ex.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                map.put(l,  new ArrayList<>());

                if(line.contains("#")){
                    int k = line.indexOf("#");

                    while (k != -1) {
                        map.get(l).add(k);
                        k = line.indexOf("#", k + 1);
                    }
                };

                for (int i = 0; i < l; i++) {
                    Set<Integer> common = new HashSet<>(map.get(l));
                    common.retainAll(map.get(i));

                    if (common.size() >= 2) {
                        System.out.println(
                            "Key " + i + " and Key " + l +
                            " share at least two indexes: " + common
                        );
                        
                        for (int col : common) {
                            if (common.contains(col + (l - i))) {
                                sqrCounter++;
                            }
                        }
                    }
                }

                l++;
            }

        } catch (Exception e) {
            System.out.println("error" + e.getMessage());
            return;
        }

        System.out.println(sqrCounter);

    }
}
