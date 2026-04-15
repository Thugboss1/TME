// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class RageVampireAction extends DefaultVampireAction implements ILastingAction<IVampirePlayer>
{
    public RageVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_70690_d(new PotionEffect(MobEffects.field_76424_c, this.getDuration(vampire.getLevel()), 2, false, false));
        vampire.getRepresentingPlayer().func_70690_d(new PotionEffect(MobEffects.field_76420_g, this.getDuration(vampire.getLevel()), 0, false, false));
        return true;
    }
    
    @Override
    public boolean canBeUsedBy(final IVampirePlayer vampire) {
        return !vampire.getActionHandler().isActionActive(VampireActions.bat);
    }
    
    @Override
    public int getCooldown() {
        return Balance.vpa.RAGE_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return 20 * (Balance.vpa.RAGE_MIN_DURATION + Balance.vpa.RAGE_DUR_PL);
    }
    
    @Override
    public int getMinU() {
        return 32;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.vampire_rage";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.RAGE_ENABLED;
    }
    
    @Override
    public void onActivatedClient(final IVampirePlayer vampire) {
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_184589_d(MobEffects.field_76424_c);
        vampire.getRepresentingPlayer().func_184589_d(MobEffects.field_76420_g);
    }
    
    @Override
    public void onReActivated(final IVampirePlayer vampire) {
    }
    
    @Override
    public boolean onUpdate(final IVampirePlayer vampire) {
        return false;
    }
}
