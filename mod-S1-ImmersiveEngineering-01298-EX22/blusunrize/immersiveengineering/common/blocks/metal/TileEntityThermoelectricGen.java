// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStaticLiquid;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.api.energy.ThermoelectricHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityThermoelectricGen extends TileEntityIEBase implements ITickable, IEBlockInterfaces.INeighbourChangeTile, EnergyHelper.IIEInternalFluxConnector
{
    private int energyOutput;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityThermoelectricGen() {
        this.energyOutput = -1;
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, null);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 1024L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x3FF)) {
            this.recalculateEnergyOutput();
        }
        if (!this.field_145850_b.field_72995_K && this.energyOutput > 0) {
            this.outputEnergy(this.energyOutput);
        }
    }
    
    public void outputEnergy(int amount) {
        for (final EnumFacing fd : EnumFacing.field_82609_l) {
            final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(fd));
            amount -= EnergyHelper.insertFlux(te, fd.func_176734_d(), amount, false);
        }
    }
    
    public void onNeighborBlockChange(final BlockPos pos) {
        this.recalculateEnergyOutput();
    }
    
    private void recalculateEnergyOutput() {
        int energy = 0;
        for (final EnumFacing fd : new EnumFacing[] { EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.WEST }) {
            if (!this.field_145850_b.func_175623_d(this.func_174877_v().func_177972_a(fd)) && !this.field_145850_b.func_175623_d(this.func_174877_v().func_177972_a(fd.func_176734_d()))) {
                final int temp0 = this.getTemperature(this.func_174877_v().func_177972_a(fd));
                final int temp2 = this.getTemperature(this.func_174877_v().func_177972_a(fd.func_176734_d()));
                if (temp0 > -1 && temp2 > -1) {
                    final int diff = Math.abs(temp0 - temp2);
                    energy += (int)(Math.sqrt(diff) / 2.0 * Config.IEConfig.Machines.thermoelectric_output);
                }
            }
        }
        this.energyOutput = ((energy == 0) ? -1 : energy);
    }
    
    int getTemperature(final BlockPos pos) {
        final Fluid f = this.getFluid(pos);
        if (f != null) {
            return f.getTemperature(this.field_145850_b, pos);
        }
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        return ThermoelectricHandler.getTemperature(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
    }
    
    Fluid getFluid(final BlockPos pos) {
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        final Block b = state.func_177230_c();
        Fluid f = FluidRegistry.lookupFluidForBlock(b);
        if (f == null && b instanceof BlockDynamicLiquid && b.func_176201_c(state) == 0) {
            if (state.func_185904_a().equals(Material.field_151586_h)) {
                f = FluidRegistry.WATER;
            }
            else if (state.func_185904_a().equals(Material.field_151587_i)) {
                f = FluidRegistry.LAVA;
            }
        }
        if (b instanceof IFluidBlock && !((IFluidBlock)b).canDrain(this.field_145850_b, pos)) {
            return null;
        }
        if (b instanceof BlockStaticLiquid && b.func_176201_c(state) != 0) {
            return null;
        }
        if (f == null) {
            return null;
        }
        return f;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyOutput = nbt.func_74762_e("enegyOutput");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("enegyOutput", this.energyOutput);
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(@Nullable final EnumFacing facing) {
        return IEEnums.SideConfig.OUTPUT;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        return this.wrapper;
    }
}
