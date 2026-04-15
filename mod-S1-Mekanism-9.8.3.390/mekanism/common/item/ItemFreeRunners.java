// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.integration.forgeenergy.ForgeEnergyItemWrapper;
import mekanism.common.integration.tesla.TeslaItemWrapper;
import mekanism.common.capabilities.ItemCapabilityWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import mekanism.common.integration.ic2.IC2ItemManager;
import ic2.api.item.IElectricItemManager;
import net.minecraft.util.math.MathHelper;
import mekanism.common.integration.redstoneflux.RFIntegration;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.render.ModelCustomArmor;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyContainerItem;
import ic2.api.item.ISpecialElectricItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.item.ItemArmor;

@Optional.InterfaceList({ @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2"), @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2") })
public class ItemFreeRunners extends ItemArmor implements IEnergizedItem, ISpecialElectricItem, IEnergyContainerItem
{
    public double MAX_ELECTRICITY;
    
    public ItemFreeRunners() {
        super(EnumHelper.addArmorMaterial("FRICTIONBOOTS", "frictionboots", 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187719_p, 0.0f), 0, EntityEquipmentSlot.FEET);
        this.MAX_ELECTRICITY = 64000.0;
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.FEET;
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "mekanism:render/NullArmor.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        final ModelCustomArmor model = ModelCustomArmor.INSTANCE;
        model.modelType = ModelCustomArmor.ArmorModel.FREERUNNERS;
        return model;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        list.add(EnumColor.AQUA + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack), this.getMaxEnergy(itemstack)));
        list.add(EnumColor.GREY + LangUtils.localize("tooltip.mode") + ": " + EnumColor.GREY + this.getMode(itemstack).getName());
    }
    
    public ItemStack getUnchargedItem() {
        return new ItemStack((Item)this);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        final ItemStack discharged = new ItemStack((Item)this);
        list.add((Object)discharged);
        final ItemStack charged = new ItemStack((Item)this);
        this.setEnergy(charged, ((IEnergizedItem)charged.func_77973_b()).getMaxEnergy(charged));
        list.add((Object)charged);
    }
    
    public double getEnergy(final ItemStack itemStack) {
        return ItemDataUtils.getDouble(itemStack, "energyStored");
    }
    
    public void setEnergy(final ItemStack itemStack, final double amount) {
        ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
    }
    
    public double getMaxEnergy(final ItemStack itemStack) {
        return this.MAX_ELECTRICITY;
    }
    
    public double getMaxTransfer(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) * 0.005;
    }
    
    public boolean canReceive(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) - this.getEnergy(itemStack) > 0.0;
    }
    
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canReceive(theItem)) {
            final double energyNeeded = this.getMaxEnergy(theItem) - this.getEnergy(theItem);
            final double toReceive = Math.min(RFIntegration.fromRF(energy), energyNeeded);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) + toReceive);
            }
            return RFIntegration.toRF(toReceive);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canSend(theItem)) {
            final double energyRemaining = this.getEnergy(theItem);
            final double toSend = Math.min(RFIntegration.fromRF(energy), energyRemaining);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) - toSend);
            }
            return RFIntegration.toRF(toSend);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getEnergy(theItem));
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getMaxEnergy(theItem));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getEnergy(stack) / this.getMaxEnergy(stack);
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    @Optional.Method(modid = "ic2")
    public IElectricItemManager getManager(final ItemStack itemStack) {
        return (IElectricItemManager)IC2ItemManager.getManager(this);
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingAttackEvent event) {
        final EntityLivingBase base = event.getEntityLiving();
        final ItemStack stack = base.func_184582_a(EntityEquipmentSlot.FEET);
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFreeRunners) {
            final ItemFreeRunners boots = (ItemFreeRunners)stack.func_77973_b();
            if (boots.getMode(stack) == FreeRunnerMode.NORMAL && boots.getEnergy(stack) > 0.0 && event.getSource() == DamageSource.field_76379_h) {
                boots.setEnergy(stack, boots.getEnergy(stack) - event.getAmount() * 50.0f);
                event.setCanceled(true);
            }
        }
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ItemCapabilityWrapper(stack, new ItemCapabilityWrapper.ItemCapability[] { new TeslaItemWrapper(), new ForgeEnergyItemWrapper() });
    }
    
    public FreeRunnerMode getMode(final ItemStack itemStack) {
        return FreeRunnerMode.values()[ItemDataUtils.getInt(itemStack, "mode")];
    }
    
    public void setMode(final ItemStack itemStack, final FreeRunnerMode mode) {
        ItemDataUtils.setInt(itemStack, "mode", mode.ordinal());
    }
    
    public void incrementMode(final ItemStack itemStack) {
        this.setMode(itemStack, this.getMode(itemStack).increment());
    }
    
    public enum FreeRunnerMode
    {
        NORMAL("tooltip.freerunner.regular", EnumColor.DARK_GREEN), 
        DISABLED("tooltip.freerunner.disabled", EnumColor.DARK_RED);
        
        private String unlocalized;
        private EnumColor color;
        
        private FreeRunnerMode(final String unlocalized, final EnumColor color) {
            this.unlocalized = unlocalized;
            this.color = color;
        }
        
        public FreeRunnerMode increment() {
            return (this.ordinal() < values().length - 1) ? values()[this.ordinal() + 1] : values()[0];
        }
        
        public String getName() {
            return this.color + LangUtils.localize(this.unlocalized);
        }
    }
}
