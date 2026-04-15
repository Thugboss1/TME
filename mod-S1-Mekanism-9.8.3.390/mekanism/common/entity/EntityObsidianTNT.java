// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.MoverType;
import mekanism.common.config.MekanismConfig;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityObsidianTNT extends Entity
{
    public int fuse;
    private boolean hasExploded;
    
    public EntityObsidianTNT(final World world) {
        super(world);
        this.hasExploded = false;
        this.fuse = 0;
        this.field_70156_m = true;
        this.func_70105_a(0.98f, 0.98f);
    }
    
    public EntityObsidianTNT(final World world, final double x, final double y, final double z) {
        this(world);
        this.func_70107_b(x, y, z);
        final float randPi = (float)(Math.random() * 3.141592653589793 * 2.0);
        this.field_70159_w = -Math.sin(randPi) * 0.019999999552965164;
        this.field_70181_x = 0.2;
        this.field_70179_y = -Math.cos(randPi) * 0.019999999552965164;
        this.fuse = MekanismConfig.current().general.obsidianTNTDelay.val();
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
    }
    
    protected void func_70088_a() {
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    public boolean func_70067_L() {
        return !this.field_70128_L;
    }
    
    public boolean func_70104_M() {
        return true;
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70181_x -= 0.04;
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.98;
        this.field_70181_x *= 0.98;
        this.field_70179_y *= 0.98;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.7;
            this.field_70179_y *= 0.7;
            this.field_70181_x *= -0.5;
        }
        if (this.fuse-- <= 0) {
            if (!this.field_70170_p.field_72995_K) {
                this.func_70106_y();
                this.explode();
            }
            else if (this.hasExploded) {
                this.func_70106_y();
            }
            else {
                this.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        else {
            this.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    private void explode() {
        this.field_70170_p.func_72876_a((Entity)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)MekanismConfig.current().general.obsidianTNTBlastRadius.val(), true);
        this.hasExploded = true;
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound nbtTags) {
        nbtTags.func_74774_a("Fuse", (byte)this.fuse);
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound nbtTags) {
        this.fuse = nbtTags.func_74771_c("Fuse");
    }
}
