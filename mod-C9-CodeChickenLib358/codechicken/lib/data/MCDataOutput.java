// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import java.util.UUID;

public interface MCDataOutput
{
    MCDataOutput writeLong(final long p0);
    
    MCDataOutput writeInt(final int p0);
    
    MCDataOutput writeShort(final int p0);
    
    MCDataOutput writeByte(final int p0);
    
    MCDataOutput writeDouble(final double p0);
    
    MCDataOutput writeFloat(final float p0);
    
    MCDataOutput writeBoolean(final boolean p0);
    
    MCDataOutput writeChar(final char p0);
    
    default MCDataOutput writeVarInt(final int i) {
        MCDataUtils.writeVarInt(this, i);
        return this;
    }
    
    default MCDataOutput writeVarShort(final int s) {
        MCDataUtils.writeVarShort(this, s);
        return this;
    }
    
    default MCDataOutput writeVarLong(final long l) {
        MCDataUtils.writeVarLong(this, l);
        return this;
    }
    
    MCDataOutput writeArray(final byte[] p0);
    
    default MCDataOutput writeString(final String s) {
        MCDataUtils.writeString(this, s);
        return this;
    }
    
    default MCDataOutput writeUUID(final UUID uuid) {
        this.writeLong(uuid.getMostSignificantBits());
        this.writeLong(uuid.getLeastSignificantBits());
        return this;
    }
    
    default MCDataOutput writeEnum(final Enum<?> value) {
        this.writeVarInt(value.ordinal());
        return this;
    }
    
    default MCDataOutput writeResourceLocation(final ResourceLocation location) {
        this.writeString(location.toString());
        return this;
    }
    
    default MCDataOutput writePos(final BlockPos pos) {
        this.writeInt(pos.func_177958_n());
        this.writeInt(pos.func_177956_o());
        this.writeInt(pos.func_177952_p());
        return this;
    }
    
    default MCDataOutput writeVector(final Vector3 vec) {
        this.writeDouble(vec.x);
        this.writeDouble(vec.y);
        this.writeDouble(vec.z);
        return this;
    }
    
    default MCDataOutput writeNBTTagCompound(final NBTTagCompound tag) {
        MCDataUtils.writeNBTTagCompount(this, tag);
        return this;
    }
    
    default MCDataOutput writeItemStack(final ItemStack stack) {
        MCDataUtils.writeItemStack(this, stack);
        return this;
    }
    
    default MCDataOutput writeFluidStack(final FluidStack liquid) {
        MCDataUtils.writeFluidStack(this, liquid);
        return this;
    }
}
