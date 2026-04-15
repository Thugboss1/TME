// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.util.math.Vec3i;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileSunscreenBeacon extends TileEntity implements ITickable
{
    private BlockPos oldPos;
    private Predicate<EntityPlayer> selector;
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 80L == 0L) {
            this.updateBeacon();
        }
    }
    
    private void updateBeacon() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            if (this.oldPos == null || this.selector == null || !this.oldPos.equals((Object)this.field_174879_c)) {
                this.oldPos = this.field_174879_c;
                final BlockPos center = new BlockPos(this.field_174879_c.func_177958_n(), 0, this.field_174879_c.func_177952_p());
                final int distSq = Configs.sunscreen_beacon_distance * Configs.sunscreen_beacon_distance;
                this.selector = (input -> {
                    if (input == null) {
                        return false;
                    }
                    else {
                        final BlockPos player = new BlockPos(input.field_70165_t, 0.0, input.field_70161_v);
                        return player.func_177951_i((Vec3i)center) < distSq;
                    }
                });
            }
            final List<EntityPlayer> list = this.field_145850_b.func_175661_b((Class)EntityPlayer.class, this.selector::test);
            for (final EntityPlayer entityplayer : list) {
                if (VampirePlayer.get(entityplayer).getLevel() > 0) {
                    entityplayer.func_70690_d(new PotionEffect(ModPotions.sunscreen, 160, 5, true, false));
                }
            }
        }
    }
}
