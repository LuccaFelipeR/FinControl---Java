package repository;

import java.io.File;

public class ArquivoUtil {
    public static void criarPastaDados() {
        File pasta = new File("dados");

        if (!pasta.exists()) {
            pasta.mkdirs();
        }
    }
}
