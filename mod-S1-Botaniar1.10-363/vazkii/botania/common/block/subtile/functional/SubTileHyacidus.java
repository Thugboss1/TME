// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileHyacidus extends SubTileFunctional
{
    private static final int RANGE = 6;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0) {
            return;
        }
        final int cost = 20;
        final List<EntityLivingBase> entities = this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-6, -6, -6), this.supertile.func_174877_v().func_177982_a(7, 7, 7)));
        for (final EntityLivingBase entity : entities) {
            if (!(entity instanceof EntityPlayer) && entity.func_70660_b(MobEffects.field_76436_u) == null && this.mana >= 20 && !entity.field_70170_p.field_72995_K && entity.func_70668_bt() != EnumCreatureAttribute.UNDEAD) {
                entity.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 60, 0));
                this.mana -= 20;
            }
        }
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getColor() {
        return 9126799;
    }
    
    @Override
    public int getMaxMana() {
        return 180;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 6);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.hyacidus;
    }
}
