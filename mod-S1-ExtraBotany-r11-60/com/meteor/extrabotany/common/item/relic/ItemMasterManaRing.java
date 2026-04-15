// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import baubles.api.BaubleType;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaTooltipDisplay;
import vazkii.botania.api.mana.IManaItem;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemBaubleRelic;

public class ItemMasterManaRing extends ItemBaubleRelic implements IManaItem, IManaTooltipDisplay
{
    protected static final int MAX_MANA = 5000000;
    private static final String TAG_MANA = "mana";
    
    public ItemMasterManaRing() {
        this("mastermanaring");
    }
    
    public ItemMasterManaRing(final String name) {
        super(name);
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.RING;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            stacks.add((Object)new ItemStack((Item)this));
            final ItemStack full = new ItemStack((Item)this);
            setMana(full, this.getMaxMana(full));
            stacks.add((Object)full);
        }
    }
    
    public int getMana(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    public int getMaxMana(final ItemStack stack) {
        return 4999999;
    }
    
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, this.getMaxMana(stack)));
    }
    
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
    }
    
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
    }
    
    public boolean isNoExport(final ItemStack stack) {
        return false;
    }
    
    public float getManaFractionForDisplay(final ItemStack stack) {
        return this.getMana(stack) / (float)this.getMaxMana(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getManaFractionForDisplay(stack);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return MathHelper.func_181758_c(1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            this.updateRelic(stack, player);
            if (this.getMana(stack) == 4999999) {
                ExtraBotanyAPI.unlockAdvancement(player, LibAdvancements.MASTER_MANA_RING_FILL_ID);
            }
        }
    }
}
