// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityThrownItem extends EntityItem
{
    public EntityThrownItem(final World world) {
        super(world);
    }
    
    public EntityThrownItem(final World world, final double x, final double y, final double z, final EntityItem item) {
        super(world, x, y, z, item.func_92059_d());
        this.func_174867_a(item.field_145804_b);
        this.field_70159_w = item.field_70159_w;
        this.field_70181_x = item.field_70181_x;
        this.field_70179_y = item.field_70179_y;
    }
    
    public boolean func_180431_b(@Nonnull final DamageSource source) {
        return true;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        final Vec3d vec3 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final Vec3d vec4 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        RayTraceResult RayTraceResult = this.field_70170_p.func_72933_a(vec3, vec4);
        if (!this.field_70170_p.field_72995_K) {
            Entity entity = null;
            final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72317_d(this.field_70159_w * 2.0, this.field_70181_x * 2.0, this.field_70179_y * 2.0).func_186662_g(2.0));
            double d0 = 0.0;
            for (final Entity entity2 : list) {
                if (entity2.func_70067_L() && (!(entity2 instanceof EntityPlayer) || this.field_145804_b == 0)) {
                    final float f = 1.0f;
                    final AxisAlignedBB axisalignedbb = entity2.func_174813_aQ().func_186662_g((double)f);
                    final RayTraceResult RayTraceResult2 = axisalignedbb.func_72327_a(vec3, vec4);
                    if (RayTraceResult2 == null) {
                        continue;
                    }
                    final double d2 = vec3.func_72438_d(RayTraceResult2.field_72307_f);
                    if (d2 >= d0 && d0 != 0.0) {
                        continue;
                    }
                    entity = entity2;
                    d0 = d2;
                }
            }
            if (entity != null) {
                RayTraceResult = new RayTraceResult(entity);
            }
        }
        if (RayTraceResult != null) {
            if (RayTraceResult.field_72313_a == net.minecraft.util.math.RayTraceResult.Type.BLOCK && this.field_70170_p.func_180495_p(RayTraceResult.func_178782_a()).func_177230_c() == Blocks.field_150427_aO) {
                this.func_181015_d(RayTraceResult.func_178782_a());
            }
            else if (RayTraceResult.field_72308_g != null) {
                RayTraceResult.field_72308_g.func_70097_a(DamageSource.field_76376_m, 2.0f);
                if (!this.field_70170_p.field_72995_K) {
                    Entity item = this.func_92059_d().func_77973_b().createEntity(this.field_70170_p, (Entity)this, this.func_92059_d());
                    if (item == null) {
                        item = (Entity)new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.func_92059_d());
                        this.field_70170_p.func_72838_d(item);
                        item.field_70159_w = this.field_70159_w * 0.25;
                        item.field_70181_x = this.field_70181_x * 0.25;
                        item.field_70179_y = this.field_70179_y * 0.25;
                    }
                    else {
                        item.field_70159_w = this.field_70159_w * 0.25;
                        item.field_70181_x = this.field_70181_x * 0.25;
                        item.field_70179_y = this.field_70179_y * 0.25;
                    }
                }
                this.func_70106_y();
            }
        }
        final Vector3 vec3m = new Vector3(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        if (vec3m.mag() < 1.0) {
            if (!this.field_70170_p.field_72995_K) {
                Entity item2 = this.func_92059_d().func_77973_b().createEntity(this.field_70170_p, (Entity)this, this.func_92059_d());
                if (item2 == null) {
                    item2 = (Entity)new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.func_92059_d());
                    this.field_70170_p.func_72838_d(item2);
                    item2.field_70159_w = this.field_70159_w;
                    item2.field_70181_x = this.field_70181_x;
                    item2.field_70179_y = this.field_70179_y;
                }
                else {
                    item2.field_70159_w = this.field_70159_w;
                    item2.field_70181_x = this.field_70181_x;
                    item2.field_70179_y = this.field_70179_y;
                }
            }
            this.func_70106_y();
        }
    }
}
