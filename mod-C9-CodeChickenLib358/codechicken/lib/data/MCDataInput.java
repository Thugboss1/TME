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
import net.minecraft.util.EnumFacing;
import java.util.UUID;

public interface MCDataInput
{
    long readLong();
    
    int readInt();
    
    short readShort();
    
    int readUShort();
    
    byte readByte();
    
    short readUByte();
    
    double readDouble();
    
    float readFloat();
    
    boolean readBoolean();
    
    char readChar();
    
    default int readVarShort() {
        return MCDataUtils.readVarShort(this);
    }
    
    default int readVarInt() {
        return MCDataUtils.readVarInt(this);
    }
    
    default long readVarLong() {
        return MCDataUtils.readVarLong(this);
    }
    
    byte[] readArray(final int p0);
    
    default String readString() {
        return MCDataUtils.readString(this);
    }
    
    default UUID readUUID() {
        return new UUID(this.readLong(), this.readLong());
    }
    
    default <T extends Enum<T>> T readEnum(final Class<T> enumClass) {
        return enumClass.getEnumConstants()[this.readVarInt()];
    }
    
    default EnumFacing readEnumFacing() {
        return EnumFacing.field_82609_l[this.readByte()];
    }
    
    default ResourceLocation readResourceLocation() {
        return new ResourceLocation(this.readString());
    }
    
    default BlockPos readPos() {
        return new BlockPos(this.readInt(), this.readInt(), this.readInt());
    }
    
    default Vector3 readVector() {
        return new Vector3(this.readDouble(), this.readDouble(), this.readDouble());
    }
    
    default NBTTagCompound readNBTTagCompound() {
        return MCDataUtils.readNBTTagCompound(this);
    }
    
    default ItemStack readItemStack() {
        return MCDataUtils.readItemStack(this);
    }
    
    default FluidStack readFluidStack() {
        return MCDataUtils.readFluidStack(this);
    }
}
