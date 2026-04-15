// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityFlameRing extends Entity
{
    public EntityFlameRing(final World world) {
        super(world);
    }
    
    protected void func_70088_a() {
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public void func_70030_z() {
        super.func_70030_z();
        final float radius = 5.0f;
        final float renderRadius = (float)(radius - Math.random());
        for (int i = 0; i < Math.min(90, this.field_70173_aa); ++i) {
            float a = (float)i;
            if (a % 2.0f == 0.0f) {
                a += 45.0f;
            }
            if (this.field_70170_p.field_73012_v.nextInt((this.field_70173_aa < 90) ? 8 : 20) == 0) {
                final float rad = (float)(a * 4.0f * 3.141592653589793 / 180.0);
                double x = Math.cos(rad) * renderRadius;
                double z = Math.sin(rad) * renderRadius;
                Botania.proxy.wispFX(this.field_70165_t + x, this.field_70163_u - 0.2, this.field_70161_v + z, 1.0f, (float)Math.random() * 0.25f, (float)Math.random() * 0.25f, 0.65f + (float)Math.random() * 0.45f, (float)(Math.random() - 0.5) * 0.15f, 0.055f + (float)Math.random() * 0.025f, (float)(Math.random() - 0.5) * 0.15f);
                final float gs = (float)Math.random() * 0.15f;
                final float smokeRadius = (float)(renderRadius - Math.random() * renderRadius * 0.9);
                x = Math.cos(rad) * smokeRadius;
                z = Math.sin(rad) * smokeRadius;
                Botania.proxy.wispFX(this.field_70165_t + x, this.field_70163_u - 0.2, this.field_70161_v + z, gs, gs, gs, 0.65f + (float)Math.random() * 0.45f, -0.155f - (float)Math.random() * 0.025f);
            }
        }
        if (this.field_70170_p.field_73012_v.nextInt(20) == 0) {
            this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187643_bs, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
        }
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        if (this.field_70173_aa >= 300) {
            this.func_70106_y();
            return;
        }
        if (this.field_70173_aa > 45) {
            final AxisAlignedBB boundingBox = new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t, this.field_70163_u, this.field_70161_v).func_72314_b((double)radius, (double)radius, (double)radius);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, boundingBox);
            if (entities.isEmpty()) {
                return;
            }
            for (final EntityLivingBase entity : entities) {
                if (entity != null) {
                    if (MathHelper.pointDistancePlane(this.field_70165_t, this.field_70163_u, entity.field_70165_t, entity.field_70163_u) > radius) {
                        continue;
                    }
                    entity.func_70015_d(4);
                }
            }
        }
    }
    
    public boolean func_70097_a(@Nonnull final DamageSource par1DamageSource, final float par2) {
        return false;
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound var1) {
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound var1) {
    }
}
