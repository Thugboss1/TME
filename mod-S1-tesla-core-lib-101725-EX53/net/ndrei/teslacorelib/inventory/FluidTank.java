// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraft.nbt.NBTBase;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/FluidTank;", "Lnet/minecraftforge/fluids/FluidTank;", "Lnet/ndrei/teslacorelib/inventory/ISerializableFluidTank;", "capacity", "", "(I)V", "deserializeNBT", "", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "serializeNBT", "tesla-core-lib" })
public class FluidTank extends net.minecraftforge.fluids.FluidTank implements ISerializableFluidTank
{
    @NotNull
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        final NBTTagCompound writeToNBT = super.writeToNBT(nbt);
        Intrinsics.checkExpressionValueIsNotNull((Object)writeToNBT, "super.writeToNBT(nbt)");
        return writeToNBT;
    }
    
    public void deserializeNBT(@NotNull final NBTTagCompound nbt) {
        Intrinsics.checkParameterIsNotNull((Object)nbt, "nbt");
        super.readFromNBT(nbt);
    }
    
    public FluidTank(final int capacity) {
        super(capacity);
    }
}
