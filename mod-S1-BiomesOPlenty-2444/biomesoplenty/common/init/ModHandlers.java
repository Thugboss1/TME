// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.fml.relauncher.SideOnly;
import biomesoplenty.common.handler.FogEventHandler;
import biomesoplenty.common.handler.LeavesModelEventHandler;
import biomesoplenty.common.handler.TrailsEventHandler;
import biomesoplenty.common.handler.GuiEventHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import biomesoplenty.common.handler.LootTableEventHandler;
import biomesoplenty.common.handler.SilkTouchEventHandler;
import biomesoplenty.common.handler.SheepEventHandler;
import biomesoplenty.common.handler.GrassPathEventHandler;
import biomesoplenty.common.handler.UseHoeEventHandler;
import biomesoplenty.common.handler.PotionCurseHandler;
import biomesoplenty.common.handler.BucketEventHandler;
import biomesoplenty.common.handler.DyeEventHandler;
import biomesoplenty.common.handler.VillageMaterialEventHandler;
import net.minecraftforge.common.MinecraftForge;
import biomesoplenty.common.handler.decoration.DecorateBiomeEventHandler;
import biomesoplenty.common.network.BOPPacketHandler;

public class ModHandlers
{
    public static void init() {
        BOPPacketHandler.init();
        final DecorateBiomeEventHandler decorateBiomeHandler = new DecorateBiomeEventHandler();
        MinecraftForge.EVENT_BUS.register((Object)decorateBiomeHandler);
        MinecraftForge.TERRAIN_GEN_BUS.register((Object)decorateBiomeHandler);
        MinecraftForge.TERRAIN_GEN_BUS.register((Object)new VillageMaterialEventHandler());
        MinecraftForge.ORE_GEN_BUS.register((Object)decorateBiomeHandler);
        MinecraftForge.EVENT_BUS.register((Object)new DyeEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new BucketEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new PotionCurseHandler());
        MinecraftForge.EVENT_BUS.register((Object)new UseHoeEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new GrassPathEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new SheepEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new SilkTouchEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new LootTableEventHandler());
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            registerClientEvents();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void registerClientEvents() {
        MinecraftForge.EVENT_BUS.register((Object)new GuiEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new TrailsEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new LeavesModelEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new FogEventHandler());
    }
}
