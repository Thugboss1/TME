// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import WayofTime.bloodmagic.tile.base.TileBase;

public class TileImperfectRitualStone extends TileBase implements IImperfectRitualStone
{
    @Override
    public boolean performRitual(final World world, final BlockPos pos, @Nullable final ImperfectRitual imperfectRitual, final EntityPlayer player) {
        if (imperfectRitual != null && BloodMagic.RITUAL_MANAGER.enabled(BloodMagic.RITUAL_MANAGER.getId(imperfectRitual), true)) {
            if (!PlayerHelper.isFakePlayer(player) && !world.field_72995_K) {
                NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.block(this.func_145831_w(), this.func_174877_v(), imperfectRitual.getActivationCost()));
                if (imperfectRitual.onActivate(this, player)) {
                    if (imperfectRitual.isLightShow()) {
                        this.func_145831_w().func_72942_c((Entity)new EntityLightningBolt(this.func_145831_w(), (double)this.func_174877_v().func_177958_n(), (double)(this.func_174877_v().func_177956_o() + 2), (double)this.func_174877_v().func_177952_p(), true));
                    }
                    return true;
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public World getRitualWorld() {
        return this.func_145831_w();
    }
    
    @Override
    public BlockPos getRitualPos() {
        return this.func_174877_v();
    }
}
