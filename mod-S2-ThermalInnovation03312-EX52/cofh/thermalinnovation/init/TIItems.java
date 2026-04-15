// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.thermalinnovation.item.ItemQuiver;
import cofh.thermalinnovation.item.ItemInjector;
import cofh.thermalinnovation.item.ItemMagnet;
import cofh.thermalinnovation.item.ItemSaw;
import cofh.thermalinnovation.item.ItemDrill;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TIItems
{
    public static final TIItems INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static ItemDrill itemDrill;
    public static ItemSaw itemSaw;
    public static ItemMagnet itemMagnet;
    public static ItemInjector itemInjector;
    public static ItemQuiver itemQuiver;
    
    private TIItems() {
    }
    
    public static void preInit() {
        TIItems.itemDrill = new ItemDrill();
        TIItems.itemSaw = new ItemSaw();
        TIItems.itemMagnet = new ItemMagnet();
        TIItems.itemInjector = new ItemInjector();
        TIItems.itemQuiver = new ItemQuiver();
        TIItems.initList.add((IInitializer)TIItems.itemDrill);
        TIItems.initList.add((IInitializer)TIItems.itemSaw);
        TIItems.initList.add((IInitializer)TIItems.itemMagnet);
        TIItems.initList.add((IInitializer)TIItems.itemInjector);
        TIItems.initList.add((IInitializer)TIItems.itemQuiver);
        for (final IInitializer init : TIItems.initList) {
            init.preInit();
        }
        for (int i = 0; i < 5; ++i) {
            if (ItemDrill.enable) {
                final ItemStack iconStack = new ItemStack((Item)TIItems.itemDrill, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemSaw.enable) {
                final ItemStack iconStack = new ItemStack((Item)TIItems.itemSaw, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemMagnet.enable) {
                final ItemStack iconStack = new ItemStack((Item)TIItems.itemMagnet, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemInjector.enable) {
                final ItemStack iconStack = new ItemStack((Item)TIItems.itemInjector, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemQuiver.enable) {
                final ItemStack iconStack = new ItemStack((Item)TIItems.itemQuiver, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
        }
        MinecraftForge.EVENT_BUS.register((Object)TIItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TIItems.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TIItems();
        TIItems.initList = new ArrayList<IInitializer>();
    }
}
