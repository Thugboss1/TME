// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.item;

import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.arl.interf.IVariantHolder;
import net.minecraft.item.ItemArmor;

public abstract class ItemModArmor extends ItemArmor implements IVariantHolder
{
    private final String bareName;
    
    public ItemModArmor(final String name, final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
        this.func_77655_b(name);
        this.bareName = name;
        this.func_77637_a(CreativeTabs.field_78037_j);
    }
    
    @Nonnull
    public Item func_77655_b(@Nonnull final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation(this.getPrefix() + name));
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        return (Item)this;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        par1ItemStack.func_77952_i();
        return "item." + this.getPrefix() + this.bareName;
    }
    
    public String[] getVariants() {
        return new String[] { this.bareName };
    }
}
