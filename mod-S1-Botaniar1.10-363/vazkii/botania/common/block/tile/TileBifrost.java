// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;

public class TileBifrost extends TileMod implements ITickable
{
    private static final String TAG_TICKS = "ticks";
    public int ticks;
    
    public TileBifrost() {
        this.ticks = 0;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.ticks <= 0) {
                this.field_145850_b.func_175698_g(this.field_174879_c);
            }
            else {
                --this.ticks;
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound par1nbtTagCompound) {
        final NBTTagCompound ret = super.func_189515_b(par1nbtTagCompound);
        ret.func_74768_a("ticks", this.ticks);
        return ret;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound par1nbtTagCompound) {
        super.func_145839_a(par1nbtTagCompound);
        this.ticks = par1nbtTagCompound.func_74762_e("ticks");
    }
}
