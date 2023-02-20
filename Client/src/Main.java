import com.esotericsoftware.kryonet.Client;

import javax.swing.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        client.start();
        try {
            client.connect(5000, "127.0.0.1", 54555, 54777);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Server is not started. Can not connect.");
        }
    }
}
