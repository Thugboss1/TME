// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.player;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.lib.data.NBTDataStorage;
import java.util.function.Consumer;

public class ForgePlayerDataEvent extends ForgePlayerEvent
{
    private final Consumer<NBTDataStorage.Data> callback;
    
    public ForgePlayerDataEvent(final ForgePlayer player, final Consumer<NBTDataStorage.Data> c) {
        super(player);
        this.callback = c;
    }
    
    public void register(final NBTDataStorage.Data data) {
        this.callback.accept(data);
    }
}
