package library;

import mindustry.entities.Effect;
import mindustry.graphics.Drawf;
import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.util.Log;

import java.util.Random;

public class AVCLine {
    private static final Random r = new Random();

    public static Effect drawLine = new Effect(60, e -> {
    float x1 = Core.camera.position.x - Core.camera.width / 2f
         + r.nextFloat() * Core.camera.width;

    float y1 = Core.camera.position.y - Core.camera.height / 2f
        + r.nextFloat() * Core.camera.height;

    float x2 = Core.camera.position.x - Core.camera.width / 2f
        + r.nextFloat() * Core.camera.width;

    float y2 = Core.camera.position.y - Core.camera.height / 2f
        + r.nextFloat() * Core.camera.height;
        Log.info("pew");
        Lines.stroke(5f);

        for (int i = 0; i < 10; i++) {
            Lines.line(
                x1,
                y1,
                x2,
                y2
          );
     }

        Draw.reset();
    });
}

