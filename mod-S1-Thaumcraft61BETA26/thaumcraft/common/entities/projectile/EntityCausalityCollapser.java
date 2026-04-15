// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.entities.projectile;

import java.util.Iterator;
import java.util.List;
import thaumcraft.common.lib.utils.EntityUtils;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityCausalityCollapser extends EntityThrowable
{
    public EntityCausalityCollapser(final World par1World) {
        super(par1World);
    }
    
    public EntityCausalityCollapser(final World par1World, final EntityLivingBase par2EntityLiving) {
        super(par1World, par2EntityLiving);
    }
    
    public EntityCausalityCollapser(final World par1World, final double par2, final double par4, final double par6) {
        super(par1World, par2, par4, par6);
    }
    
    public void func_70186_c(final double x, final double y, final double z, final float velocity, final float inaccuracy) {
        super.func_70186_c(x, y, z, 0.8f, inaccuracy);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            for (double i = 0.0; i < 3.0; ++i) {
                final double coeff = i / 3.0;
                FXDispatcher.INSTANCE.drawAlumentum((float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * coeff), (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * coeff) + this.field_70131_O / 2.0f, (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * coeff), 0.0125f * (this.field_70146_Z.nextFloat() - 0.5f), 0.0125f * (this.field_70146_Z.nextFloat() - 0.5f), 0.0125f * (this.field_70146_Z.nextFloat() - 0.5f), 0.8f + this.field_70146_Z.nextFloat() * 0.2f, 0.3f + this.field_70146_Z.nextFloat() * 0.1f, this.field_70146_Z.nextFloat() * 0.1f, 0.5f, 4.0f);
                FXDispatcher.INSTANCE.drawGenericParticles(this.field_70165_t + this.field_70170_p.field_73012_v.nextGaussian() * 0.20000000298023224, this.field_70163_u + this.field_70170_p.field_73012_v.nextGaussian() * 0.20000000298023224, this.field_70161_v + this.field_70170_p.field_73012_v.nextGaussian() * 0.20000000298023224, 0.0, 0.0, 0.0, 1.0f, 1.0f, 1.0f, 0.7f, false, 448, 8, 1, 8, 0, 0.3f, 0.0f, 1);
            }
        }
    }
    
    protected void func_70184_a(final RayTraceResult par1RayTraceResult) {
        if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2.0f, true);
            final List<EntityFluxRift> list = EntityUtils.getEntitiesInRange(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, (Entity)this, (Class<? extends EntityFluxRift>)EntityFluxRift.class, 3.0);
            for (final EntityFluxRift fr : list) {
                fr.setCollapse(true);
            }
            this.func_70106_y();
        }
    }
}
