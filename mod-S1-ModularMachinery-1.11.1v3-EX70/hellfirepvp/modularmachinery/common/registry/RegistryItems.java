// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import java.util.LinkedList;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.common.item.ItemBlockCustomName;
import java.util.function.Consumer;
import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.item.ItemConstructTool;
import hellfirepvp.modularmachinery.common.item.ItemModularium;
import hellfirepvp.modularmachinery.common.lib.ItemsMM;
import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import hellfirepvp.modularmachinery.common.item.ItemDynamicColor;
import net.minecraft.item.Item;
import java.util.List;

public class RegistryItems
{
    private static List<Item> itemModelRegister;
    static List<Item> itemBlocks;
    public static List<ItemDynamicColor> pendingDynamicColorItems;
    
    public static void initialize() {
        ItemsMM.blueprint = prepareRegister(new ItemBlueprint());
        ItemsMM.modularium = prepareRegister(new ItemModularium());
        ItemsMM.constructTool = prepareRegister(new ItemConstructTool());
        registerItemBlocks();
        registerItemModels();
    }
    
    private static <T extends Item> T prepareRegister(final T item) {
        final String name = item.getClass().getSimpleName().toLowerCase();
        ((Item)item.setRegistryName(name)).func_77655_b("modularmachinery." + name);
        return (T)register((Item)item);
    }
    
    private static <T extends Item> T register(final T item) {
        RegistryItems.itemModelRegister.add(item);
        CommonProxy.registryPrimer.register(item);
        if (item instanceof ItemDynamicColor) {
            RegistryItems.pendingDynamicColorItems.add((ItemDynamicColor)item);
        }
        return item;
    }
    
    private static void registerItemBlocks() {
        RegistryItems.itemBlocks.forEach(RegistryItems::register);
    }
    
    private static void registerItemModels() {
        RegistryItems.itemModelRegister.stream().filter(i -> !(i instanceof ItemBlockCustomName)).forEach((Consumer<? super Object>)ModularMachinery.proxy::registerItemModel);
    }
    
    static {
        RegistryItems.itemModelRegister = Lists.newArrayList();
        RegistryItems.itemBlocks = Lists.newArrayList();
        RegistryItems.pendingDynamicColorItems = new LinkedList<ItemDynamicColor>();
    }
}
