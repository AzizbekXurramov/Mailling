package v_5_base64;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

public class Base64Main {
    public static void main(String[] args) throws IOException {
        //simple();
        Base64.Encoder urlEncoder = Base64.getUrlEncoder();
        Base64.Decoder urlDecoder = Base64.getUrlDecoder();

    }

    private static void simple() throws IOException {
        Base64.Encoder encoder = Base64.getEncoder();
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] encode = encoder.encode("hello".getBytes());
        System.out.println(new String(encode));
        System.out.println(new String(decoder.decode(encode)));

        /*byte[] bytes = Files.readAllBytes(Path.of("src/v_5_base64/bir.mp3"));
        Files.writeString(Path.of("src/v_5_base64/bir.txt"),encoder.encodeToString(bytes));*/

        //Endi usha qolgan txt fayldan originalini yaratib olishimiz kerak

        String data = Files.readString(Path.of("src/v_5_base64/bir.txt"));
        Files.write(Path.of("src/v_5_base64/bir.mp3"), decoder.decode(data));
    }
}
