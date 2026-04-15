// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import blusunrize.immersiveengineering.common.Config;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.world.World;

public class EntityWolfpackShot extends EntityRevolvershotHoming
{
    public EntityWolfpackShot(final World world) {
        super(world);
        this.trackCountdown = 15;
        this.redirectionSpeed = 0.1875;
    }
    
    public EntityWolfpackShot(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final BulletHandler.IBullet type) {
        super(world, x, y, z, ax, ay, az, type);
        this.trackCountdown = 15;
        this.redirectionSpeed = 0.1875;
    }
    
    public EntityWolfpackShot(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final BulletHandler.IBullet type, final ItemStack stack) {
        super(world, living, ax, ay, az, type, stack);
        this.trackCountdown = 15;
        this.redirectionSpeed = 0.1875;
    }
    
    @Override
    protected void onImpact(final RayTraceResult mop) {
        if (!this.field_70170_p.field_72995_K && mop.field_72308_g != null) {
            if (mop.field_72308_g.field_70172_ad > 0) {
                mop.field_72308_g.field_70172_ad = 0;
            }
            mop.field_72308_g.func_70097_a(IEDamageSources.causeWolfpackDamage(this, (Entity)this.shootingEntity), Config.IEConfig.Tools.bulletDamage_WolfpackPart);
        }
        this.func_70106_y();
    }
}
