package readfiles;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ReadFile {

    public ReadFile() throws Exception {

        String fileName = "benchmark.txt";
        String baseline = "This is an example line for file reading benchmark\n";
        long size = 200L * 1024 * 1024;

        try {
            long currentLine = 0;
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            while (currentLine < size) {
                writer.write(baseline);
                currentLine += baseline.getBytes().length;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Path path = Paths.get("benchmark.txt");

        IO.println("Total lines in file: " + Files.lines(Path.of("benchmark.txt")).count());

        // Java IO - Classic
        long t1_start, t1_end;
        t1_start = System.currentTimeMillis();
        BufferedReader br = new BufferedReader(new FileReader(path.toFile()));
        while (br.readLine() != null) ; // It does nothing, it just reads the file
        br.close();
        t1_end = System.currentTimeMillis();
        IO.println("Java IO - Took " + (t1_end - t1_start) + "ms");

        // Java NIO - using  FileChannel
        long t2_start, t2_end;
        t2_start = System.currentTimeMillis();
        FileChannel channel = FileChannel.open(path, StandardOpenOption.READ);
        ByteBuffer buffer = ByteBuffer.allocate(8192);
        while (channel.read(buffer) != -1) {
            buffer.flip();
            buffer.clear();
        }
        channel.close();
        t2_end = System.currentTimeMillis();
        IO.println("Java NIO FileChannel - Took " + (t2_end - t2_start) + "ms");

        // Java NIO2 - using ReadAllLines
        long t3_start, t3_end;
        t3_start = System.currentTimeMillis();
        List<String> lines = Files.readAllLines(path);
        t3_end = System.currentTimeMillis();
        IO.println("Java NIO2 ReadAllLines - Took " + (t3_end - t3_start) + "ms");

    }
}