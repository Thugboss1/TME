// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TDBlocks
{
    public static final TDBlocks INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static BlockDuct[] blockDuct;
    
    private TDBlocks() {
    }
    
    public static void preInit() {
        TDDucts.addDucts();
        final int numBlocks = (int)Math.ceil(TDDucts.ductList.size() / 16.0f);
        TDBlocks.blockDuct = new BlockDuct[numBlocks];
        for (int i = 0; i < numBlocks; ++i) {
            TDBlocks.blockDuct[i] = new BlockDuct(i);
            TDBlocks.initList.add((IInitializer)TDBlocks.blockDuct[i]);
        }
        for (final IInitializer init : TDBlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)TDBlocks.INSTANCE);
        GridEnergy.initialize();
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TDBlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TDBlocks();
        TDBlocks.initList = new ArrayList<IInitializer>();
    }
}
