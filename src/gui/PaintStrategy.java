package gui;

import config.GameConfiguration;
import engine.map.Block;
import engine.map.Map;
import engine.mobile.Enemy;
import engine.mobile.Hero;
import engine.mobile.Spell;

import java.awt.*;

public class PaintStrategy {

    public void paint(Map map, Graphics graphics) {

        int blockSize = GameConfiguration.BLOCK_SIZE;
        Block[][] blocks = map.getBlocks();

        for (int lineIndex = 0; lineIndex < map.getLineCount(); lineIndex++) {
            for (int columnIndex = 0; columnIndex < map.getColumnCount(); columnIndex++) {

                Block block = blocks[lineIndex][columnIndex];

                if (lineIndex == 0 || columnIndex == 0
                        || lineIndex == map.getLineCount() - 1
                        || columnIndex == map.getColumnCount() - 1) {

                    graphics.setColor(new Color(34, 139, 34));

                }
                else if (columnIndex == 8 && lineIndex > 3 && lineIndex < 12) {

                    graphics.setColor(new Color(164, 176, 246));

                }
                else {

                    graphics.setColor(Color.GREEN);

                }

                graphics.fillRect(
                        block.getColumn() * blockSize,
                        block.getLine() * blockSize,
                        blockSize,
                        blockSize
                );
            }
        }
    }

    public void paint(Enemy enemy, Graphics graphics) {

        Block position = enemy.getPosition();
        int blockSize = GameConfiguration.BLOCK_SIZE;

        int y = position.getLine();
        int x = position.getColumn();

        graphics.setColor(Color.RED);
        graphics.fillOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );

        graphics.setColor(Color.BLACK);
        graphics.drawOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );
    }

    public void paint(Hero hero, Graphics graphics) {

        Block position = hero.getPosition();
        int blockSize = GameConfiguration.BLOCK_SIZE;

        int y = position.getLine();
        int x = position.getColumn();

        graphics.setColor(Color.BLUE);
        graphics.fillOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );

        graphics.setColor(Color.BLACK);
        graphics.drawOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );
    }

    public void paint(Spell spell, Graphics graphics) {

        Block position = spell.getPosition();
        int blockSize = GameConfiguration.BLOCK_SIZE;

        int y = position.getLine();
        int x = position.getColumn();

        graphics.setColor(Color.MAGENTA);
        graphics.fillOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );

        graphics.setColor(Color.BLACK);
        graphics.drawOval(
                x * blockSize,
                y * blockSize,
                blockSize,
                blockSize
        );
    }

}
