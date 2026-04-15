// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class SunscreenVampireAction extends DefaultVampireAction implements ILastingAction<IVampirePlayer>
{
    public SunscreenVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_70690_d(new PotionEffect(ModPotions.sunscreen, this.getDuration(vampire.getLevel()), 3, false, false));
        return true;
    }
    
    @Override
    public int getCooldown() {
        return Balance.vpa.SUNSCREEN_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return 20 * Balance.vpa.SUNSCREEN_DURATION;
    }
    
    @Override
    public int getMinU() {
        return 176;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.sunscreen";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.SUNSCREEN_ENABLED;
    }
    
    @Override
    public void onActivatedClient(final IVampirePlayer vampire) {
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_184589_d(ModPotions.sunscreen);
    }
    
    @Override
    public void onReActivated(final IVampirePlayer vampire) {
    }
    
    @Override
    public boolean onUpdate(final IVampirePlayer vampire) {
        return false;
    }
}
