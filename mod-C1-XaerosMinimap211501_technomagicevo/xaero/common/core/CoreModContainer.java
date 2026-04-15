// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core;

import net.minecraftforge.fml.common.LoadController;
import com.google.common.eventbus.EventBus;
import java.util.Arrays;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.DummyModContainer;

public class CoreModContainer extends DummyModContainer
{
    public CoreModContainer() {
        super(new ModMetadata());
        final ModMetadata meta = this.getMetadata();
        meta.modId = "xaerominimap_core";
        meta.name = "XaeroMinimapCore";
        meta.description = "Required by Xaero's Minimap and Better PVP.";
        meta.version = "1.12.2-1.0";
        meta.authorList = Arrays.asList("Xaero");
    }
    
    public boolean registerBus(final EventBus bus, final LoadController controller) {
        bus.register((Object)this);
        return true;
    }
}
