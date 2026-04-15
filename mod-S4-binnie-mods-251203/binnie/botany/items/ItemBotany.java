// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import binnie.botany.CreativeTabBotany;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemBotany extends Item implements IItemModelRegister
{
    public ItemBotany(final String registryName) {
        this.setRegistryName(registryName);
        this.func_77655_b(registryName);
        this.func_77637_a(CreativeTabBotany.INSTANCE);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
