import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {
        try (FileInputStream fis = new FileInputStream("input.txt");
             FileChannel channel = fis.getChannel()) {

            ByteBuffer buffer = ByteBuffer.allocate(100);

            while (channel.read(buffer) != -1) {
                buffer.flip();
                byte[] bytes = new byte[buffer.remaining()];
                buffer.get(bytes);
                String text = new String(bytes, StandardCharsets.UTF_8);
                System.out.print(text);
                buffer.clear();
            }
        }
        try (FileInputStream fis = new FileInputStream("source.bin");
             FileOutputStream fos = new FileOutputStream("copy.bin");
             FileChannel source = fis.getChannel();
             FileChannel dest = fos.getChannel()) {

            ByteBuffer buffer = ByteBuffer.allocate(1024);

            int bytesRead;
            while ((bytesRead = source.read(buffer)) != -1) {
                buffer.flip();
                dest.write(buffer);
                buffer.clear();
            }
        }
    }
}
