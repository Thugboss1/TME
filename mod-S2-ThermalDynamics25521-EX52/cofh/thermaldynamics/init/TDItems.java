// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermaldynamics.util.TDCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import java.util.Collection;
import cofh.thermalfoundation.init.TFProps;
import cofh.thermaldynamics.item.ItemCover;
import cofh.thermaldynamics.item.ItemRelay;
import cofh.thermaldynamics.item.ItemRetriever;
import cofh.thermaldynamics.item.ItemFilter;
import cofh.thermaldynamics.item.ItemServo;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TDItems
{
    public static final TDItems INSTANCE;
    static ArrayList<IInitializer> initList;
    public static ItemServo itemServo;
    public static ItemFilter itemFilter;
    public static ItemRetriever itemRetriever;
    public static ItemRelay itemRelay;
    public static ItemCover itemCover;
    
    private TDItems() {
    }
    
    public static void preInit() {
        TDItems.itemServo = new ItemServo();
        TDItems.itemFilter = new ItemFilter();
        TDItems.itemRetriever = new ItemRetriever();
        TDItems.itemRelay = new ItemRelay();
        TDItems.itemCover = new ItemCover();
        TDItems.initList.add((IInitializer)TDItems.itemServo);
        TDItems.initList.add((IInitializer)TDItems.itemFilter);
        TDItems.initList.add((IInitializer)TDItems.itemRetriever);
        TDItems.initList.add((IInitializer)TDItems.itemRelay);
        TDItems.initList.add((IInitializer)TDItems.itemCover);
        for (final IInitializer init : TDItems.initList) {
            init.preInit();
        }
        TFProps.miscList.addAll(ItemCover.getCoverList());
        MinecraftForge.EVENT_BUS.register((Object)TDItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TDItems.initList) {
            init.initialize();
        }
        TDCrafting.loadRecipes();
    }
    
    static {
        INSTANCE = new TDItems();
        TDItems.initList = new ArrayList<IInitializer>();
    }
}
