// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class HalfInvulnerableAction extends DefaultVampireAction implements ILastingAction<IVampirePlayer>
{
    public HalfInvulnerableAction() {
        super(null);
    }
    
    @Override
    public int getCooldown() {
        return 20 * Balance.vpa.HALFINVULNERABLE_COOLDOWN;
    }
    
    @Override
    public int getDuration(final int level) {
        return 20 * Balance.vpa.HALFINVULNERABLE_DURATION;
    }
    
    @Override
    public int getMinU() {
        return 208;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.halfinvulnerable_skill";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.HALFINVULNERABLE_ENABLE;
    }
    
    @Override
    public void onActivatedClient(final IVampirePlayer player) {
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().half_invulnerable = false;
        if (player.getRepresentingPlayer().func_70644_a(MobEffects.field_76421_d) && player.getRepresentingPlayer().func_70660_b(MobEffects.field_76421_d).func_76459_b() < this.getDuration(player.getLevel())) {
            player.getRepresentingPlayer().func_184589_d(MobEffects.field_76421_d);
        }
    }
    
    @Override
    public void onReActivated(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().half_invulnerable = true;
    }
    
    @Override
    public boolean onUpdate(final IVampirePlayer player) {
        return false;
    }
    
    @Override
    protected boolean activate(final IVampirePlayer playerIn) {
        ((VampirePlayer)playerIn).getSpecialAttributes().half_invulnerable = true;
        playerIn.getRepresentingPlayer().func_70690_d(new PotionEffect(MobEffects.field_76421_d, this.getDuration(playerIn.getLevel()) - 1, 1, false, false));
        return true;
    }
}
