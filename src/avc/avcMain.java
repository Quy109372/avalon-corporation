package avc;

import arc.*;
import arc.util.*;
import avc.contents.AVCItem;
import avc.contents.blocks.AVCTurret;
import library.AVCLine;
import library.AVCScreen;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;

public class avcMain extends Mod{

    public avcMain(){
        Log.info("Loaded ExampleJavaMod constructor.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("frog");
                dialog.cont.add("behold").row();
                //mod sprites are prefixed with the mod name (this mod is called 'example-java-mod' in its config)
                dialog.cont.image(Core.atlas.find("avc-frog")).pad(20f).row();
                dialog.cont.button("I see", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });
    }

    @Override
    public void loadContent(){
        Log.info("loading AVCItem");
        AVCItem.load();
        Log.info("loading AVCTurret.java");
        AVCTurret.load();
    }

}
