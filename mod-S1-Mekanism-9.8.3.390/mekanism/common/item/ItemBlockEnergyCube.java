// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.integration.forgeenergy.ForgeEnergyItemWrapper;
import mekanism.common.integration.tesla.TeslaItemWrapper;
import mekanism.common.capabilities.ItemCapabilityWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.config.MekanismConfig;
import mekanism.common.security.ISecurityTile;
import java.util.UUID;
import mekanism.common.integration.ic2.IC2ItemManager;
import ic2.api.item.IElectricItemManager;
import net.minecraft.util.math.MathHelper;
import mekanism.common.integration.redstoneflux.RFIntegration;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.tier.BaseTier;
import mekanism.common.util.ItemDataUtils;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.tile.TileEntityEnergyCube;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.SecurityUtils;
import mekanism.client.MekanismClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import mekanism.common.tier.EnergyCubeTier;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Optional;
import mekanism.common.base.ITierItem;
import mekanism.common.security.ISecurityItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import mekanism.common.base.ISustainedInventory;
import ic2.api.item.ISpecialElectricItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.item.ItemBlock;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2") })
public class ItemBlockEnergyCube extends ItemBlock implements IEnergizedItem, ISpecialElectricItem, ISustainedInventory, IEnergyContainerItem, ISecurityItem, ITierItem
{
    public Block metaBlock;
    
    public ItemBlockEnergyCube(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.setNoRepair();
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        list.add(EnumColor.BRIGHT_GREEN + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack)));
        list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(EnergyCubeTier.values()[this.getBaseTier(itemstack).ordinal()].getMaxEnergy()));
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
        }
        else {
            if (this.hasSecurity(itemstack)) {
                list.add(SecurityUtils.getOwnerDisplay((EntityPlayer)Minecraft.func_71410_x().field_71439_g, MekanismClient.clientUUIDMap.get(this.getOwnerUUID(itemstack))));
                list.add(EnumColor.GREY + LangUtils.localize("gui.security") + ": " + SecurityUtils.getSecurityDisplay(itemstack, Side.CLIENT));
                if (SecurityUtils.isOverridden(itemstack, Side.CLIENT)) {
                    list.add(EnumColor.RED + "(" + LangUtils.localize("gui.overridden") + ")");
                }
            }
            list.add(EnumColor.AQUA + LangUtils.localize("tooltip.inventory") + ": " + EnumColor.GREY + LangUtils.transYesNo(this.getInventory(itemstack) != null && this.getInventory(itemstack).func_74745_c() != 0));
        }
    }
    
    public ItemStack getUnchargedItem(final EnergyCubeTier tier) {
        final ItemStack stack = new ItemStack((Item)this);
        this.setBaseTier(stack, tier.getBaseTier());
        return stack;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack itemstack) {
        return LangUtils.localize("tile.EnergyCube" + this.getBaseTier(itemstack).getSimpleName() + ".name");
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        final boolean place = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
        if (place) {
            final TileEntityEnergyCube tileEntity = (TileEntityEnergyCube)world.func_175625_s(pos);
            tileEntity.tier = EnergyCubeTier.values()[this.getBaseTier(stack).ordinal()];
            tileEntity.electricityStored = this.getEnergy(stack);
            if (tileEntity.tier == EnergyCubeTier.CREATIVE) {
                tileEntity.configComponent.fillConfig(TransmissionType.ENERGY, (tileEntity.getEnergy() > 0.0) ? 2 : 1);
            }
            tileEntity.getSecurity().setOwnerUUID(this.getOwnerUUID(stack));
            if (this.hasSecurity(stack)) {
                tileEntity.getSecurity().setMode(this.getSecurity(stack));
            }
            if (this.getOwnerUUID(stack) == null) {
                tileEntity.getSecurity().setOwnerUUID(player.func_110124_au());
            }
            if (ItemDataUtils.hasData(stack, "sideDataStored")) {
                tileEntity.getConfig().read(ItemDataUtils.getDataMap(stack));
                tileEntity.getEjector().read(ItemDataUtils.getDataMap(stack));
            }
            tileEntity.setInventory(this.getInventory(stack), new Object[0]);
            if (!world.field_72995_K) {
                Mekanism.packetHandler.sendUpdatePacket(tileEntity);
            }
        }
        return place;
    }
    
    public BaseTier getBaseTier(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return BaseTier.BASIC;
        }
        return BaseTier.values()[itemstack.func_77978_p().func_74762_e("tier")];
    }
    
    public void setBaseTier(final ItemStack itemstack, final BaseTier tier) {
        if (!itemstack.func_77942_o()) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        itemstack.func_77978_p().func_74768_a("tier", tier.ordinal());
    }
    
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (data[0] instanceof ItemStack) {
            ItemDataUtils.setList((ItemStack)data[0], "Items", nbtTags);
        }
    }
    
    public NBTTagList getInventory(final Object... data) {
        if (data[0] instanceof ItemStack) {
            return ItemDataUtils.getList((ItemStack)data[0], "Items");
        }
        return null;
    }
    
    public double getEnergy(final ItemStack itemStack) {
        if (!itemStack.func_77942_o()) {
            return 0.0;
        }
        return ItemDataUtils.getDouble(itemStack, "energyStored");
    }
    
    public void setEnergy(final ItemStack itemStack, final double amount) {
        if (this.getBaseTier(itemStack) == BaseTier.CREATIVE && amount != Double.MAX_VALUE) {
            return;
        }
        ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
    }
    
    public double getMaxEnergy(final ItemStack itemStack) {
        return EnergyCubeTier.values()[this.getBaseTier(itemStack).ordinal()].getMaxEnergy();
    }
    
    public double getMaxTransfer(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) * 0.005;
    }
    
    public boolean canReceive(final ItemStack itemStack) {
        return true;
    }
    
    public boolean canSend(final ItemStack itemStack) {
        return true;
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
    
    public UUID getOwnerUUID(final ItemStack stack) {
        if (ItemDataUtils.hasData(stack, "ownerUUID")) {
            return UUID.fromString(ItemDataUtils.getString(stack, "ownerUUID"));
        }
        return null;
    }
    
    public void setOwnerUUID(final ItemStack stack, final UUID owner) {
        if (owner == null) {
            ItemDataUtils.removeData(stack, "ownerUUID");
        }
        else {
            ItemDataUtils.setString(stack, "ownerUUID", owner.toString());
        }
    }
    
    public ISecurityTile.SecurityMode getSecurity(final ItemStack stack) {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return ISecurityTile.SecurityMode.PUBLIC;
        }
        return ISecurityTile.SecurityMode.values()[ItemDataUtils.getInt(stack, "security")];
    }
    
    public void setSecurity(final ItemStack stack, final ISecurityTile.SecurityMode mode) {
        ItemDataUtils.setInt(stack, "security", mode.ordinal());
    }
    
    public boolean hasSecurity(final ItemStack stack) {
        return true;
    }
    
    public boolean hasOwner(final ItemStack stack) {
        return this.hasSecurity(stack);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ItemCapabilityWrapper(stack, new ItemCapabilityWrapper.ItemCapability[] { new TeslaItemWrapper(), new ForgeEnergyItemWrapper() });
    }
}
