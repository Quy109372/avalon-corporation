package library;

import mindustry.entities.Effect;
import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;

import java.util.Random;

public class AVCLine {

    private static final Random r = new Random();

    public static Effect drawLine = new Effect(300, 10000f, e -> {

        Draw.color(Color.white);
        Lines.stroke(5f);

        float minX = Core.camera.position.x - Core.camera.width / 2f;
        float minY = Core.camera.position.y - Core.camera.height / 2f;

        for (int i = 0; i < 10; i++) {

            float x1 = minX + r.nextFloat() * Core.camera.width;
            float y1 = minY + r.nextFloat() * Core.camera.height;

            float x2 = minX + r.nextFloat() * Core.camera.width;
            float y2 = minY + r.nextFloat() * Core.camera.height;

            Lines.line(x1, y1, x2, y2);
        }

        Draw.reset();
    });
}