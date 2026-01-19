package storage;

import java.io.*;

public class FileStorage {

    private static final String FILE = "data/progress.csv";

    public static void save(int steps, double distance, double calories) {
        try {
            new File("data").mkdir();
            FileWriter fw = new FileWriter(FILE, true);
            fw.write(System.currentTimeMillis() + "," + steps + "," + distance + "," + calories + "\n");
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int[] loadSteps() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            return br.lines()
                     .map(l -> l.split(",")[1])
                     .mapToInt(Integer::parseInt)
                     .toArray();
        } catch (Exception e) {
            return new int[]{};
        }
    }
}
