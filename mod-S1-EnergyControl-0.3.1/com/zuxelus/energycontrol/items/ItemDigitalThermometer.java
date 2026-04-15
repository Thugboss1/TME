// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import ic2.api.reactor.IReactor;
import net.minecraft.entity.player.EntityPlayer;
import ic2.api.item.ElectricItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import ic2.api.item.IElectricItem;

@Optional.Interface(modid = "ic2", iface = "ic2.api.item.IElectricItem")
public class ItemDigitalThermometer extends ItemThermometer implements IElectricItem
{
    protected static final int CAPACITY = 12000;
    protected static final int TRANSFER_LIMIT = 250;
    
    public ItemDigitalThermometer() {
        this.func_77656_e(13);
        this.func_77627_a(true);
    }
    
    @Override
    protected boolean canTakeDamage(final ItemStack itemstack, int i) {
        i *= 50;
        return ElectricItem.manager.discharge(itemstack, (double)i, Integer.MAX_VALUE, true, false, true) == i;
    }
    
    @Override
    protected void messagePlayer(final EntityPlayer player, final IReactor reactor) {
        final int heat = reactor.getHeat();
        final int maxHeat = reactor.getMaxHeat();
        player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.ec.ThermoDigital", new Object[] { heat, maxHeat * 50 / 100, maxHeat * 85 / 100 }));
    }
    
    @Override
    protected void damage(final ItemStack stack, final int i, final EntityPlayer player) {
        ElectricItem.manager.use(stack, (double)(50 * i), (EntityLivingBase)player);
    }
    
    public boolean canProvideEnergy(final ItemStack stack) {
        return false;
    }
    
    public double getMaxCharge(final ItemStack stack) {
        return 12000.0;
    }
    
    public int getTier(final ItemStack stack) {
        return 1;
    }
    
    public double getTransferLimit(final ItemStack stack) {
        return 250.0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        items.add((Object)CrossModLoader.getCrossMod("ic2").getChargedStack(new ItemStack((Item)this, 1)));
        items.add((Object)new ItemStack((Item)this, 1, this.func_77612_l()));
    }
}
