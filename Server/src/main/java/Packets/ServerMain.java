package Packets;

import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


public class ServerMain {
    // Hashmap for username and connection.
    private static HashMap<Integer, Connection> connections = new HashMap<>();

    private static int idCounter = 0;
    public static int getIdCounter() {
        idCounter++;
        return idCounter;
    }

    public ServerMain() throws IOException {
        Server server;
        server = new Server(1000000, 1000000);
        Register.register(server);
        server.start();
        server.bind(54555, 54777);


        server.addListener(new Listener() {
            // Connection is Kryonet's own data type
            public void received(Connection connection, Object object) {
                if (object instanceof Packet) {
                    if (object instanceof Packet1Connection) {
                        Packet1Connection p1 = (Packet1Connection) object;
                        System.out.println("p1 received");
                        // Give connection unique id
                        Packet2ClientIdConfirmed p2 = new Packet2ClientIdConfirmed();
                        p2.id = getIdCounter();
                        connections.put(p2.id, connection);
                        server.sendToTCP(connection.getID(), p2);
                    } else if (object instanceof Packet3ClientConnected) {
                        System.out.println("p3 received");
                        Packet3ClientConnected p3 = (Packet3ClientConnected) object;
                        System.out.println(p3.x + "   " + p3.y);
                        server.sendToAllExceptTCP(connection.getID(), p3);
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        connections.remove(p4.id);
                        server.sendToAllExceptTCP(connection.getID(), p4);
                    }
                }
            }


            // Is automatically called when someone disconnects
            public void disconnected(Connection connection) {
                int disconnectedClientId = 0;
                Packet4ClientDisconnected p4 = new Packet4ClientDisconnected();
                for (Integer id : connections.keySet()) {
                    if (connections.get(id).equals(connection)) {
                        disconnectedClientId = id;
                        break;
                    }
                }
                if (disconnectedClientId != 0) {
                    p4.id = disconnectedClientId;
                    server.sendToAllExceptTCP(connection.getID(), p4);
                }
            }
        });
    }
}