// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.ndrei.teslacorelib.gui.FluidTankPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.EnumDyeColor;
import java.util.Iterator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.capabilities.inventory.ISidedItemHandlerConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import net.minecraftforge.fluids.IFluidTank;
import net.ndrei.teslacorelib.gui.IGuiContainerPiecesProvider;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010)\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ-\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0016J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;", "Lnet/ndrei/teslacorelib/inventory/FluidStorage;", "Lnet/minecraftforge/common/capabilities/ICapabilityProvider;", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;", "", "Lnet/minecraftforge/fluids/IFluidTank;", "sidedConfig", "Lnet/ndrei/teslacorelib/capabilities/inventory/ISidedItemHandlerConfig;", "tile", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "(Lnet/ndrei/teslacorelib/capabilities/inventory/ISidedItemHandlerConfig;Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;)V", "getCapability", "T", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "facing", "Lnet/minecraft/util/EnumFacing;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;", "getGuiContainerPieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "getTanksForSide", "", "hasCapability", "", "iterator", "", "tesla-core-lib" })
public final class SidedFluidHandler extends FluidStorage implements ICapabilityProvider, IGuiContainerPiecesProvider, Iterable<IFluidTank>, KMappedMarker
{
    private final ISidedItemHandlerConfig sidedConfig;
    private final SidedTileEntity tile;
    
    private final List<IFluidTank> getTanksForSide(final EnumFacing facing) {
        final ArrayList list = Lists.newArrayList();
        for (final IFluidTank tank : this.getTanks()) {
            if (tank instanceof ColoredFluidHandler) {
                final EnumDyeColor color = ((ColoredFluidHandler)tank).getColor();
                if (facing != null && !this.sidedConfig.isSideSet(color, facing)) {
                    continue;
                }
                list.add(tank);
            }
        }
        final ArrayList list2 = list;
        Intrinsics.checkExpressionValueIsNotNull((Object)list2, "list");
        return list2;
    }
    
    public boolean hasCapability(@NotNull final Capability<?> capability, @Nullable final EnumFacing facing) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final List tanks = this.getTanksForSide(facing);
            return tanks.size() > 0;
        }
        return false;
    }
    
    @Nullable
    public <T> T getCapability(@NotNull final Capability<T> capability, @Nullable final EnumFacing facing) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final List tanks = this.getTanksForSide(facing);
            final FluidStorage tempStorage = new FluidStorage();
            for (final IFluidTank tank : tanks) {
                tempStorage.addTank(tank);
            }
            return (T)tempStorage;
        }
        return null;
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final ArrayList list = Lists.newArrayList();
        for (final IFluidTank tank : this.getTanks()) {
            if (tank instanceof ColoredFluidHandler) {
                final BoundingRectangle box = ((ColoredFluidHandler)tank).getBoundingBox();
                if (box.isEmpty()) {
                    continue;
                }
                list.add(new FluidTankPiece(this.tile, ((ColoredFluidHandler)tank).getColor(), tank, box.getLeft(), box.getTop()));
            }
        }
        final ArrayList list2 = list;
        Intrinsics.checkExpressionValueIsNotNull((Object)list2, "list");
        return list2;
    }
    
    @NotNull
    public Iterator<IFluidTank> iterator() {
        return this.getTanks().iterator();
    }
    
    public SidedFluidHandler(@NotNull final ISidedItemHandlerConfig sidedConfig, @NotNull final SidedTileEntity tile) {
        Intrinsics.checkParameterIsNotNull((Object)sidedConfig, "sidedConfig");
        Intrinsics.checkParameterIsNotNull((Object)tile, "tile");
        this.sidedConfig = sidedConfig;
        this.tile = tile;
    }
}
