// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemProxy extends Item
{
    public ItemProxy() {
        this.func_77656_e(1);
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack stack) {
        return this.getSavedItem(stack);
    }
    
    public boolean hasContainerItem(final ItemStack itemStack) {
        return !this.getSavedItem(itemStack).func_190926_b();
    }
    
    public void setSavedItem(final ItemStack stack, final ItemStack save) {
        if (save == null || save.func_190926_b()) {
            ItemDataUtils.setBoolean(stack, "hasStack", false);
            ItemDataUtils.removeData(stack, "savedItem");
        }
        else {
            ItemDataUtils.setBoolean(stack, "hasStack", true);
            ItemDataUtils.setCompound(stack, "savedItem", save.func_77955_b(new NBTTagCompound()));
        }
    }
    
    public ItemStack getSavedItem(final ItemStack stack) {
        if (ItemDataUtils.getBoolean(stack, "hasStack")) {
            return new ItemStack(ItemDataUtils.getCompound(stack, "savedItem"));
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_77663_a(final ItemStack stacks, final World world, final Entity entity, final int j, final boolean flag) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
                final ItemStack itemStack = (ItemStack)player.field_71071_by.field_70462_a.get(i);
                if (!itemStack.func_190926_b() && itemStack.func_77973_b() == this) {
                    player.field_71071_by.field_70462_a.remove(i);
                }
            }
        }
    }
}
