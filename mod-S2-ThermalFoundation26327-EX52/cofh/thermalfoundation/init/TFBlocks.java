// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalfoundation.block.BlockRockwool;
import cofh.thermalfoundation.block.BlockGlassAlloy;
import cofh.thermalfoundation.block.BlockGlass;
import cofh.thermalfoundation.block.BlockStorageResource;
import cofh.thermalfoundation.block.BlockStorageAlloy;
import cofh.thermalfoundation.block.BlockStorage;
import cofh.thermalfoundation.block.BlockOreFluid;
import cofh.thermalfoundation.block.BlockOre;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TFBlocks
{
    public static final TFBlocks INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static BlockOre blockOre;
    public static BlockOreFluid blockOreFluid;
    public static BlockStorage blockStorage;
    public static BlockStorageAlloy blockStorageAlloy;
    public static BlockStorageResource blockStorageResource;
    public static BlockGlass blockGlass;
    public static BlockGlassAlloy blockGlassAlloy;
    public static BlockRockwool blockRockwool;
    
    private TFBlocks() {
    }
    
    public static void preInit() {
        TFBlocks.blockOre = new BlockOre();
        TFBlocks.blockOreFluid = new BlockOreFluid();
        TFBlocks.blockStorage = new BlockStorage();
        TFBlocks.blockStorageAlloy = new BlockStorageAlloy();
        TFBlocks.blockStorageResource = new BlockStorageResource();
        TFBlocks.blockGlass = new BlockGlass();
        TFBlocks.blockGlassAlloy = new BlockGlassAlloy();
        TFBlocks.blockRockwool = new BlockRockwool();
        TFBlocks.initList.add((IInitializer)TFBlocks.blockOre);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockOreFluid);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockStorage);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockStorageAlloy);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockStorageResource);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockGlass);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockGlassAlloy);
        TFBlocks.initList.add((IInitializer)TFBlocks.blockRockwool);
        for (final IInitializer init : TFBlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)TFBlocks.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TFBlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TFBlocks();
        TFBlocks.initList = new ArrayList<IInitializer>();
    }
}
