// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.compat;

import forestry.arboriculture.items.ItemRegistryArboriculture;
import forestry.core.utils.JeiUtil;
import net.minecraft.item.Item;
import com.google.common.base.Preconditions;
import forestry.arboriculture.ModuleArboriculture;
import forestry.modules.ModuleHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ArboricultureJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("arboriculture")) {
            return;
        }
        final ItemRegistryArboriculture items = ModuleArboriculture.getItems();
        Preconditions.checkNotNull((Object)items);
        JeiUtil.addDescription(registry, items.grafter, items.grafterProven);
    }
}
