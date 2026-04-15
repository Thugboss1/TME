// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities.projectiles;

import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import biomesoplenty.api.particle.BOPParticleTypes;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityMudball extends EntityThrowable
{
    public EntityMudball(final World worldIn) {
        super(worldIn);
    }
    
    public EntityMudball(final World worldIn, final EntityLivingBase thrower) {
        super(worldIn, thrower);
    }
    
    public EntityMudball(final World worldIn, final double x, final double y, final double z) {
        super(worldIn, x, y, z);
    }
    
    public static void registerFixesMudball(final DataFixer fixer) {
        EntityThrowable.func_189661_a(fixer, "mudball");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70103_a(final byte id) {
        if (id == 3) {
            for (int i = 0; i < 8; ++i) {
                BiomesOPlenty.proxy.spawnParticle(BOPParticleTypes.MUD, this.field_70165_t, this.field_70163_u, this.field_70161_v, new Object[0]);
            }
        }
    }
    
    protected void func_70184_a(final RayTraceResult hit) {
        if (hit.field_72308_g != null) {
            hit.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.func_85052_h()), 0.0f);
        }
        if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72960_a((Entity)this, (byte)3);
            this.func_70106_y();
        }
    }
}
