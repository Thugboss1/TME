// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.Config;

public class ItemGraphiteElectrode extends ItemIEBase
{
    public static int electrodeMaxDamage;
    
    public ItemGraphiteElectrode() {
        super("graphite_electrode", 16, new String[0]);
        ItemGraphiteElectrode.electrodeMaxDamage = Config.IEConfig.Machines.arcfurnace_electrodeDamage;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final float integrity = 100.0f - (float)this.getDurabilityForDisplay(stack) * 100.0f;
        list.add(String.format("%s %.2f %%", I18n.func_135052_a("desc.immersiveengineering.info.electrodeIntegrity", new Object[0]), integrity));
        if (super.getDamage(stack) != 0) {
            list.add("This item is deprecated. Hold it in your inventory to update it.");
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity ent, final int slot, final boolean hand) {
        if (ent instanceof EntityPlayer && super.getDamage(stack) != 0) {
            final ItemStack fixed = new ItemStack((Item)this);
            ItemNBTHelper.setInt(fixed, "graphDmg", stack.func_77952_i());
            ((EntityPlayer)ent).field_71071_by.func_70299_a(slot, fixed);
        }
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "graphDmg") / (double)ItemGraphiteElectrode.electrodeMaxDamage;
    }
    
    public int getMaxDamage(final ItemStack stack) {
        return ItemGraphiteElectrode.electrodeMaxDamage;
    }
    
    public boolean isDamaged(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "graphDmg") > 0;
    }
    
    public int getDamage(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "graphDmg");
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        ItemNBTHelper.setInt(stack, "graphDmg", damage);
    }
}
