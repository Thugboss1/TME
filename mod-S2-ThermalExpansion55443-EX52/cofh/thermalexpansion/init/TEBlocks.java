// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalexpansion.block.storage.BlockStrongbox;
import cofh.thermalexpansion.block.storage.BlockCache;
import cofh.thermalexpansion.block.storage.BlockTank;
import cofh.thermalexpansion.block.storage.BlockCell;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.block.device.BlockDevice;
import cofh.thermalexpansion.block.apparatus.BlockApparatus;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TEBlocks
{
    public static final TEBlocks INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static BlockMachine blockMachine;
    public static BlockApparatus blockApparatus;
    public static BlockDevice blockDevice;
    public static BlockDynamo blockDynamo;
    public static BlockCell blockCell;
    public static BlockTank blockTank;
    public static BlockCache blockCache;
    public static BlockStrongbox blockStrongbox;
    
    private TEBlocks() {
    }
    
    public static void preInit() {
        TEBlocks.blockMachine = new BlockMachine();
        TEBlocks.blockApparatus = new BlockApparatus();
        TEBlocks.blockDevice = new BlockDevice();
        TEBlocks.blockDynamo = new BlockDynamo();
        TEBlocks.blockCell = new BlockCell();
        TEBlocks.blockTank = new BlockTank();
        TEBlocks.blockCache = new BlockCache();
        TEBlocks.blockStrongbox = new BlockStrongbox();
        TEBlocks.initList.add((IInitializer)TEBlocks.blockMachine);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockApparatus);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockDevice);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockDynamo);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockCell);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockTank);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockCache);
        TEBlocks.initList.add((IInitializer)TEBlocks.blockStrongbox);
        for (final IInitializer init : TEBlocks.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)TEBlocks.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TEBlocks.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TEBlocks();
        TEBlocks.initList = new ArrayList<IInitializer>();
    }
}
