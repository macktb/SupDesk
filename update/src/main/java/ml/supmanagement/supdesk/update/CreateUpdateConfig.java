package ml.supmanagement.supdesk.update;

import org.update4j.Configuration;
import org.update4j.FileMetadata;

import java.io.IOException;
import java.io.Writer;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.PrivateKey;

/**
 * @author Mack_TB
 * @since 5/11/2023
 * @version 1.0.0
 */

public class CreateUpdateConfig {
    public static void main(String[] args) throws MalformedURLException {
        PrivateKey key =  null; // load a private key
        var cb = Configuration.builder()
                .baseUri("http://localhost/supdesk/app/target/")
//                .baseUri("file:///C:/wamp64/www/supdesk/")
                .basePath("${user.home}/supDesk/")
//                .signer(key)
                .property("app.name", "SupDesk")
                .property("user.location", "${user.home}/supDesk/")
                .file(FileMetadata.readFrom("app/src/main/resources/static/images/logo_sup_without.png")
                        .uri("http://localhost/supdesk/app/src/main/resources/static/images/logo_sup_without.png")
//                        .uri("file:///C:/wamp64/www/supdesk/src/main/resources/static/images/logo_sup_without.png")
                        .path("${user.location}/logo_sup.png"))
                /*.file(FileMetadata.readFrom("update/target/update-0.0.1-SNAPSHOT-shaded.jar")
                        .uri("http://localhost/supdesk/update/target/update-0.0.1-SNAPSHOT-shaded.jar")
//                        .uri("file:///C:/wamp64/www/supdesk/src/main/resources/static/images/logo_sup_without.png")
                        .path("${user.location}/update/target/update-0.0.1-SNAPSHOT-shaded.jar"))*/
               /* .file(FileMetadata.readFrom("config.xml")
                        .uri("http://localhost/supdesk/config.xml")
//                        .uri("file:///C:/wamp64/www/supdesk/src/main/resources/static/images/logo_sup_without.png")
                        .path("${user.location}/update/target/config.xml"))*/
                .files(FileMetadata.streamDirectory("app/target")
                        .peek(r -> r.classpath(r.getSource().toString().endsWith(".jar"))));

        Configuration config = cb.build();

        URL url = new URL("http://localhost/supdesk/config.xml");
        try (Writer out = Files.newBufferedWriter(Paths.get("config.xml"))) {
//        try (Writer out = new OutputStreamWriter(url.openConnection().getOutputStream(), StandardCharsets.UTF_8)) {
            config.write(out);
            System.out.println("Config created");
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
