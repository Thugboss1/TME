// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalcultivation.block.BlockSoil;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TCBlocks
{
    public static final TCBlocks INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static BlockSoil blockSoil;
    
    private TCBlocks() {
    }
    
    public static void preInit() {
        TCBlocks.blockSoil = new BlockSoil();
        TCBlocks.initList.add((IInitializer)TCBlocks.blockSoil);
        for (final IInitializer init : TCBlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)TCBlocks.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TCBlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TCBlocks();
        TCBlocks.initList = new ArrayList<IInitializer>();
    }
}
