package helper;

import network.NetworkMain;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import objects.client_player.ClientMurderer;
import objects.client_player.ClientSurvivor;
import screens.GameScreen;
import com.badlogic.gdx.physics.box2d.Shape;

import java.util.Map;

import static helper.Constants.PPM;

public class TiledMapHelper {
    private TiledMap tiledMap;
    private GameScreen gameScreen;

    private NetworkMain clientNetwork;
    // Predefined id's with corresponding user body rectangle names
    Map<Integer, String> clientIdsAndBodyNames = Map.of(1, "Player 1",
            2, "Player 2",
            3, "Player 3",
            4, "Murderer");

    public TiledMapHelper(GameScreen gameScreen, NetworkMain clientNetwork) {
        this.gameScreen = gameScreen;

        this.clientNetwork = clientNetwork;
    }

    public OrthogonalTiledMapRenderer setupMap() {
        tiledMap = new TmxMapLoader().load("Maps/final_rooms_map.tmx");
        parseMapObjects(tiledMap.getLayers().get("Objects layer").getObjects());
        parseMapObjects(tiledMap.getLayers().get("Player layer").getObjects());
        return new OrthogonalTiledMapRenderer(tiledMap);
    }

    private void parseMapObjects(MapObjects mapObjects) {
        String playerBodyName = findPlayerBodyName();

        for (MapObject mapObject : mapObjects) {

            if (mapObject instanceof PolygonMapObject) {
                createStaticBody((PolygonMapObject) mapObject);
            }
            if (mapObject instanceof RectangleMapObject) {
                Rectangle rectangle = ((RectangleMapObject) mapObject).getRectangle();
                String rectangleName = mapObject.getName();

                if (rectangleName.equals(findPlayerBodyName())) {
                    Body body = BodyHelperService.createBody(
                            rectangle.getX() + rectangle.getWidth() / 2,
                            rectangle.getY() + rectangle.getHeight() / 2,
                            rectangle.getWidth(),
                            rectangle.getHeight(),
                            false,
                            gameScreen.getWorld());
                    if (playerBodyName.equals("Murderer")) {
                        gameScreen.setPlayer(new ClientMurderer(rectangle.getWidth(), rectangle.getHeight(), body, clientNetwork));
                    } else {
                        gameScreen.setPlayer(new ClientSurvivor(rectangle.getWidth(), rectangle.getHeight(), body, clientNetwork));
                    }
                }
            }
        }
    }

    private void createStaticBody(PolygonMapObject polygonMapObject) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.StaticBody;
        Body body = gameScreen.getWorld().createBody(bodyDef);
        Shape shape = createPolygonShape(polygonMapObject);
        body.createFixture(shape, 1000);
        shape.dispose();
    }

    private Shape createPolygonShape(PolygonMapObject polygonMapObject) {
        float[] vertices = polygonMapObject.getPolygon().getTransformedVertices();
        Vector2[] worldVertices = new Vector2[vertices.length / 2];

        for (int i = 0; i < vertices.length / 2; i++) {
            Vector2 current = new Vector2(vertices[i * 2] / PPM, vertices[i * 2 + 1] / PPM);
            worldVertices[i] = current;
        }

        PolygonShape shape = new PolygonShape();
        shape.set(worldVertices);
        return shape;
    }

    private String findPlayerBodyName() {
        if (clientIdsAndBodyNames.containsKey(clientNetwork.getClientId())) {
            return clientIdsAndBodyNames.get(clientNetwork.getClientId());
        }
        return "";
    }
}
