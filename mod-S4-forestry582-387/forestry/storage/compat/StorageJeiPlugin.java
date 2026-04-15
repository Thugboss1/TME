// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.compat;

import forestry.storage.items.ItemRegistryBackpacks;
import forestry.core.utils.JeiUtil;
import net.minecraft.item.Item;
import forestry.storage.ModuleBackpacks;
import forestry.modules.ModuleHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class StorageJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("backpacks")) {
            return;
        }
        final ItemRegistryBackpacks items = ModuleBackpacks.getItems();
        JeiUtil.addDescription(registry, "miner_bag", items.minerBackpack, items.minerBackpackT2);
        JeiUtil.addDescription(registry, "digger_bag", items.diggerBackpack, items.diggerBackpackT2);
        JeiUtil.addDescription(registry, "forester_bag", items.foresterBackpack, items.foresterBackpackT2);
        JeiUtil.addDescription(registry, "hunter_bag", items.hunterBackpack, items.hunterBackpackT2);
        JeiUtil.addDescription(registry, "adventurer_bag", items.adventurerBackpack, items.adventurerBackpackT2);
        JeiUtil.addDescription(registry, "builder_bag", items.builderBackpack, items.builderBackpackT2);
        if (ModuleHelper.isEnabled("apiculture")) {
            JeiUtil.addDescription(registry, items.apiaristBackpack);
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            JeiUtil.addDescription(registry, items.lepidopteristBackpack);
        }
    }
}
