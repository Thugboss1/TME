// 
// Decompiled by Procyon v0.6.0
// 

package forestry.food;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.food.items.ItemRegistryFood;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "food", name = "Food", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.food.description")
public class ModuleFood extends BlankForestryModule
{
    @Nullable
    private static ItemRegistryFood items;
    
    public static ItemRegistryFood getItems() {
        Preconditions.checkNotNull((Object)ModuleFood.items);
        return ModuleFood.items;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleFood.items = new ItemRegistryFood();
    }
}
