// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.test;

import net.minecraftforge.fluids.FluidStack;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.IFluidTank;
import kotlin.Metadata;
import net.ndrei.teslacorelib.tileentities.ElectricMachine;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lnet/ndrei/teslacorelib/test/TeslaCoreFluidsTestEntity;", "Lnet/ndrei/teslacorelib/tileentities/ElectricMachine;", "()V", "lavaTank", "Lnet/minecraftforge/fluids/IFluidTank;", "outputTank", "tempTank", "waterTank", "initializeInventories", "", "performWork", "", "tesla-core-lib" })
public final class TeslaCoreFluidsTestEntity extends ElectricMachine
{
    private IFluidTank waterTank;
    private IFluidTank lavaTank;
    private IFluidTank tempTank;
    private IFluidTank outputTank;
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.waterTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Water Tank", EnumDyeColor.BLUE, 43, 25, FluidTankType.INPUT, (Function1)TeslaCoreFluidsTestEntity$initializeInventories.TeslaCoreFluidsTestEntity$initializeInventories$1.INSTANCE, (Function1)null, 128, (Object)null);
        this.lavaTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Lava Tank", EnumDyeColor.RED, 61, 25, FluidTankType.INPUT, (Function1)TeslaCoreFluidsTestEntity$initializeInventories.TeslaCoreFluidsTestEntity$initializeInventories$2.INSTANCE, (Function1)null, 128, (Object)null);
        this.tempTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Temp Tank", EnumDyeColor.LIME, 79, 25, FluidTankType.INPUT, (Function1)null, (Function1)null, 192, (Object)null);
        super.ensureFluidItems();
        this.outputTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Output Tank", EnumDyeColor.WHITE, 115, 25, FluidTankType.OUTPUT, (Function1)null, (Function1)null, 192, (Object)null);
    }
    
    @Override
    protected float performWork() {
        final IFluidTank[] array = new IFluidTank[3];
        final int n = 0;
        final IFluidTank waterTank = this.waterTank;
        if (waterTank == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waterTank");
        }
        array[n] = waterTank;
        final int n2 = 1;
        final IFluidTank lavaTank = this.lavaTank;
        if (lavaTank == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavaTank");
        }
        array[n2] = lavaTank;
        final int n3 = 2;
        final IFluidTank tempTank = this.tempTank;
        if (tempTank == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempTank");
        }
        array[n3] = tempTank;
        for (final IFluidTank it : array) {
            final Object element$iv = it;
            final FluidStack drained = it.drain(100, false);
            if (drained != null && drained.amount > 0) {
                final IFluidTank outputTank = this.outputTank;
                if (outputTank == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("outputTank");
                }
                final int filled = outputTank.fill(drained, false);
                if (filled > 0) {
                    final IFluidTank outputTank2 = this.outputTank;
                    if (outputTank2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("outputTank");
                    }
                    outputTank2.fill(it.drain(filled, true), true);
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }
    
    public TeslaCoreFluidsTestEntity() {
        super(-1);
    }
}
