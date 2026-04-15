// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.capabilities;

import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public interface IPlayerWarp extends INBTSerializable<NBTTagCompound>
{
    void clear();
    
    int get(@Nonnull final EnumWarpType p0);
    
    void set(@Nonnull final EnumWarpType p0, final int p1);
    
    int add(@Nonnull final EnumWarpType p0, final int p1);
    
    int reduce(@Nonnull final EnumWarpType p0, final int p1);
    
    void sync(final EntityPlayerMP p0);
    
    int getCounter();
    
    void setCounter(final int p0);
    
    public enum EnumWarpType
    {
        PERMANENT, 
        NORMAL, 
        TEMPORARY;
    }
}
