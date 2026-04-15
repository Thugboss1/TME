// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fluids.capability.wrappers.BlockLiquidWrapper;
import net.minecraftforge.fluids.capability.wrappers.FluidBlockWrapper;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FluidEnergyAccessPoint
{
    World world;
    BlockPos pos;
    
    public FluidEnergyAccessPoint(final World world, final BlockPos pos) {
        this.world = world;
        this.pos = pos;
    }
    
    public static FluidEnergyAccessPoint create(final World world, final BlockPos pos) {
        return new FluidEnergyAccessPoint(world, pos);
    }
    
    public List<IEnergyStorage> findFEAcceptors() {
        final List<IEnergyStorage> list = new ArrayList<IEnergyStorage>();
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos apos = this.pos.func_177972_a(face);
            final TileEntity tile = this.world.func_175625_s(apos);
            if (tile != null && tile.hasCapability(CapabilityEnergy.ENERGY, face.func_176734_d())) {
                list.add((IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, face.func_176734_d()));
            }
        }
        list.removeIf(es -> es == null || !es.canReceive());
        return list;
    }
    
    public List<IFluidHandler> findFLAcceptors(final FluidStack fluid) {
        final List<IFluidHandler> list = new ArrayList<IFluidHandler>();
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos apos = this.pos.func_177972_a(face);
            final IFluidHandler ifh = FluidUtil.getFluidHandler(this.world, apos, face.func_176734_d());
            if (!(ifh instanceof FluidBlockWrapper)) {
                if (!(ifh instanceof BlockLiquidWrapper)) {
                    if (ifh != null && FluidHelper.canAccept(ifh, fluid)) {
                        list.add(ifh);
                    }
                }
            }
        }
        return list;
    }
    
    public int emitFluid(final FluidStack fluid) {
        if (fluid == null) {
            return 0;
        }
        final List<IFluidHandler> list = this.findFLAcceptors(fluid);
        if (list.isEmpty()) {
            return 0;
        }
        int per = fluid.amount / list.size();
        int quant = 0;
        for (int i = 0; i < list.size(); ++i) {
            final IFluidHandler ies = list.get(i);
            final int accepted = ies.fill(fluid.copy(), true);
            fluid.amount -= accepted;
            if (accepted < per && i != list.size() - 1) {
                per = fluid.amount / (list.size() - i - 1);
            }
            quant += accepted;
        }
        return quant;
    }
    
    public int emitEnergy(int FE) {
        final List<IEnergyStorage> list = this.findFEAcceptors();
        if (list.isEmpty()) {
            return 0;
        }
        final int ffe = FE;
        int per = FE / list.size();
        int quant = 0;
        for (int i = 0; i < list.size(); ++i) {
            final IEnergyStorage ies = list.get(i);
            final int accepted = ies.receiveEnergy(per, false);
            FE -= accepted;
            if (accepted < per && i != list.size() - 1) {
                per = FE / (list.size() - i - 1);
            }
            quant += accepted;
        }
        return quant;
    }
}
