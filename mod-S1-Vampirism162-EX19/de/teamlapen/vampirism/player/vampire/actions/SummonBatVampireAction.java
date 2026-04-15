// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class SummonBatVampireAction extends DefaultVampireAction
{
    public SummonBatVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer player) {
        final EntityPlayer entityPlayer = player.getRepresentingPlayer();
        for (int i = 0; i < Balance.vpa.SUMMON_BAT_COUNT; ++i) {
            final EntityBlindingBat e = new EntityBlindingBat(entityPlayer.func_130014_f_());
            e.restrictLiveSpan();
            e.func_82236_f(false);
            e.func_82149_j((Entity)player.getRepresentingPlayer());
            player.getRepresentingPlayer().func_130014_f_().func_72838_d((Entity)e);
        }
        entityPlayer.func_130014_f_().func_184148_a((EntityPlayer)null, entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, ModSounds.bat_swarm, SoundCategory.PLAYERS, 1.3f, entityPlayer.func_130014_f_().field_73012_v.nextFloat() * 0.2f + 1.3f);
        return true;
    }
    
    @Override
    public boolean canBeUsedBy(final IVampirePlayer player) {
        return player.getActionHandler().isActionActive(VampireActions.bat);
    }
    
    public int getCooldown() {
        return Balance.vpa.SUMMON_BAT_COOLDOWN * 20;
    }
    
    public int getMinU() {
        return 96;
    }
    
    public int getMinV() {
        return 0;
    }
    
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.summon_bats";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.SUMMON_BAT_ENABLED;
    }
}
