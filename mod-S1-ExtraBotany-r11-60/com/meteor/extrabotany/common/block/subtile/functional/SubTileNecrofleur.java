// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileNecrofleur extends SubTileFunctional
{
    private static final int RANGE = 7;
    private static final float DAMAGE = 10.0f;
    private static final int RANGE_MINI = 3;
    private static final float DAMAGE_MINI = 6.0f;
    
    public void onUpdate() {
        super.onUpdate();
        if (this.redstoneSignal > 0) {
            return;
        }
        final AxisAlignedBB axis = new AxisAlignedBB((double)(this.getPos().func_177958_n() - this.getRange()), (double)(this.getPos().func_177956_o() - this.getRange()), (double)(this.getPos().func_177952_p() - this.getRange()), (double)(this.getPos().func_177958_n() + this.getRange()), (double)(this.getPos().func_177956_o() + this.getRange()), (double)(this.getPos().func_177952_p() + this.getRange()));
        final List<EntityLivingBase> entities = this.getWorld().func_72872_a((Class)EntityLivingBase.class, axis);
        for (int i = 0; i < entities.size(); ++i) {
            final EntityLivingBase entity = entities.get(i);
            if (entity != null && entity.func_110143_aJ() < entity.func_110138_aP() * 0.5f && this.ticksExisted % 20 == 0 && this.mana >= 200) {
                entity.func_70097_a(DamageSource.func_76354_b((Entity)entity, (Entity)entity), this.getDamage());
                entity.func_70690_d(new PotionEffect(ModPotions.witchcurse, 300, 4));
                this.mana = 0;
            }
        }
    }
    
    public int getMaxMana() {
        return 200;
    }
    
    public int getRange() {
        return 7;
    }
    
    public float getDamage() {
        return 10.0f;
    }
    
    public boolean acceptsRedstone() {
        return true;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), this.getRange());
    }
    
    public static class Mini extends SubTileNecrofleur
    {
        @Override
        public int getRange() {
            return 3;
        }
        
        @Override
        public float getDamage() {
            return 6.0f;
        }
    }
}
