// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.util.helpers.ReconfigurableHelper;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.core.item.IEnchantableItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockCell extends ItemBlockTEBase implements IEnergyContainerItem, IEnchantableItem
{
    public ItemBlockCell(final BlockCore block) {
        super(block);
        this.func_77625_d(1);
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        ReconfigurableHelper.setFacing(stack, 3);
        ReconfigurableHelper.setSideCache(stack, TileCell.DEFAULT_SIDES);
        RedstoneControlHelper.setControl(stack, IRedstoneControl.ControlMode.DISABLED);
        EnergyHelper.setDefaultEnergyTag(stack, 0);
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        stack.func_77978_p().func_74768_a("Send", TileCell.SEND[level]);
        stack.func_77978_p().func_74768_a("Recv", TileCell.RECV[level]);
        return stack;
    }
    
    public ItemStack setCreativeTag(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, 4);
        }
        ReconfigurableHelper.setSideCache(stack, TileCell.CREATIVE_SIDES);
        EnergyHelper.setDefaultEnergyTag(stack, TileCell.CAPACITY[4]);
        stack.func_77978_p().func_74757_a("Creative", true);
        return stack;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "tile.thermalexpansion.storage.cell.name";
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        SecurityHelper.addOwnerInformation(stack, (List)tooltip);
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        SecurityHelper.addAccessInformation(stack, (List)tooltip);
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.storage.cell"));
        if (this.isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": 1.21G RF");
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        }
        tooltip.add(StringHelper.localize("info.cofh.send") + "/" + StringHelper.localize("info.cofh.receive") + ": " + StringHelper.formatNumber((long)stack.func_77978_p().func_74762_e("Send")) + "/" + StringHelper.formatNumber((long)stack.func_77978_p().func_74762_e("Recv")) + " RF/t");
        RedstoneControlHelper.addRSControlInformation(stack, (List)tooltip);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || !ItemHelper.areItemStacksEqualIgnoreTags(oldStack, newStack, new String[] { "Energy" }));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !this.isCreative(stack);
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 13635600;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack);
        }
        return MathHelper.clamp(1.0 - stack.func_77978_p().func_74762_e("Energy") / (double)this.getMaxEnergyStored(stack), 0.0, 1.0);
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (this.isCreative(container)) {
            return 0;
        }
        final int level = this.getLevel(container);
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int receive = Math.min(maxReceive, Math.min(this.getMaxEnergyStored(container) - stored, TileCell.RECV[level]));
        if (!simulate) {
            stored += receive;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return receive;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (this.isCreative(container)) {
            return Math.min(maxExtract, TileCell.SEND[4]);
        }
        final int level = this.getLevel(container);
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int extract = Math.min(maxExtract, Math.min(stored, TileCell.SEND[level]));
        if (!simulate) {
            stored -= extract;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return extract;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container);
        }
        return Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return TileCell.getMaxCapacity(this.getLevel(container), EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container));
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
}
