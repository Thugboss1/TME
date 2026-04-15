// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.thermalcultivation.item.ItemSeedBag;
import cofh.thermalcultivation.item.ItemScythe;
import cofh.thermalcultivation.item.ItemWateringCan;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TCItems
{
    public static final TCItems INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static ItemWateringCan itemWateringCan;
    public static ItemScythe itemScythe;
    public static ItemSeedBag itemSeedBag;
    
    private TCItems() {
    }
    
    public static void preInit() {
        TCItems.itemWateringCan = new ItemWateringCan();
        TCItems.initList.add((IInitializer)TCItems.itemWateringCan);
        for (final IInitializer init : TCItems.initList) {
            init.preInit();
        }
        for (int i = 0; i < 5; ++i) {
            if (ItemWateringCan.enable) {
                final ItemStack iconStack = new ItemStack((Item)TCItems.itemWateringCan, 1, 1);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
        }
        MinecraftForge.EVENT_BUS.register((Object)TCItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TCItems.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TCItems();
        TCItems.initList = new ArrayList<IInitializer>();
    }
}
