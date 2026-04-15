// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumParticleTypes;
import noppes.npcs.ModelData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityNpcDragon extends EntityNPCInterface
{
    public double[][] field_40162_d;
    public int field_40164_e;
    public float field_40173_aw;
    public float field_40172_ax;
    public int field_40178_aA;
    public boolean isFlying;
    private boolean exploded;
    
    public EntityNpcDragon(final World world) {
        super(world);
        this.isFlying = false;
        this.exploded = false;
        this.field_40162_d = new double[64][3];
        this.field_40164_e = -1;
        this.field_40173_aw = 0.0f;
        this.field_40172_ax = 0.0f;
        this.field_40178_aA = 0;
        this.scaleX = 0.4f;
        this.scaleY = 0.4f;
        this.scaleZ = 0.4f;
        this.display.setSkinTexture("customnpcs:textures/entity/dragon/BlackDragon.png");
        this.field_70130_N = 1.8f;
        this.field_70131_O = 1.4f;
    }
    
    public double func_70042_X() {
        return 1.1;
    }
    
    public double[] func_40160_a(final int i, float f) {
        f = 1.0f - f;
        final int j = this.field_40164_e - i * 1 & 0x3F;
        final int k = this.field_40164_e - i * 1 - 1 & 0x3F;
        final double[] ad = new double[3];
        double d = this.field_40162_d[j][0];
        double d2;
        for (d2 = this.field_40162_d[k][0] - d; d2 < -180.0; d2 += 360.0) {}
        while (d2 >= 180.0) {
            d2 -= 360.0;
        }
        ad[0] = d + d2 * f;
        d = this.field_40162_d[j][1];
        d2 = this.field_40162_d[k][1] - d;
        ad[1] = d + d2 * f;
        ad[2] = this.field_40162_d[j][2] + (this.field_40162_d[k][2] - this.field_40162_d[j][2]) * f;
        return ad;
    }
    
    @Override
    public void func_70071_h_() {
        this.func_94061_f(this.field_70128_L = true);
        if (!this.field_70170_p.field_72995_K) {
            final NBTTagCompound compound = new NBTTagCompound();
            this.func_189511_e(compound);
            final EntityCustomNpc npc = new EntityCustomNpc(this.field_70170_p);
            npc.func_70020_e(compound);
            final ModelData data = npc.modelData;
            data.setEntityClass((Class<? extends EntityLivingBase>)EntityNpcDragon.class);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
    
    @Override
    public void func_70636_d() {
        this.field_40173_aw = this.field_40172_ax;
        if (this.field_70170_p.field_72995_K && this.func_110143_aJ() <= 0.0f) {
            if (!this.exploded) {
                this.exploded = true;
                final float f = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
                final float f2 = (this.field_70146_Z.nextFloat() - 0.5f) * 4.0f;
                final float f3 = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
                this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.field_70165_t + f, this.field_70163_u + 2.0 + f2, this.field_70161_v + f3, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        else {
            this.exploded = false;
            float f4 = 0.2f / (MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y) * 10.0f + 1.0f);
            f4 = 0.045f;
            f4 *= (float)Math.pow(2.0, this.field_70181_x);
            this.field_40172_ax += f4 * 0.5f;
        }
        super.func_70636_d();
    }
    
    @Override
    public void updateHitbox() {
        this.field_70130_N = 1.8f;
        this.field_70131_O = 1.4f;
    }
}
