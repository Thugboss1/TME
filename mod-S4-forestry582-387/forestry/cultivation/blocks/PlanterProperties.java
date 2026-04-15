// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.blocks;

import net.minecraft.util.ResourceLocation;
import com.google.common.base.Preconditions;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.blocks.MachineProperties;
import forestry.cultivation.tiles.TilePlanter;

public class PlanterProperties<T extends TilePlanter> extends MachineProperties<T>
{
    PlanterProperties(final Class<T> teClass, final String name) {
        super(teClass, name);
    }
    
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        final ResourceLocation itemNameFromRegistry = item.getRegistryName();
        Preconditions.checkNotNull((Object)itemNameFromRegistry, (Object)"No registry name for item");
        final String identifier = itemNameFromRegistry.func_110623_a();
        manager.registerItemModel(item, 0, identifier);
        manager.registerItemModel(item, 1, identifier);
    }
}
