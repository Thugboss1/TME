// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.redstonearsenal.block.BlockStorage;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class RABlocks
{
    public static final RABlocks INSTANCE;
    static ArrayList<IInitializer> initList;
    public static BlockStorage blockStorage;
    
    private RABlocks() {
    }
    
    public static void preInit() {
        RABlocks.blockStorage = new BlockStorage();
        RABlocks.initList.add((IInitializer)RABlocks.blockStorage);
        for (final IInitializer init : RABlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)RABlocks.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : RABlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new RABlocks();
        RABlocks.initList = new ArrayList<IInitializer>();
    }
}
