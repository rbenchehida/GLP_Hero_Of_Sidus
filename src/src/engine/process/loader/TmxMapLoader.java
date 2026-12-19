package engine.process.loader;

import config.GameConfiguration;
import engine.map.Map;
import log.LoggerUtility;
import org.apache.log4j.Logger;
import org.tiledreader.*;

public class TmxMapLoader {

    private static final Logger log = LoggerUtility.getLogger(TmxMapLoader.class,"html");

    public static Map loadMap(String tmxFilePath) {
        Map myMap = new Map(config.GameConfiguration.LINE_COUNT, config.GameConfiguration.COLUMN_COUNT);
        TiledReader reader = new FileSystemTiledReader();

        try {
            TiledMap tiledMap = reader.getMap(tmxFilePath);

            for (TiledLayer layer : tiledMap.getTopLevelLayers()) {
                if (layer instanceof TiledTileLayer) {
                    TiledTileLayer tileLayer = (TiledTileLayer) layer;
                    String layerName = layer.getName();

                    boolean isCollisionLayer = layerName.equalsIgnoreCase("Collisions") || layerName.equalsIgnoreCase("tuile_collision");
                    String layerNameLow = layerName.toLowerCase();
                    boolean isTeleportLayer = layerNameLow.contains("teleport") || layerNameLow.contains("porte");

                    int layerIndex = -1;
                    if (layerNameLow.contains("tuiles_1") || layerNameLow.contains("tuiles 1")) {
                        layerIndex = 0;
                    }
                    else if (layerNameLow.contains("tuiles_2") || layerNameLow.contains("tuiles 2") || layerNameLow.contains("tree")) {
                        layerIndex = 1;
                    }
                    else if (layerNameLow.contains("tuiles_3") || layerNameLow.contains("tuiles 3") || layerNameLow.contains("top")) {
                        layerIndex = 2;
                    }
                    else if (layerNameLow.contains("tuiles_4") || layerNameLow.contains("tuiles 4")) {
                        layerIndex = 3;
                    }
                    else if (layerNameLow.contains("tuiles_5") || layerNameLow.contains("tuiles 5") ||layerNameLow.contains("top of top") ) {
                        layerIndex = 4;
                    }
                    else if (layerNameLow.contains("tuiles_6") || layerNameLow.contains("tuiles 6")) {
                        layerIndex = 5;
                    }
                    //else if (layerNameLow.contains("top of top")) {
                    //    layerIndex = 4;
                    //}
                    //else if (layerNameLow.contains("top")) {
                    //    layerIndex = 4;
                    //}
                    else if (!isCollisionLayer) {
                        layerIndex = 0;
                    }

                    for (int y = 0; y < tiledMap.getHeight() && y < GameConfiguration.LINE_COUNT; y++) {
                        for (int x = 0; x < tiledMap.getWidth() && x < GameConfiguration.COLUMN_COUNT; x++) {

                            TiledTile tile = tileLayer.getTile(x, y);

                            if (tile != null) {
                                int localId = tile.getID();
                                String tilesetName = tile.getTileset().getName();

                                int gid = 0;

                                // --- ASTUCE DU REGISTRE UNIVERSEL ULTRA-SÉCURISÉ ---
                                String tilesetNameLow = tilesetName.toLowerCase();

                                if (tilesetNameLow.contains("floordetail")) gid = localId + 2500;
                                else if (tilesetNameLow.contains("interiorfloor")) gid = localId + 10000;
                                else if (tilesetNameLow.contains("interior")) gid = localId + 15000;
                                else if (tilesetNameLow.contains("wallsimple")) gid = localId + 20000;
                                else if (tilesetNameLow.contains("tilesetelement")) gid = localId + 30000;
                                else if (tilesetNameLow.contains("elements")) gid = localId + 35000;
                                else if (tilesetNameLow.contains("floor")) gid = localId + 90000;
                                else if (tilesetNameLow.contains("villageabandoned")) gid = localId + 573;
                                else if (tilesetNameLow.contains("nature")) gid = localId + 813;
                                else if (tilesetNameLow.contains("water")) gid = localId + 1317;
                                else if (tilesetNameLow.contains("reliefdetail")) gid = localId + 70000;
                                else if (tilesetNameLow.contains("tilesetrelief")) gid = localId + 80000;
                                else if (tilesetNameLow.contains("towers")) gid = localId + 1937;
                                else if (tilesetNameLow.contains("field")) gid = localId + 2200;
                                else if (tilesetNameLow.contains("desert")) gid = localId + 50000;
                                else if (tilesetNameLow.contains("flagblue16x16")) gid = localId + 60000;
                                else if (tilesetNameLow.contains("house")) gid = localId + 40000;

                                else gid = localId + 1;

                                // --- GESTION DES ROTATIONS DE TILED ---
                                boolean flipH = tileLayer.getTileHorizontalFlip(x, y);
                                boolean flipV = tileLayer.getTileVerticalFlip(x, y);
                                boolean flipD = tileLayer.getTileDiagonalFlip(x, y);

                                // On stocke les rotations dans les bits de l'ID
                                if (flipH) gid |= 0x80000000;
                                if (flipV) gid |= 0x40000000;
                                if (flipD) gid |= 0x20000000;

                                if (isCollisionLayer) {
                                    myMap.getBlock(y, x).setCollision(true);
                                }else if (isTeleportLayer) {
                                    myMap.getBlock(y, x).setTeleport(true);
                                }else if (layerIndex != -1) {
                                    myMap.getBlock(y, x).setLayer(layerIndex, gid);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Erreur avec TiledReader : " + tmxFilePath);
            e.printStackTrace();
        }
        return myMap;
    }
}