// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.hunter.DefaultHunterAction;

public class DisguiseHunterAction extends DefaultHunterAction implements ILastingAction<IHunterPlayer>
{
    public static final int FADE_TICKS = 20;
    
    public DisguiseHunterAction() {
        super(null);
    }
    
    public boolean activate(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().activateDisguise();
        return true;
    }
    
    @Override
    public int getCooldown() {
        return 0;
    }
    
    @Override
    public int getDuration(final int level) {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int getMinU() {
        return 0;
    }
    
    @Override
    public int getMinV() {
        return 48;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.hunter.disguise";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.hpa.DISGUISE_ENABLED;
    }
    
    @Override
    public void onActivatedClient(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().activateDisguise();
    }
    
    @Override
    public void onDeactivated(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().resetDisguise();
    }
    
    @Override
    public void onReActivated(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().activateDisguise();
    }
    
    @Override
    public boolean onUpdate(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().increaseDisguiseTicks();
        return false;
    }
    
    @Override
    public boolean canBeUsedBy(final IHunterPlayer player) {
        return !player.getActionHandler().isActionActive(HunterActions.awareness_hunter);
    }
}
