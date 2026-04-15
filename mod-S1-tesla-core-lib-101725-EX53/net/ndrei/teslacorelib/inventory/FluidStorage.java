// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ndrei.teslacorelib.utils.FluidextensionsKt;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.function.Predicate;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.Fluid;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import java.util.ArrayList;
import kotlin.TypeCastException;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import com.google.common.collect.Lists;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.IFluidTank;
import java.util.List;
import kotlin.Metadata;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.fluids.capability.IFluidHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 02\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00010B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u000e\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0007J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000bH\u0016J$\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010 H\u0002J\u001c\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u000bH\u0016J\u001a\u0010%\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u000e\u0010'\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0002\u0010+J\u0011\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070)¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0007J\b\u0010.\u001a\u00020\u0003H\u0016J\u0006\u0010/\u001a\u00020\u0013R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u00061" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/FluidStorage;", "Lnet/minecraftforge/fluids/capability/IFluidHandler;", "Lnet/minecraftforge/common/util/INBTSerializable;", "Lnet/minecraft/nbt/NBTTagCompound;", "()V", "tanks", "", "Lnet/minecraftforge/fluids/IFluidTank;", "getTanks", "()Ljava/util/List;", "acceptsFluidFrom", "", "bucket", "Lnet/minecraft/item/ItemStack;", "addTank", "Lnet/ndrei/teslacorelib/inventory/FilteredFluidTank;", "acceptedFluid", "Lnet/minecraftforge/fluids/Fluid;", "capacity", "", "Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;", "tank", "color", "Lnet/minecraft/item/EnumDyeColor;", "name", "", "boundingBox", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "", "deserializeNBT", "nbt", "drain", "Lnet/minecraftforge/fluids/FluidStack;", "maxDrain", "doDrain", "filter", "resource", "fill", "doFill", "fillFluidFrom", "getTankProperties", "", "Lnet/minecraftforge/fluids/capability/IFluidTankProperties;", "()[Lnet/minecraftforge/fluids/capability/IFluidTankProperties;", "()[Lnet/minecraftforge/fluids/IFluidTank;", "removeTank", "serializeNBT", "tankCount", "Companion", "tesla-core-lib" })
public class FluidStorage implements IFluidHandler, INBTSerializable<NBTTagCompound>
{
    @NotNull
    private final List<IFluidTank> tanks;
    public static final Companion Companion;
    
    @NotNull
    protected final List<IFluidTank> getTanks() {
        return this.tanks;
    }
    
    @NotNull
    public IFluidTankProperties[] getTankProperties() {
        final ArrayList list = Lists.newArrayList();
        for (final IFluidTank tank : this.tanks) {
            boolean canDrain = true;
            boolean canFill = true;
            if (tank instanceof IFilteredFluidTank) {
                canDrain = ((IFilteredFluidTank)tank).canDrain();
                canFill = ((IFilteredFluidTank)tank).canFill();
            }
            list.add(new FluidTankProperties(tank.getFluid(), tank.getCapacity(), canFill, canDrain));
        }
        final ArrayList list2 = list;
        Intrinsics.checkExpressionValueIsNotNull((Object)list2, "list");
        final Collection collection;
        final Collection $receiver$iv = collection = list2;
        if (collection == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
        }
        final Collection thisCollection$iv = collection;
        final IFluidTankProperties[] array = thisCollection$iv.toArray(new IFluidTankProperties[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return array;
    }
    
    public int fill(@Nullable final FluidStack resource, final boolean doFill) {
        if (resource == null) {
            return 0;
        }
        final FluidStack source = resource.copy();
        int used = 0;
        for (final IFluidTank tank : this.tanks) {
            Label_0091: {
                if (tank instanceof IFilteredFluidTank) {
                    if (!((IFilteredFluidTank)tank).canFill()) {
                        continue;
                    }
                    final IFilteredFluidTank filteredFluidTank = (IFilteredFluidTank)tank;
                    final FluidStack fluidStack = source;
                    Intrinsics.checkExpressionValueIsNotNull((Object)fluidStack, "source");
                    if (!filteredFluidTank.acceptsFluid(fluidStack)) {
                        continue;
                    }
                    break Label_0091;
                    continue;
                }
            }
            final int amount = tank.fill(source, doFill);
            used += Math.min(amount, source.amount);
            if (source.amount <= amount) {
                break;
            }
            final FluidStack fluidStack2 = source;
            fluidStack2.amount -= amount;
        }
        return used;
    }
    
    @Nullable
    public FluidStack drain(@Nullable final FluidStack resource, final boolean doDrain) {
        if (resource == null) {
            return null;
        }
        return this.drain(resource.amount, doDrain, resource);
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return this.drain(maxDrain, doDrain, null);
    }
    
    private final FluidStack drain(final int maxDrain, final boolean doDrain, final FluidStack filter) {
        FluidStack currentFilter = filter;
        FluidStack fluid = (currentFilter == null) ? null : currentFilter.copy();
        if (fluid != null) {
            fluid.amount = 0;
        }
        for (final IFluidTank tank : this.tanks) {
            if (tank instanceof IFilteredFluidTank && !((IFilteredFluidTank)tank).canDrain()) {
                continue;
            }
            final FluidStack fluid2 = tank.getFluid();
            if (fluid2 == null) {
                continue;
            }
            final FluidStack contained = fluid2;
            if (currentFilter != null && !contained.isFluidEqual(currentFilter)) {
                continue;
            }
            final FluidStack drain = tank.drain(maxDrain - ((fluid == null) ? 0 : fluid.amount), doDrain);
            if (drain == null) {
                continue;
            }
            final FluidStack drained = drain;
            if (fluid == null) {
                fluid = drained.copy();
                if (currentFilter == null) {
                    currentFilter = fluid;
                }
            }
            else {
                final FluidStack fluidStack = fluid;
                fluidStack.amount += drained.amount;
            }
            if (fluid != null && fluid.amount >= maxDrain) {
                break;
            }
        }
        return (fluid != null && fluid.amount == 0) ? null : fluid;
    }
    
    @NotNull
    public final IFluidTank[] getTanks() {
        final Collection collection;
        final Collection $receiver$iv = collection = this.tanks;
        if (collection == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
        }
        final Collection thisCollection$iv = collection;
        final IFluidTank[] array = thisCollection$iv.toArray(new IFluidTank[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return array;
    }
    
    public final void addTank(@NotNull final IFluidTank tank) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        this.tanks.add(tank);
    }
    
    @NotNull
    public final FilteredFluidTank addTank(@NotNull final Fluid acceptedFluid, final int capacity) {
        Intrinsics.checkParameterIsNotNull((Object)acceptedFluid, "acceptedFluid");
        final FilteredFluidTank tank = new FilteredFluidTank(acceptedFluid, (IFluidTank)new FluidTank(capacity));
        this.addTank((IFluidTank)tank);
        return tank;
    }
    
    @NotNull
    public final ColoredFluidHandler addTank(@NotNull final Fluid acceptedFluid, @NotNull final IFluidTank tank, @NotNull final EnumDyeColor color, @NotNull final String name, @NotNull final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)acceptedFluid, "acceptedFluid");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        final ColoredFluidHandler colored = new ColoredFluidHandler(acceptedFluid, tank, color, name, boundingBox);
        this.addTank((IFluidTank)colored);
        return colored;
    }
    
    public final void removeTank(@NotNull final IFluidTank tank) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        this.tanks.removeIf((Predicate<? super Object>)new FluidStorage$removeTank.FluidStorage$removeTank$1(tank));
    }
    
    @NotNull
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (final IFluidTank rawTank : this.tanks) {
            IFluidTank fluidTank;
            if (!((fluidTank = rawTank) instanceof FilteredFluidTank)) {
                fluidTank = null;
            }
            final FilteredFluidTank filteredFluidTank = (FilteredFluidTank)fluidTank;
            IFluidTank innerTank;
            if (filteredFluidTank == null || (innerTank = filteredFluidTank.getInnerTank()) == null) {
                innerTank = rawTank;
            }
            final IFluidTank tank = innerTank;
            NBTTagCompound tankNbt;
            if (tank instanceof ISerializableFluidTank) {
                final NBTBase serializeNBT = ((ISerializableFluidTank)tank).serializeNBT();
                Intrinsics.checkExpressionValueIsNotNull((Object)serializeNBT, "tank.serializeNBT()");
                tankNbt = (NBTTagCompound)serializeNBT;
            }
            else {
                tankNbt = new NBTTagCompound();
                final FluidStack fluid = tank.getFluid();
                if (fluid != null) {
                    fluid.writeToNBT(tankNbt);
                }
                else {
                    tankNbt.func_74757_a("_empty", true);
                }
            }
            list.func_74742_a((NBTBase)tankNbt);
        }
        nbt.func_74782_a("tanks", (NBTBase)list);
        return nbt;
    }
    
    public void deserializeNBT(@NotNull final NBTTagCompound nbt) {
        Intrinsics.checkParameterIsNotNull((Object)nbt, "nbt");
        final NBTTagList list = nbt.func_150297_b("tanks", 9) ? nbt.func_150295_c("tanks", 10) : null;
        if (list != null) {
            for (int index = 0; index < list.func_74745_c() && index < this.tanks.size(); ++index) {
                IFluidTank tank = this.tanks.get(index);
                if (tank instanceof FilteredFluidTank) {
                    tank = ((FilteredFluidTank)tank).getInnerTank();
                }
                final NBTTagCompound tankNbt = list.func_150305_b(index);
                if (tank instanceof ISerializableFluidTank) {
                    ((ISerializableFluidTank)tank).deserializeNBT((NBTBase)tankNbt);
                }
                else {
                    final FluidStack fluid = tankNbt.func_74764_b("_empty") ? null : FluidStack.loadFluidStackFromNBT(tankNbt);
                    if (tank.getFluidAmount() > 0) {
                        tank.drain(tank.getFluidAmount(), true);
                    }
                    if (fluid != null) {
                        final int filled = tank.fill(fluid, true);
                        if (filled != fluid.amount) {
                            TeslaCoreLib.INSTANCE.getLogger().warn("FluidTank deserialized fluid wasn't totally put into tank: " + fluid.toString());
                        }
                    }
                }
            }
        }
    }
    
    public final int tankCount() {
        return this.tanks.size();
    }
    
    public final boolean acceptsFluidFrom(@NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        return FluidextensionsKt.canFillFrom(this.tanks, bucket);
    }
    
    @NotNull
    public final ItemStack fillFluidFrom(@NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        return FluidextensionsKt.fillFrom(this.tanks, bucket);
    }
    
    public FluidStorage() {
        this.tanks = new ArrayList<IFluidTank>();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/FluidStorage$Companion;", "", "()V", "isSameTank", "", "a", "Lnet/minecraftforge/fluids/IFluidTank;", "b", "tesla-core-lib" })
    public static final class Companion
    {
        private final boolean isSameTank(final IFluidTank a, final IFluidTank b) {
            return Intrinsics.areEqual((Object)a, (Object)b) || (a != null && b != null && b instanceof IFluidTankWrapper && FluidStorage.Companion.isSameTank(a, ((IFluidTankWrapper)b).getInnerTank()));
        }
        
        private Companion() {
        }
    }
}
