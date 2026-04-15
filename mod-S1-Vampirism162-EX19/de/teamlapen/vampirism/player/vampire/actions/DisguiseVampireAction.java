// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class DisguiseVampireAction extends DefaultVampireAction implements ILastingAction<IVampirePlayer>
{
    public DisguiseVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().disguised = true;
        ((VampirePlayer)player).getSpecialAttributes().disguisedAs = null;
        player.getRepresentingPlayer().refreshDisplayName();
        return true;
    }
    
    @Override
    public int getCooldown() {
        return Balance.vpa.DISGUISE_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.vpa.DISGUISE_DURATION * 20;
    }
    
    @Override
    public int getMinU() {
        return 160;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.disguise";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.DISGUISE_ENABLED;
    }
    
    @Override
    public void onActivatedClient(final IVampirePlayer player) {
        this.activate(player);
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().disguised = false;
        player.getRepresentingPlayer().refreshDisplayName();
    }
    
    @Override
    public void onReActivated(final IVampirePlayer player) {
        this.activate(player);
    }
    
    @Override
    public boolean onUpdate(final IVampirePlayer player) {
        return false;
    }
}
