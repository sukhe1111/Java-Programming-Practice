package as6;
import java.io.*;
import java.util.ArrayList;

public class Reverse {
    public static void main(String[] args) throws IOException {
        ArrayList<String> lines = new ArrayList<>();

        FileInputStream fis = new FileInputStream("input.txt");
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br = new BufferedReader(isr);

        String data;
        while ((data = br.readLine()) != null) {
            lines.add(data);
        }

        br.close();
        isr.close();
        fis.close();

        FileOutputStream fos = new FileOutputStream("output.txt");
        OutputStreamWriter osw = new OutputStreamWriter(fos);
        BufferedWriter bw = new BufferedWriter(osw);

        for (int i = lines.size() - 1; i >= 0; i--) {
            bw.write(lines.get(i));
            if (i != 0) {
                bw.newLine();
            }
        }

        bw.flush();
        bw.close();
        osw.close();
        fos.close();
    }
}