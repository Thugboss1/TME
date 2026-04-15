// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.redstonearsenal.item.util.ItemQuiverFlux;
import cofh.redstonearsenal.item.ItemMaterial;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class RAItems
{
    public static final RAItems INSTANCE;
    static ArrayList<IInitializer> initList;
    public static ItemMaterial itemMaterial;
    public static ItemQuiverFlux itemQuiver;
    
    private RAItems() {
    }
    
    public static void preInit() {
        RAItems.itemMaterial = new ItemMaterial();
        RAItems.itemQuiver = new ItemQuiverFlux();
        RAItems.initList.add((IInitializer)RAItems.itemMaterial);
        RAItems.initList.add((IInitializer)RAItems.itemQuiver);
        for (final IInitializer init : RAItems.initList) {
            init.preInit();
        }
        MinecraftForge.EVENT_BUS.register((Object)RAItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : RAItems.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new RAItems();
        RAItems.initList = new ArrayList<IInitializer>();
    }
}
