// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.entity.EntityAreaParticleCloud;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.init.SoundEvents;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class TeleportVampireAction extends DefaultVampireAction
{
    public TeleportVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        final EntityPlayer player = vampire.getRepresentingPlayer();
        final RayTraceResult target = UtilLib.getPlayerLookingSpot(player, Balance.vpa.TELEPORT_MAX_DISTANCE);
        final double ox = player.field_70165_t;
        final double oy = player.field_70163_u;
        final double oz = player.field_70161_v;
        if (target == null) {
            player.func_184185_a(SoundEvents.field_187679_dF, 1.0f, 1.0f);
            return false;
        }
        BlockPos pos = null;
        if (player.func_130014_f_().func_180495_p(target.func_178782_a()).func_185904_a().func_76230_c()) {
            pos = target.func_178782_a().func_177984_a();
        }
        if (pos != null) {
            player.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.1, pos.func_177952_p() + 0.5);
            if (!player.func_130014_f_().func_184144_a((Entity)player, player.func_174813_aQ()).isEmpty() || player.func_130014_f_().func_72953_d(player.func_174813_aQ())) {
                pos = null;
            }
        }
        if (pos == null) {
            player.func_70107_b(ox, oy, oz);
            player.func_184185_a(SoundEvents.field_187676_dE, 1.0f, 1.0f);
            return false;
        }
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP playerMp = (EntityPlayerMP)player;
            playerMp.func_71123_m();
            playerMp.func_70634_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.1, pos.func_177952_p() + 0.5);
        }
        final EntityAreaParticleCloud particleCloud = new EntityAreaParticleCloud(player.func_130014_f_());
        particleCloud.func_70107_b(ox, oy, oz);
        particleCloud.setRadius(0.7f);
        particleCloud.setHeight(player.field_70131_O);
        particleCloud.setDuration(5);
        particleCloud.setSpawnRate(15.0f);
        player.func_130014_f_().func_72838_d((Entity)particleCloud);
        player.func_130014_f_().func_184134_a(ox, oy, oz, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
        player.func_130014_f_().func_184134_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
        return true;
    }
    
    @Override
    public boolean canBeUsedBy(final IVampirePlayer vampire) {
        return !vampire.getActionHandler().isActionActive(VampireActions.bat);
    }
    
    public int getCooldown() {
        return Balance.vpa.TELEPORT_COOLDOWN * 20;
    }
    
    public int getMinU() {
        return 112;
    }
    
    public int getMinV() {
        return 0;
    }
    
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.teleport";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.TELEPORT_ENABLED;
    }
}
