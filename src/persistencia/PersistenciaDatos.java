package persistencia;

import cine.modelo.Cine;
import java.io.*;

public class PersistenciaDatos {
    private static final String ARCHIVO = "cine.ser";

    public static void guardar(Cine cine) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            out.writeObject(cine);
        }
    }

    public static Cine cargar() throws IOException, ClassNotFoundException {
        File f = new File(ARCHIVO);
        if (!f.exists()) return null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (Cine) in.readObject();
        }
    }
}
