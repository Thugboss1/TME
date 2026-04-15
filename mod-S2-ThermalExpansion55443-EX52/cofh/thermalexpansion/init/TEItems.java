// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.item.ItemMorb;
import cofh.thermalexpansion.item.ItemFlorb;
import cofh.thermalexpansion.item.ItemAugment;
import cofh.thermalexpansion.item.ItemFrame;
import cofh.thermalexpansion.item.ItemSatchel;
import cofh.thermalexpansion.item.ItemReservoir;
import cofh.thermalexpansion.item.ItemCapacitor;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TEItems
{
    public static final TEItems INSTANCE;
    static ArrayList<IInitializer> initList;
    public static ItemCapacitor itemCapacitor;
    public static ItemReservoir itemReservoir;
    public static ItemSatchel itemSatchel;
    public static ItemFrame itemFrame;
    public static ItemAugment itemAugment;
    public static ItemFlorb itemFlorb;
    public static ItemMorb itemMorb;
    
    private TEItems() {
    }
    
    public static void preInit() {
        TEItems.itemCapacitor = new ItemCapacitor();
        TEItems.itemReservoir = new ItemReservoir();
        TEItems.itemSatchel = new ItemSatchel();
        TEItems.itemFrame = new ItemFrame();
        TEItems.itemAugment = new ItemAugment();
        TEItems.itemFlorb = new ItemFlorb();
        TEItems.itemMorb = new ItemMorb();
        TEItems.initList.add((IInitializer)TEItems.itemCapacitor);
        TEItems.initList.add((IInitializer)TEItems.itemReservoir);
        TEItems.initList.add((IInitializer)TEItems.itemSatchel);
        TEItems.initList.add((IInitializer)TEItems.itemFrame);
        TEItems.initList.add((IInitializer)TEItems.itemAugment);
        TEItems.initList.add((IInitializer)TEItems.itemFlorb);
        TEItems.initList.add((IInitializer)TEItems.itemMorb);
        for (final IInitializer init : TEItems.initList) {
            init.preInit();
        }
        for (int i = 0; i < 5; ++i) {
            if (ItemCapacitor.enable) {
                final ItemStack iconStack = new ItemStack((Item)TEItems.itemCapacitor, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemReservoir.enable) {
                final ItemStack iconStack = new ItemStack((Item)TEItems.itemReservoir, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
            if (ItemSatchel.enable) {
                final ItemStack iconStack = new ItemStack((Item)TEItems.itemSatchel, 1, i);
                TFProps.toolList.add(iconStack.func_77946_l());
            }
        }
        TFProps.miscList.add(ItemFlorb.florbStandard.func_77946_l());
        TFProps.miscList.add(ItemFlorb.florbMagmatic.func_77946_l());
        TFProps.miscList.add(ItemMorb.morbStandard.func_77946_l());
        TFProps.miscList.add(ItemMorb.morbReusable.func_77946_l());
        MinecraftForge.EVENT_BUS.register((Object)TEItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TEItems.initList) {
            init.initialize();
        }
    }
    
    static {
        INSTANCE = new TEItems();
        TEItems.initList = new ArrayList<IInitializer>();
    }
}
