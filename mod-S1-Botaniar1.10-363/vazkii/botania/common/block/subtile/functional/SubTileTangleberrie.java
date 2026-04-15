// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileTangleberrie extends SubTileFunctional
{
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.mana > 0) {
            final double x1 = this.supertile.func_174877_v().func_177958_n() + 0.5;
            final double y1 = this.supertile.func_174877_v().func_177956_o() + 0.5;
            final double z1 = this.supertile.func_174877_v().func_177952_p() + 0.5;
            final double maxDist = this.getMaxDistance();
            final double range = this.getRange();
            final AxisAlignedBB boundingBox = new AxisAlignedBB(x1 - range, y1 - range, z1 - range, x1 + range + 1.0, y1 + range + 1.0, z1 + range + 1.0);
            final List<EntityLivingBase> entities = this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, boundingBox);
            for (final EntityLivingBase entity : entities) {
                if (!(entity instanceof EntityPlayer)) {
                    if (!entity.func_184222_aU()) {
                        continue;
                    }
                    final double x2 = entity.field_70165_t;
                    final double y2 = entity.field_70163_u;
                    final double z2 = entity.field_70161_v;
                    final float distance = MathHelper.pointDistanceSpace(x1, y1, z1, x2, y2, z2);
                    if (distance <= maxDist || distance >= range) {
                        continue;
                    }
                    MathHelper.setEntityMotionFromVector((Entity)entity, new Vector3(x1, y1, z1), this.getMotionVelocity());
                    if (this.supertile.func_145831_w().field_73012_v.nextInt(3) != 0) {
                        continue;
                    }
                    Botania.proxy.sparkleFX(x2 + Math.random() * entity.field_70130_N, y2 + Math.random() * entity.field_70131_O, z2 + Math.random() * entity.field_70130_N, 0.5f, 0.5f, 0.5f, 1.0f, 3);
                }
            }
            if (this.ticksExisted % 4 == 0) {
                --this.mana;
                this.sync();
            }
        }
    }
    
    double getMaxDistance() {
        return 6.0;
    }
    
    double getRange() {
        return 7.0;
    }
    
    float getMotionVelocity() {
        return 0.05f;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.toBlockPos(), this.getRange());
    }
    
    @Override
    public int getColor() {
        return 4946300;
    }
    
    @Override
    public int getMaxMana() {
        return 20;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.tangleberrie;
    }
}
