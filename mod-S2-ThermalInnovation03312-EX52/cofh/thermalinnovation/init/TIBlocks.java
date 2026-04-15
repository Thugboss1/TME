// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TIBlocks
{
    public static final TIBlocks INSTANCE;
    private static ArrayList<IInitializer> initList;
    
    private TIBlocks() {
    }
    
    public static void preInit() {
        for (final IInitializer init : TIBlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)TIBlocks.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TIBlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TIBlocks();
        TIBlocks.initList = new ArrayList<IInitializer>();
    }
}
