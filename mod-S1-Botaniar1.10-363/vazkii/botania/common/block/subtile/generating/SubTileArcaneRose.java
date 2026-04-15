// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.item.EntityXPOrb;
import vazkii.botania.common.core.helper.ExperienceHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileArcaneRose extends SubTileGenerating
{
    private static final int RANGE = 1;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.mana >= this.getMaxMana()) {
            return;
        }
        final List<EntityPlayer> players = this.supertile.func_145831_w().func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)));
        for (final EntityPlayer player : players) {
            if (ExperienceHelper.getPlayerXP(player) >= 1 && player.field_70122_E) {
                ExperienceHelper.drainPlayerXP(player, 1);
                this.mana += 50;
                return;
            }
        }
        final List<EntityXPOrb> orbs = this.supertile.func_145831_w().func_72872_a((Class)EntityXPOrb.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)));
        final Iterator<EntityXPOrb> iterator2 = orbs.iterator();
        if (iterator2.hasNext()) {
            final EntityXPOrb orb = iterator2.next();
            this.mana += orb.func_70526_d() * 35;
            orb.func_70106_y();
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    @Override
    public int getColor() {
        return 16748280;
    }
    
    @Override
    public int getMaxMana() {
        return 6000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.arcaneRose;
    }
}
