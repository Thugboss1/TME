// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf;

import com.creativemd.opf.block.BlockPicFrame;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import com.creativemd.opf.block.TileEntityPicFrame;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.opf.client.OPFrameClient;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "opframe", version = "1.4.0", name = "OnlinePictureFrame", acceptedMinecraftVersions = "", dependencies = "required-after:creativecore", guiFactory = "com.creativemd.opf.OpFrameSettings")
@Mod.EventBusSubscriber
public class OPFrame
{
    public static final String modid = "opframe";
    public static final String version = "1.4.0";
    public static Block frame;
    public static OPFrameConfig CONFIG;
    
    @SideOnly(Side.CLIENT)
    public static void initClient() {
        OPFrameClient.initClient();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent evt) {
        MinecraftForge.EVENT_BUS.register((Object)OPFrame.class);
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Block[] { OPFrame.frame });
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemBlock(OPFrame.frame).setRegistryName(OPFrame.frame.getRegistryName()) });
        if (FMLCommonHandler.instance().getSide().isClient()) {
            initClient();
        }
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent evt) {
        CreativeConfigRegistry.ROOT.registerValue("opframe", (Object)(OPFrame.CONFIG = new OPFrameConfig()));
        GameRegistry.registerTileEntity((Class)TileEntityPicFrame.class, new ResourceLocation("opframe", "OPFrameTileEntity"));
    }
    
    static {
        OPFrame.frame = (Block)new BlockPicFrame().func_149663_c("opFrame").setRegistryName("opFrame");
    }
}
