package Network;

import Network.Packets.*;
import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;

import java.awt.Dimension;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;


public class Main implements ActionListener {

    private final JFrame frame = new JFrame("Chat Client");
    private final JTextArea textArea = new JTextArea();
    private final JTextField textField = new JTextField(25);
    private final JButton sendButton = new JButton("Send");
    private final Client client;

    private String username;

    public Main() {
        // Create client instance
        client = new Client();
        client.start();

        try {
            client.connect(5000, "127.0.0.1", 54555, 54777);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Can not connect to server!");
            return;
        }

        //Register all the classes
        client.getKryo().register(Packet.class);
        client.getKryo().register(Packet1Connection.class);
        client.getKryo().register(Packet2ClientConnected.class);
        client.getKryo().register(Packet3ClientDisconnected.class);
        client.getKryo().register(Packet4Message.class);


        client.addListener(new Listener() {
            public void received(Connection connection, Object object) {
                if (object instanceof Packet) {
                    if (object instanceof Packet2ClientConnected) {
                        Packet2ClientConnected p2 = (Packet2ClientConnected) object;
                        textArea.append(p2.clientName + " client connected.\n");
                    } else if (object instanceof Packet3ClientDisconnected) {
                        Packet3ClientDisconnected p3 = (Packet3ClientDisconnected) object;
                        textArea.append(p3.clientName + " client disconnected.\n");
                    } else if (object instanceof Packet4Message) {
                        Packet4Message p4 = (Packet4Message) object;
                        textArea.append(p4.clientName + ": " + p4.message + "\n");
                    }
                }
            }
        });


        username = JOptionPane.showInputDialog("Please enter you username!");
        Packet1Connection p1 = new Packet1Connection();
        p1.clientName = username;
        client.sendTCP(p1);


        // UI copy-pasta
        frame.setSize(450, 375);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Panel p = new Panel();

        sendButton.addActionListener(this);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane areaScrollPane = new JScrollPane(textArea);
        areaScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        areaScrollPane.setPreferredSize(new Dimension(430, 275));

        p.add(areaScrollPane);
        p.add(textField);
        p.add(sendButton);

        frame.add(p);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }

    @Override
    public void actionPerformed(ActionEvent arg0) {
        String message = textField.getText();
        if (!message.equalsIgnoreCase("")) {
            Packet4Message p4 = new Packet4Message();
            p4.clientName = username;
            p4.message = message;
            client.sendTCP(p4);
            textField.setText("");
        }
    }

}