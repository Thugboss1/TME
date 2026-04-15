// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import ic2.api.energy.EnergyNet;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemAFSU extends ItemBlock
{
    public ItemAFSU(final Block block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, (List)tooltip, flag);
        tooltip.add(I18n.func_135052_a("ic2.item.tooltip.PowerTier", new Object[] { 5 }));
        tooltip.add(String.format("%s %.0f %s %s %d M %s", I18n.func_135052_a("ic2.item.tooltip.Output", new Object[0]), EnergyNet.instance.getPowerFromTier(5), I18n.func_135052_a("ic2.generic.text.EUt", new Object[0]), I18n.func_135052_a("ic2.item.tooltip.Capacity", new Object[0]), 400, I18n.func_135052_a("ic2.generic.text.EU", new Object[0])));
        tooltip.add(I18n.func_135052_a("ic2.item.tooltip.Store", new Object[0]) + " " + (long)ItemStackHelper.getTagCompound(stack).func_74769_h("energy") + " " + I18n.func_135052_a("ic2.generic.text.EU", new Object[0]));
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public void func_77622_d(final ItemStack stack, final World world, final EntityPlayer player) {
        final NBTTagCompound tag = new NBTTagCompound();
        stack.func_77982_d(tag);
        tag.func_74780_a("energy", 0.0);
    }
}
