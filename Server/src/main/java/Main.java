import Packets.*;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Main {
    // Hashmap for username and connection.
    private static Map<String, Connection> clients = new HashMap<>();

    public static void main(String[] args) throws IOException {
        Server server = new Server();
        server.start();
        server.bind(54555, 54777);

        server.addListener(new Listener() {
            // Connection is Kryonet's own data type
            public void received(Connection connection, Object object) {
                if (object instanceof Packet) {
                    // Check what type of packets these are
                    if (object instanceof Packet1Connection) {
                        Packet1Connection p1 = (Packet1Connection) object;
                        // Memorises the client
                        clients.put(p1.clientName, connection);
                        Packet2ClientConnected p2 = new Packet2ClientConnected();
                        p2.clientName = p1.clientName;
                        /*
                        The getId() method is used to return the thread identifier.
                        The thread ID is a unique positive number which was generated at the time of thread creation.
                         */
                        server.sendToAllExceptTCP(connection.getID(), p2);
                    } else if (object instanceof Packet3ClientDisconnected) {
                        Packet3ClientDisconnected p3 = (Packet3ClientDisconnected) object;
                        // Removes the client from memorized clients
                        clients.remove(p3.clientName);
                        server.sendToAllExceptTCP(clients.get(p3.clientName).getID(), p3);
                    } else if (object instanceof Packet4Message) {
                        Packet4Message p4 = (Packet4Message) object;
                        server.sendToAllTCP(p4);
                    }
                }
            }

            // Is automatically called when someone disconnects
            public void disconnected(Connection connection) {
                Packet3ClientDisconnected p3 = new Packet3ClientDisconnected();
                Iterator it = clients.entrySet().iterator();
                String disconnectedClientName = "";
                // Find user who disconnected
                while (it.hasNext()) {
                    Map.Entry pairs = (Map.Entry) it.next();
                    if (pairs.getValue().equals(connection)) {
                        disconnectedClientName = (String) pairs.getKey();
                        break;
                    }
                }
                if (!disconnectedClientName.equalsIgnoreCase("")) {
                    p3.clientName = disconnectedClientName;
                    server.sendToAllExceptTCP(connection.getID(), p3);
                }
            }
        });
        //Register all the classes
        server.getKryo().register(Packet.class);
        server.getKryo().register(Packet1Connection.class);
        server.getKryo().register(Packet2ClientConnected.class);
        server.getKryo().register(Packet3ClientDisconnected.class);
        server.getKryo().register(Packet4Message.class);
    }
}