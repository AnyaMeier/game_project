package ee.taltech.server;

import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;
import ee.taltech.server.Packets.*;

import java.io.IOException;
import java.util.*;


public class ServerLogic {
    // Hashmap for username and connection.
    private Server server;
    private static HashMap<Integer, Connection> connections = new HashMap<>();

    private static Map<Integer, Boolean> playersReadyStatus = new HashMap<>() {{
        put(1, false);
        put(2, false);
        put(3, false);
        put(4, false);
    }};

    private static Packet5LobbyInfo lobbyInfo = new Packet5LobbyInfo();


    public static int getIdCounter() {
        if (connections.size() <= 4) {
            for (int i = 1; i < 5; i++) {
                if (!connections.containsKey(i)) {
                    return i;
                }
            }
        }
        // Not enough room exception ...
        return 0;
    }

    public ServerLogic() throws IOException {
        server = new Server(1000000, 1000000);
        RegisterPacket.register(server);
        server.start();
        server.bind(8080, 8090);


        server.addListener(new Listener() {
            // Connection is Kryonet's own data type
            public void received(Connection connection, Object object) {
                if (object instanceof Packet) {
                    if (object instanceof Packet1Connection) {
                        Packet1Connection p1 = (Packet1Connection) object;
                        System.out.println("p1 received");
                        // Give connection unique id
                        int newId = getIdCounter();
                        if (newId == 0) {
                            return;
                        }
                        Packet2ClientIdConfirmed p2 = new Packet2ClientIdConfirmed();
                        p2.id = newId;
                        connections.put(p2.id, connection);
                        server.sendToTCP(connection.getID(), p2);
                        // Send new lobby state
                        lobbyInfo.ids = new ArrayList<>(connections.keySet());
                        server.sendToAllTCP(lobbyInfo);
                    } else if (object instanceof Packet3ClientConnected) {
                        System.out.println("p3 received");
                        Packet3ClientConnected p3 = (Packet3ClientConnected) object;
                        System.out.println(p3.x + "   " + p3.y);
                        server.sendToAllExceptTCP(connection.getID(), p3);
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        connections.remove(p4.id);
                        server.sendToAllExceptTCP(connection.getID(), p4);
                        lobbyInfo.ids = new ArrayList<>(connections.keySet());
                        server.sendToAllTCP(lobbyInfo);
                    } else if (object instanceof Packet6PlayerReady) {
                        Packet6PlayerReady p6 = (Packet6PlayerReady) object;
                        playersReadyStatus.put(p6.id, p6.playerReady);
                        int numberOfReadyPlayers = getNumberOfReadyPlayers();
                        if (numberOfReadyPlayers == 4) {
                            startMatch();
                        }
                        lobbyInfo.playersReady = numberOfReadyPlayers;
                        server.sendToAllTCP(lobbyInfo);
                    } else if (object instanceof Packet9Death) {
                        Packet9Death p9 = (Packet9Death) object;
                        server.sendToAllTCP(p9);
                    } else if (object instanceof Packet10CandlePickedUp) {
                        Packet10CandlePickedUp p10 = (Packet10CandlePickedUp) object;
                        server.sendToAllTCP(p10);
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
                    playersReadyStatus.put(p4.id, false);
                    lobbyInfo.playersReady = getNumberOfReadyPlayers();
                    server.sendToAllExceptTCP(connection.getID(), p4);
                    connections.remove(p4.id);
                    lobbyInfo.ids = new ArrayList<>(connections.keySet());
                    server.sendToAllTCP(lobbyInfo);
                }
            }
        });
    }

    public void startMatch() {
        Packet11SelectedCandles p11 = new Packet11SelectedCandles();
        p11.selectedCandlesIDs = selectedCandleIDs();
        server.sendToAllTCP(p11);
        Packet7MatchStart p7 = new Packet7MatchStart();
        server.sendToAllTCP(p7);
    }

    public int getNumberOfReadyPlayers() {
        return Collections.frequency(playersReadyStatus.values(), true);
    }

    public List<Integer> selectedCandleIDs() {
        List<Integer> selectedCandles = new ArrayList<>();
        Random random = new Random();
        while (selectedCandles.size() < 8) {
            int randomID = random.nextInt(14);
            if (!selectedCandles.contains(randomID)) {
                selectedCandles.add(randomID);
            }
        }
        return selectedCandles;
    }
}