// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemCore extends Item implements IItemModelRegister
{
    public ItemCore(final String registryName) {
        this.setRegistryName(registryName);
        this.func_77655_b(registryName);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
