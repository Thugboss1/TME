// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.tool.IUpgrade;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.IUpgradeableTool;

public abstract class ItemUpgradeableTool extends ItemInternalStorage implements IUpgradeableTool
{
    String upgradeType;
    
    public ItemUpgradeableTool(final String name, final int stackSize, final String upgradeType, final String... subNames) {
        super(name, stackSize, subNames);
        this.upgradeType = upgradeType;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return !OreDictionary.itemMatches(oldStack, newStack, true);
    }
    
    @Override
    public NBTTagCompound getUpgrades(final ItemStack stack) {
        return ItemNBTHelper.getTagCompound(stack, "upgrades");
    }
    
    @Override
    public void clearUpgrades(final ItemStack stack) {
        ItemNBTHelper.remove(stack, "upgrades");
    }
    
    @Override
    public void finishUpgradeRecalculation(final ItemStack stack) {
    }
    
    @Override
    public void recalculateUpgrades(final ItemStack stack) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            return;
        }
        this.clearUpgrades(stack);
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        final NBTTagCompound upgradeTag = this.getUpgradeBase(stack).func_74737_b();
        if (inv != null) {
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack u = inv.getStackInSlot(i);
                if (!u.func_190926_b() && u.func_77973_b() instanceof IUpgrade) {
                    final IUpgrade upg = (IUpgrade)u.func_77973_b();
                    if (upg.getUpgradeTypes(u).contains(this.upgradeType) && upg.canApplyUpgrades(stack, u)) {
                        upg.applyUpgrades(stack, u, upgradeTag);
                    }
                }
            }
            ItemNBTHelper.setTagCompound(stack, "upgrades", upgradeTag);
            this.finishUpgradeRecalculation(stack);
        }
    }
    
    public NBTTagCompound getUpgradeBase(final ItemStack stack) {
        return new NBTTagCompound();
    }
    
    @Override
    public boolean canTakeFromWorkbench(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void removeFromWorkbench(final EntityPlayer player, final ItemStack stack) {
    }
    
    @Override
    public abstract boolean canModify(final ItemStack p0);
    
    @Override
    public abstract Slot[] getWorkbenchSlots(final Container p0, final ItemStack p1);
}
