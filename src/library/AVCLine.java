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
        float randWidth1 = r.nextFloat(Core.camera.width + 100);
        float randHeight1 = r.nextFloat(Core.camera.height + 100);
        float randWidth2 = r.nextFloat(Core.camera.width + 100);
        float randHeight2 = r.nextFloat(Core.camera.height + 100);
        Log.info("pew");
        Lines.stroke(5f);

        for (int i = 0; i < 10; i++) {
            Lines.line(
                randWidth1,
                randHeight1,
                randWidth2,
                randHeight2
          );
     }

        Draw.reset();
    });
}

