// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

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

public class ItemUpgrade extends Item
{
    private boolean allowMultiple;
    
    public ItemUpgrade(final String registryName, final String unlocalizedName) {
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
    
    public void setAllowMultiple(final boolean allow) {
        this.allowMultiple = allow;
    }
    
    public boolean getAllowMultiple() {
        return this.allowMultiple;
    }
}
