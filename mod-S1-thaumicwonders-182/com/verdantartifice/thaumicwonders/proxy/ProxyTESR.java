// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import com.verdantartifice.thaumicwonders.client.renderers.tile.TesrVoidBeacon;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileVoidBeacon;
import com.verdantartifice.thaumicwonders.client.renderers.tile.TesrDimensionalRipper;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileDimensionalRipper;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.verdantartifice.thaumicwonders.client.renderers.tile.TesrOreDiviner;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;

public class ProxyTESR
{
    public void setupTESR() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileOreDiviner.class, (TileEntitySpecialRenderer)new TesrOreDiviner());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDimensionalRipper.class, (TileEntitySpecialRenderer)new TesrDimensionalRipper());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileVoidBeacon.class, (TileEntitySpecialRenderer)new TesrVoidBeacon());
    }
}
