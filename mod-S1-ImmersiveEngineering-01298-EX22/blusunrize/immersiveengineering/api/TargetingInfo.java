// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;

public class TargetingInfo
{
    public final EnumFacing side;
    public final float hitX;
    public final float hitY;
    public final float hitZ;
    
    public TargetingInfo(final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.side = side;
        this.hitX = hitX;
        this.hitY = hitY;
        this.hitZ = hitZ;
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("side", this.side.ordinal());
        tag.func_74776_a("hitX", this.hitX);
        tag.func_74776_a("hitY", this.hitY);
        tag.func_74776_a("hitZ", this.hitZ);
    }
    
    public static TargetingInfo readFromNBT(final NBTTagCompound tag) {
        return new TargetingInfo(EnumFacing.func_82600_a(tag.func_74762_e("side")), tag.func_74760_g("hitX"), tag.func_74760_g("hitY"), tag.func_74760_g("hitZ"));
    }
}
