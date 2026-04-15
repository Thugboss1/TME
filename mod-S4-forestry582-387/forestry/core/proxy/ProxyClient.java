// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.proxy;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import java.io.File;
import net.minecraft.item.Item;
import forestry.core.render.TextureManagerForestry;
import forestry.core.models.ModelManager;
import net.minecraft.block.Block;
import forestry.core.ClimateHandlerClient;
import forestry.core.multiblock.MultiblockEventHandlerClient;
import forestry.core.multiblock.MultiblockClientTickHandler;
import forestry.core.TickHandlerCoreClient;
import net.minecraftforge.common.MinecraftForge;
import forestry.core.worldgen.WorldGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends ProxyCommon
{
    @Override
    public void registerTickHandlers(final WorldGenerator worldGenerator) {
        super.registerTickHandlers(worldGenerator);
        MinecraftForge.EVENT_BUS.register((Object)new TickHandlerCoreClient());
        MinecraftForge.EVENT_BUS.register((Object)new MultiblockClientTickHandler());
    }
    
    @Override
    public void registerEventHandlers() {
        MinecraftForge.EVENT_BUS.register((Object)new MultiblockEventHandlerClient());
        MinecraftForge.EVENT_BUS.register((Object)new ClimateHandlerClient());
    }
    
    @Override
    public void registerBlock(final Block block) {
        ModelManager.getInstance().registerBlockClient(block);
        TextureManagerForestry.getInstance().registerBlock(block);
    }
    
    @Override
    public void registerItem(final Item item) {
        ModelManager.getInstance().registerItemClient(item);
        TextureManagerForestry.getInstance().registerItem(item);
    }
    
    @Override
    public File getForestryRoot() {
        return Minecraft.func_71410_x().field_71412_D;
    }
    
    @Override
    public double getBlockReachDistance(final EntityPlayer entityplayer) {
        if (entityplayer instanceof EntityPlayerSP) {
            return Minecraft.func_71410_x().field_71442_b.func_78757_d();
        }
        return 4.0;
    }
}
