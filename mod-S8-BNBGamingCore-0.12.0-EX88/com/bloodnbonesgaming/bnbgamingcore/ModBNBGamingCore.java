// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore;

import net.minecraftforge.fml.common.LoadController;
import com.google.common.eventbus.EventBus;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.DummyModContainer;

public class ModBNBGamingCore extends DummyModContainer
{
    public ModBNBGamingCore() {
        super(new ModMetadata());
        final ModMetadata meta = this.getMetadata();
        meta.modId = "bnbgamingcore";
        meta.name = "BnBGamingCore";
        meta.version = "0.12.0";
        meta.authorList = Lists.newArrayList((Object[])new String[] { "blargerist", "superckl" });
        meta.url = "http://bloodnbonesgaming.com/";
        meta.parent = "bnbgaminglib";
    }
    
    public boolean registerBus(final EventBus bus, final LoadController controller) {
        bus.register((Object)this);
        return true;
    }
    
    public Object getMod() {
        return this;
    }
}
