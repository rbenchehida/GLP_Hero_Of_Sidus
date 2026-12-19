package gui.render;

import config.GameConfiguration;
import engine.map.Block;
import engine.map.Map;
import log.LoggerUtility;
import org.apache.log4j.Logger;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;

public class MapRenderer {

    private Image[] tiles;

    private static final Logger log = LoggerUtility.getLogger(MapRenderer.class,"html");

    public MapRenderer() {
        tiles = new Image[100000];

        loadTileset("src/ressources/map/TilesetFloor.png", 90000);
        loadTileset("src/ressources/map/TilesetVillageAbandoned.png", 573);
        loadTileset("src/ressources/map/TilesetNature.png", 813);
        loadTileset("src/ressources/map/TilesetWater.png", 1317);
        loadTileset("src/ressources/map/TilesetTowers.png", 1937);
        loadTileset("src/ressources/map/TilesetField.png", 2200);
        loadTileset("src/ressources/map/TilesetFloorDetail.png", 2500);
        loadTileset("src/ressources/map/TilesetInteriorFloor.png", 10000);
        loadTileset("src/ressources/map/TilesetInterior.png", 15000);
        loadTileset("src/ressources/map/TilesetWallSimple.png", 20000);
        loadTileset("src/ressources/map/TilesetElement.png", 30000);
        loadTileset("src/ressources/map/Elements.png", 35000);
        loadTileset("src/ressources/map/TilesetHouse.png", 40000);
        loadTileset("src/ressources/map/TilesetDesert.png", 50000);
        loadTileset("src/ressources/map/FlagBlue16x16.png", 60000);
        loadTileset("src/ressources/map/TilesetReliefDetail.png", 70000);
        loadTileset("src/ressources/map/TilesetRelief.png", 80000);
    }

    private void loadTileset(String path, int internalOffset) {
        try {
            BufferedImage sheet = ImageIO.read(new File(path));
            if (sheet == null) return;

            int size = 16;
            int columns = sheet.getWidth() / size;
            int rows = sheet.getHeight() / size;
            int tileId = internalOffset;

            for (int y = 0; y < rows; y++) {
                for (int x = 0; x < columns; x++) {
                    if (tileId >= tiles.length) break;
                    tiles[tileId] = sheet.getSubimage(x * size, y * size, size, size);
                    tileId++;
                }
            }
        } catch (Exception e) {
            log.error("Erreur de chargement du Tileset : " + path);
        }
    }

    public void render(Map map, Graphics graphics) {
        int size = GameConfiguration.BLOCK_SIZE;
        Block[][] blocks = map.getBlocks();

        // On s'assure de ne jamais dépasser la taille réelle de la map !
        int maxLine = Math.min(GameConfiguration.LINE_COUNT, map.getLineCount());
        int maxCol = Math.min(GameConfiguration.COLUMN_COUNT, map.getColumnCount());

        for (int line = 0; line < maxLine; line++) {
            for (int col = 0; col < maxCol; col++) {
                Block block = blocks[line][col];
                int x = col * size;
                int y = line * size;

                for (int i = 0; i < 5; i++) {
                    int rawId = block.getLayer(i);
                    if (rawId != 0) {
                        drawTile(graphics, rawId, x, y, size);
                    }
                }
            }
        }
    }

    private void drawTile(Graphics g, int rawId, int x, int y, int size) {
        int tileId = rawId & 0x0FFFFFFF;

        if (tileId <= 0 || tileId >= tiles.length || tiles[tileId] == null) return;

        boolean flipH = (rawId & 0x80000000) != 0;
        boolean flipV = (rawId & 0x40000000) != 0;
        boolean flipD = (rawId & 0x20000000) != 0;

        if (!flipH && !flipV && !flipD) {
            g.drawImage(tiles[tileId], x, y, size + 1, size + 1, null);
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(x + size / 2, y + size / 2);

        if (flipV) g2.scale(1, -1);
        if (flipH) g2.scale(-1, 1);
        if (flipD) g2.transform(new AffineTransform(0, 1, 1, 0, 0, 0));

        g2.drawImage(tiles[tileId], -size / 2, -size / 2, size + 1, size + 1, null);
        g2.dispose();
    }
}