// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.item.Item;

public class ItemPersonalKey extends Item
{
    public ItemPersonalKey(final String registryName, final String unlocalizedName) {
        this.setRegistryName(registryName);
        this.func_77655_b(unlocalizedName);
        this.func_77637_a(ModCreativeTabs.tabStorageDrawers);
        this.func_77656_e(0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        final String name = this.func_77667_c(itemStack);
        list.add(I18n.func_135052_a(name + ".description", new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, @Nonnull final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemPersonalKey.field_111210_e, "Weapon modifier", 2.0, 0));
        }
        return multimap;
    }
    
    public String getSecurityProviderKey(final int meta) {
        switch (meta) {
            case 0: {
                return null;
            }
            default: {
                return null;
            }
        }
    }
}
