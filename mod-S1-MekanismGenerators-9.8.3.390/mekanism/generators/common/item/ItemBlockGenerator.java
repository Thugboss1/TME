// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.item;

import mekanism.common.integration.forgeenergy.ForgeEnergyItemWrapper;
import mekanism.common.integration.tesla.TeslaItemWrapper;
import mekanism.common.capabilities.ItemCapabilityWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.config.MekanismConfig;
import java.util.UUID;
import mekanism.common.integration.ic2.IC2ItemManager;
import ic2.api.item.IElectricItemManager;
import mekanism.common.integration.redstoneflux.RFIntegration;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.base.ISustainedData;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import mekanism.common.security.ISecurityTile;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.SecurityUtils;
import mekanism.client.MekanismClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Optional;
import mekanism.common.security.ISecurityItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.ISustainedInventory;
import ic2.api.item.ISpecialElectricItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.item.ItemBlock;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2") })
public class ItemBlockGenerator extends ItemBlock implements IEnergizedItem, ISpecialElectricItem, ISustainedInventory, ISustainedTank, IEnergyContainerItem, ISecurityItem
{
    public Block metaBlock;
    
    public ItemBlockGenerator(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(stack);
        if (type != null && type.maxEnergy == -1.0) {
            return 64;
        }
        return 1;
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack itemstack) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(itemstack);
        if (generatorType == null) {
            return "KillMe!";
        }
        return this.func_77658_a() + "." + generatorType.getBlockName();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(itemstack);
        if (type == null) {
            return;
        }
        if (type.maxEnergy > -1.0) {
            if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
                list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
                list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.and") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.modeSwitchKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDesc") + ".");
            }
            else if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.modeSwitchKey)) {
                if (this.hasSecurity(itemstack)) {
                    list.add(SecurityUtils.getOwnerDisplay((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (String)MekanismClient.clientUUIDMap.get(this.getOwnerUUID(itemstack))));
                    list.add(EnumColor.GREY + LangUtils.localize("gui.security") + ": " + SecurityUtils.getSecurityDisplay(itemstack, Side.CLIENT));
                    if (SecurityUtils.isOverridden(itemstack, Side.CLIENT)) {
                        list.add(EnumColor.RED + "(" + LangUtils.localize("gui.overridden") + ")");
                    }
                }
                list.add(EnumColor.BRIGHT_GREEN + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack), this.getMaxEnergy(itemstack)));
                if (this.hasTank(itemstack) && this.getFluidStack(itemstack) != null) {
                    list.add(EnumColor.PINK + FluidRegistry.getFluidName(this.getFluidStack(itemstack)) + ": " + EnumColor.GREY + this.getFluidStack(itemstack).amount + "mB");
                }
                list.add(EnumColor.AQUA + LangUtils.localize("tooltip.inventory") + ": " + EnumColor.GREY + LangUtils.transYesNo(this.getInventory(itemstack) != null && this.getInventory(itemstack).func_74745_c() != 0));
            }
            else {
                list.addAll(MekanismUtils.splitTooltip(type.getDescription(), itemstack));
            }
        }
        else if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(type.getDescription(), itemstack));
        }
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        boolean place = true;
        final Block block = world.func_180495_p(pos).func_177230_c();
        Label_0203: {
            if (stack.func_77952_i() == BlockStateGenerator.GeneratorType.ADVANCED_SOLAR_GENERATOR.meta) {
                if (!block.func_176200_f((IBlockAccess)world, pos) || !world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
                    return false;
                }
                for (int xPos = -1; xPos <= 1; ++xPos) {
                    for (int zPos = -1; zPos <= 1; ++zPos) {
                        if (!world.func_175623_d(pos.func_177982_a(xPos, 2, zPos)) || pos.func_177956_o() + 2 > 255) {
                            place = false;
                            break Label_0203;
                        }
                    }
                }
            }
            else if (stack.func_77952_i() == BlockStateGenerator.GeneratorType.WIND_GENERATOR.meta) {
                if (!block.func_176200_f((IBlockAccess)world, pos)) {
                    return false;
                }
                for (int yPos = 1; yPos <= 4; ++yPos) {
                    if (!world.func_175623_d(pos.func_177982_a(0, yPos, 0)) || pos.func_177956_o() + yPos > 255) {
                        place = false;
                        break;
                    }
                }
            }
        }
        if (place && super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state)) {
            final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
            if (tileEntity instanceof ISecurityTile) {
                final ISecurityTile security = (ISecurityTile)tileEntity;
                security.getSecurity().setOwnerUUID(this.getOwnerUUID(stack));
                if (this.hasSecurity(stack)) {
                    security.getSecurity().setMode(this.getSecurity(stack));
                }
                if (this.getOwnerUUID(stack) == null) {
                    security.getSecurity().setOwnerUUID(player.func_110124_au());
                }
            }
            if (tileEntity instanceof TileEntityElectricBlock) {
                ((TileEntityElectricBlock)tileEntity).electricityStored = this.getEnergy(stack);
            }
            if (tileEntity instanceof ISustainedInventory) {
                ((ISustainedInventory)tileEntity).setInventory(this.getInventory(stack), new Object[0]);
            }
            if (tileEntity instanceof ISustainedData && stack.func_77978_p() != null) {
                ((ISustainedData)tileEntity).readSustainedData(stack);
            }
            if (tileEntity instanceof ISustainedTank && this.hasTank(stack) && this.getFluidStack(stack) != null) {
                ((ISustainedTank)tileEntity).setFluidStack(this.getFluidStack(stack), new Object[] { stack });
            }
            return true;
        }
        return false;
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
    
    public void setFluidStack(final FluidStack fluidStack, final Object... data) {
        if (data[0] instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)data[0];
            if (fluidStack == null || fluidStack.amount == 0) {
                ItemDataUtils.removeData(itemStack, "fluidTank");
            }
            else {
                ItemDataUtils.setCompound(itemStack, "fluidTank", fluidStack.writeToNBT(new NBTTagCompound()));
            }
        }
    }
    
    public FluidStack getFluidStack(final Object... data) {
        if (!(data[0] instanceof ItemStack)) {
            return null;
        }
        final ItemStack itemStack = (ItemStack)data[0];
        if (!ItemDataUtils.hasData(itemStack, "fluidTank")) {
            return null;
        }
        return FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "fluidTank"));
    }
    
    public boolean hasTank(final Object... data) {
        return data[0] instanceof ItemStack && ((ItemStack)data[0]).func_77973_b() instanceof ISustainedTank && ((ItemStack)data[0]).func_77952_i() == 2;
    }
    
    public double getEnergy(final ItemStack itemStack) {
        return ItemDataUtils.getDouble(itemStack, "energyStored");
    }
    
    public void setEnergy(final ItemStack itemStack, final double amount) {
        ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
    }
    
    public double getMaxEnergy(final ItemStack itemStack) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(itemStack);
        return (generatorType != null) ? generatorType.maxEnergy : 0.0;
    }
    
    public double getMaxTransfer(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) * 0.005;
    }
    
    public boolean canReceive(final ItemStack itemStack) {
        return false;
    }
    
    public boolean canSend(final ItemStack itemStack) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(itemStack);
        return generatorType != null && generatorType.maxEnergy != -1.0;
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
    
    @Optional.Method(modid = "ic2")
    public IElectricItemManager getManager(final ItemStack itemStack) {
        return (IElectricItemManager)IC2ItemManager.getManager((IEnergizedItem)this);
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
            return;
        }
        ItemDataUtils.setString(stack, "ownerUUID", owner.toString());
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
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(stack);
        return type != null && type.hasModel;
    }
    
    public boolean hasOwner(final ItemStack stack) {
        return this.hasSecurity(stack);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ItemCapabilityWrapper(stack, new ItemCapabilityWrapper.ItemCapability[] { (ItemCapabilityWrapper.ItemCapability)new TeslaItemWrapper(), (ItemCapabilityWrapper.ItemCapability)new ForgeEnergyItemWrapper() });
    }
}
