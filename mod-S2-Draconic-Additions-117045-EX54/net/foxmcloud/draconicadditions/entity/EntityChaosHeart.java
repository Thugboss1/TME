// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.entity;

import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.FeatureUtils;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.entity.EntityDragonHeart;

public class EntityChaosHeart extends EntityDragonHeart
{
    public EntityChaosHeart(final World world) {
        super(world);
        this.renderStack = new ItemStack((Item)DAFeatures.chaosHeart);
    }
    
    public EntityChaosHeart(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
        this.renderStack = new ItemStack((Item)DAFeatures.chaosHeart);
    }
    
    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K) {
            final int age = this.getAge();
            if (age == 801) {
                final List<EntityDragonHeart> dragonHearts = this.field_70170_p.func_72872_a((Class)EntityDragonHeart.class, new AxisAlignedBB(this.field_70165_t - 1.0, this.field_70163_u - 1.0, this.field_70161_v - 1.0, this.field_70165_t + 1.0, this.field_70163_u + 1.0, this.field_70161_v + 1.0));
                if (!dragonHearts.isEmpty()) {
                    for (int i = 0; i < dragonHearts.size(); ++i) {
                        if (!(dragonHearts.get(i) instanceof EntityChaosHeart)) {
                            dragonHearts.get(i).func_70106_y();
                        }
                    }
                }
            }
            if (age == 1279) {
                this.drop();
                this.setAge(1281);
            }
        }
        super.func_70071_h_();
    }
    
    private void drop() {
        final EntityPlayer player = this.field_70170_p.func_72890_a((Entity)this, 512.0);
        if (player != null) {
            BCEffectHandler.spawnFX(DEParticles.DRAGON_HEART, this.field_70170_p, new Vec3D((Entity)this), new Vec3D((Entity)player), 128.0, new int[] { 0, 0, 0, 1 });
            FeatureUtils.dropItemNoDellay(new ItemStack((Item)DAFeatures.chaosHeart), this.field_70170_p, new Vec3D((Entity)player).toVector3());
        }
        else {
            FeatureUtils.dropItemNoDellay(new ItemStack((Item)DAFeatures.chaosHeart), this.field_70170_p, new Vec3D((Entity)this).toVector3());
        }
        this.func_70106_y();
    }
}
