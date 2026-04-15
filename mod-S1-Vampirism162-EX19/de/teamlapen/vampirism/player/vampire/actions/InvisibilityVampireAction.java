// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class InvisibilityVampireAction extends DefaultVampireAction implements ILastingAction<IVampirePlayer>
{
    public InvisibilityVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_82142_c(true);
        return true;
    }
    
    @Override
    public int getCooldown() {
        return Balance.vpa.INVISIBILITY_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.vpa.INVISIBILITY_DURATION * 20;
    }
    
    @Override
    public int getMinU() {
        return 128;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.invisibility";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.INVISIBILITY_ENABLED;
    }
    
    @Override
    public void onActivatedClient(final IVampirePlayer vampire) {
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer vampire) {
        vampire.getRepresentingPlayer().func_82142_c(false);
    }
    
    @Override
    public void onReActivated(final IVampirePlayer vampire) {
        this.activate(vampire);
    }
    
    @Override
    public boolean onUpdate(final IVampirePlayer vampire) {
        if (!vampire.getRepresentingPlayer().func_82150_aj()) {
            vampire.getRepresentingPlayer().func_82142_c(true);
        }
        return false;
    }
}
