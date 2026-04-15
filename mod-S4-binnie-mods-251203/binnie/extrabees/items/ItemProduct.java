// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;
import binnie.extrabees.items.types.IEBEnumItem;

public class ItemProduct<E extends IEBEnumItem> extends Item implements IItemModelRegister
{
    protected final E[] types;
    
    public ItemProduct(final E[] types) {
        this.func_77625_d(64);
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.types = types;
    }
    
    public E get(final ItemStack stack) {
        final int damage = stack.func_77952_i();
        if (damage >= 0 && damage < this.types.length) {
            return this.types[damage];
        }
        return this.types[0];
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final E item = this.get(itemstack);
        return item.getName(itemstack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final E type : this.types) {
                if (type.isActive()) {
                    items.add((Object)new ItemStack((Item)this, 1, type.ordinal()));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final E type : this.types) {
            ModelLoader.setCustomModelResourceLocation(item, type.ordinal(), new ModelResourceLocation(this.getRegistryName(), "inventory"));
        }
    }
}
