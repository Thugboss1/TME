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
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileFallenKanade extends SubTileFunctional
{
    private static final int RANGE = 2;
    private static final int COST = 120;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.supertile.func_145831_w().field_73011_w.getDimension() != 1) {
            boolean did = false;
            final List<EntityPlayer> players = this.supertile.func_145831_w().func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-2, -2, -2), this.supertile.func_174877_v().func_177982_a(3, 3, 3)));
            for (final EntityPlayer player : players) {
                if (player.func_70660_b(MobEffects.field_76428_l) == null && this.mana >= 120) {
                    player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 59, 2, true, true));
                    this.mana -= 120;
                    did = true;
                }
            }
            if (did) {
                this.sync();
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 2);
    }
    
    @Override
    public int getColor() {
        return 16776960;
    }
    
    @Override
    public int getMaxMana() {
        return 900;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.fallenKanade;
    }
}
