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
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileMedumone extends SubTileFunctional
{
    private static final int RANGE = 6;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.mana > 0) {
            final List<EntityLivingBase> entities = this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-6, -6, -6), this.supertile.func_174877_v().func_177982_a(7, 7, 7)));
            for (final EntityLivingBase entity : entities) {
                if (!(entity instanceof EntityPlayer)) {
                    entity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 2, 100));
                    --this.mana;
                    if (this.mana == 0) {
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 6);
    }
    
    @Override
    public int getColor() {
        return 4006404;
    }
    
    @Override
    public int getMaxMana() {
        return 4000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.medumone;
    }
}
