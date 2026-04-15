// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.core;

import net.minecraftforge.fml.common.LoadController;
import com.google.common.eventbus.EventBus;
import java.util.Arrays;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.DummyModContainer;

public class CreativeCoreDummy extends DummyModContainer
{
    public static final String modid = "creativecoredummy";
    public static final String version = "1.0.0";
    
    public CreativeCoreDummy() {
        super(new ModMetadata());
        final ModMetadata meta = this.getMetadata();
        meta.modId = "creativecoredummy";
        meta.name = "CreativeCoreDummy";
        meta.version = "1.0.0";
        meta.credits = "CreativeMD";
        meta.authorList = Arrays.asList("CreativeMD");
        meta.description = "";
        meta.url = "";
        meta.screenshots = new String[0];
        meta.logoFile = "";
    }
    
    public boolean registerBus(final EventBus bus, final LoadController controller) {
        bus.register((Object)this);
        return true;
    }
}
