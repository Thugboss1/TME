// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ManaNetworkEvent extends Event
{
    public final TileEntity tile;
    public final ManaBlockType type;
    public final Action action;
    
    public ManaNetworkEvent(final TileEntity tile, final ManaBlockType type, final Action action) {
        this.tile = tile;
        this.type = type;
        this.action = action;
    }
    
    public static void addCollector(final TileEntity tile) {
        final ManaNetworkEvent event = new ManaNetworkEvent(tile, ManaBlockType.COLLECTOR, Action.ADD);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public static void removeCollector(final TileEntity tile) {
        final ManaNetworkEvent event = new ManaNetworkEvent(tile, ManaBlockType.COLLECTOR, Action.REMOVE);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public static void addPool(final TileEntity tile) {
        final ManaNetworkEvent event = new ManaNetworkEvent(tile, ManaBlockType.POOL, Action.ADD);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public static void removePool(final TileEntity tile) {
        final ManaNetworkEvent event = new ManaNetworkEvent(tile, ManaBlockType.POOL, Action.REMOVE);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public enum ManaBlockType
    {
        POOL, 
        COLLECTOR;
    }
    
    public enum Action
    {
        REMOVE, 
        ADD;
    }
}
