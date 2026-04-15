// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.proxy;

import net.minecraft.entity.player.EntityPlayer;
import java.io.File;
import forestry.core.multiblock.MultiblockServerTickHandler;
import net.minecraftforge.common.MinecraftForge;
import forestry.core.TickHandlerCoreServer;
import forestry.core.worldgen.WorldGenerator;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public class ProxyCommon
{
    public void registerItem(final Item item) {
    }
    
    public void registerBlock(final Block block) {
    }
    
    public void registerTickHandlers(final WorldGenerator worldGenerator) {
        final TickHandlerCoreServer tickHandlerCoreServer = new TickHandlerCoreServer(worldGenerator);
        MinecraftForge.EVENT_BUS.register((Object)tickHandlerCoreServer);
        final MultiblockServerTickHandler multiblockServerTickHandler = new MultiblockServerTickHandler();
        MinecraftForge.EVENT_BUS.register((Object)multiblockServerTickHandler);
    }
    
    public void registerEventHandlers() {
    }
    
    public File getForestryRoot() {
        return new File(".");
    }
    
    public double getBlockReachDistance(final EntityPlayer entityplayer) {
        return 4.0;
    }
}
