package ml.supmanagement.desktopapp.config;

import org.update4j.Configuration;
import org.update4j.FileMetadata;
import org.update4j.Update;
import org.update4j.UpdateContext;
import org.update4j.service.UpdateHandler;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.PrivateKey;


public class UpdateConfig implements UpdateHandler {
    /*public UpdateConfig() throws IOException {
        PrivateKey key =  null; // load a private key
        var cb = Configuration.builder()
                .baseUri("https://example.com/")
                .basePath("${user.home}/supDesk/")
//                .signer(key)
                .property("app.name", "SupDesk")
                .property("user.location", "${user.home}/supDesk/")
                .files(FileMetadata.streamDirectory("target")
                                    .peek(r -> r.classpath(r.getSource().toString().endsWith(".jar"))))
                .file(FileMetadata.readFrom("logo_sup.png")
                                    .uri("https://example.com/static/images/logo_sup_without.png")
                                    .path("${user.location}/logo_sup.png"));

        Configuration config = cb.build();
        Path temp = Paths.get("update");
        if (Update.containsUpdate(temp)) {
            Update.finalizeUpdate(temp);
        }
        new Thread(() -> config.launch()).start();
        if (config.requiresUpdate()) {
            config.updateTemp(temp);
        }

    }*/
}
