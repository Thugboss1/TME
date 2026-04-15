// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.api.IEEnums;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityCapacitorLV extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IBlockOverlayText, IEBlockInterfaces.IConfigurableSides, IEBlockInterfaces.IComparatorOverride, IEBlockInterfaces.ITileDrop
{
    public IEEnums.SideConfig[] sideConfig;
    FluxStorage energyStorage;
    public int comparatorOutput;
    EnergyHelper.IEForgeEnergyWrapper[] wrappers;
    
    public TileEntityCapacitorLV() {
        this.sideConfig = new IEEnums.SideConfig[] { IEEnums.SideConfig.NONE, IEEnums.SideConfig.INPUT, IEEnums.SideConfig.NONE, IEEnums.SideConfig.NONE, IEEnums.SideConfig.NONE, IEEnums.SideConfig.NONE };
        this.energyStorage = new FluxStorage(this.getMaxStorage(), this.getMaxInput(), this.getMaxOutput());
        this.comparatorOutput = 0;
        this.wrappers = EnergyHelper.IEForgeEnergyWrapper.getDefaultWrapperArray(this);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            for (int i = 0; i < 6; ++i) {
                this.transferEnergy(i);
            }
            if (this.field_145850_b.func_82737_E() % 32L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x1F)) {
                final int i = this.scaleStoredEnergyTo(15);
                if (i != this.comparatorOutput) {
                    this.comparatorOutput = i;
                    this.field_145850_b.func_175666_e(this.func_174877_v(), this.func_145838_q());
                }
            }
        }
    }
    
    public int scaleStoredEnergyTo(final int scale) {
        return (int)(scale * (this.energyStorage.getEnergyStored() / (float)this.energyStorage.getMaxEnergyStored()));
    }
    
    protected void transferEnergy(final int side) {
        if (this.sideConfig[side] != IEEnums.SideConfig.OUTPUT) {
            return;
        }
        final EnumFacing fd = EnumFacing.func_82600_a(side);
        final BlockPos outPos = this.func_174877_v().func_177972_a(fd);
        final TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, outPos);
        final int out = Math.min(this.getMaxOutput(), this.energyStorage.getEnergyStored());
        this.energyStorage.modifyEnergyStored(-EnergyHelper.insertFlux(tileEntity, fd.func_176734_d(), out, false));
    }
    
    public IEEnums.SideConfig getSideConfig(final int side) {
        return this.sideConfig[side];
    }
    
    public boolean toggleSide(final int side, final EntityPlayer player) {
        this.sideConfig[side] = IEEnums.SideConfig.next(this.sideConfig[side]);
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
        return true;
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
    
    public int getMaxStorage() {
        return Config.IEConfig.Machines.capacitorLV_storage;
    }
    
    public int getMaxInput() {
        return Config.IEConfig.Machines.capacitorLV_input;
    }
    
    public int getMaxOutput() {
        return Config.IEConfig.Machines.capacitorLV_output;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        for (int i = 0; i < 6; ++i) {
            nbt.func_74768_a("sideConfig_" + i, this.sideConfig[i].ordinal());
        }
        this.energyStorage.writeToNBT(nbt);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        if (nbt.func_74764_b("sideConfig")) {
            final int[] old = nbt.func_74759_k("sideConfig");
            for (int i = 0; i < old.length; ++i) {
                this.sideConfig[i] = IEEnums.SideConfig.values()[old[i] + 1];
            }
        }
        else {
            for (int j = 0; j < 6; ++j) {
                this.sideConfig[j] = IEEnums.SideConfig.values()[nbt.func_74762_e("sideConfig_" + j)];
            }
        }
        this.energyStorage.readFromNBT(nbt);
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        if (facing == null) {
            return IEEnums.SideConfig.NONE;
        }
        return this.sideConfig[facing.ordinal()];
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing == null) {
            return null;
        }
        return this.wrappers[facing.ordinal()];
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (hammer && Config.IEConfig.colourblindSupport) {
            final IEEnums.SideConfig i = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.ordinal())];
            final IEEnums.SideConfig j = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.func_176734_d().ordinal())];
            return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.blockSide.facing", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectEnergy." + i, new Object[0]), I18n.func_135052_a("desc.immersiveengineering.info.blockSide.opposite", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectEnergy." + j, new Object[0]) };
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    public int getComparatorInputOverride() {
        return this.comparatorOutput;
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        if (this.energyStorage.getEnergyStored() > 0) {
            ItemNBTHelper.setInt(stack, "energyStorage", this.energyStorage.getEnergyStored());
        }
        for (int i = 0; i < 6; ++i) {
            ItemNBTHelper.setInt(stack, "sideConfig_" + i, this.sideConfig[i].ordinal());
        }
        return stack;
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "energyStorage")) {
            this.energyStorage.setEnergy(ItemNBTHelper.getInt(stack, "energyStorage"));
        }
        for (int i = 0; i < 6; ++i) {
            if (ItemNBTHelper.hasKey(stack, "sideConfig_" + i)) {
                this.sideConfig[i] = IEEnums.SideConfig.values()[ItemNBTHelper.getInt(stack, "sideConfig_" + i)];
            }
        }
    }
}
