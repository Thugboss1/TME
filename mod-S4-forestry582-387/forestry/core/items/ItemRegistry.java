// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import forestry.core.proxy.Proxies;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.core.utils.MigrationHelper;
import forestry.core.utils.Log;
import java.util.Locale;
import forestry.modules.InternalModuleHandler;
import forestry.modules.ModuleManager;
import net.minecraft.item.Item;

public abstract class ItemRegistry
{
    protected static <T extends Item> T registerItem(final T item, final String name) {
        if (ModuleManager.getInternalHandler().getStage() != InternalModuleHandler.Stage.REGISTER) {
            throw new RuntimeException("Tried to register Item outside of REGISTER");
        }
        if (!name.equals(name.toLowerCase(Locale.ENGLISH))) {
            Log.error("Name must be lowercase", new Object[0]);
        }
        item.func_77655_b("for." + name);
        item.setRegistryName(name);
        MigrationHelper.addItemName(name);
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
        Proxies.common.registerItem(item);
        return item;
    }
    
    protected static void registerOreDict(final String oreDictName, final ItemStack itemStack) {
        OreDictionary.registerOre(oreDictName, itemStack);
    }
    
    public static ItemStack createItemForOreName(final String oreName, final String registryName) {
        final ItemStack oreItem = new ItemStack((Item)registerItem(new ItemForestry(), registryName));
        OreDictionary.registerOre(oreName, oreItem);
        return oreItem;
    }
}
