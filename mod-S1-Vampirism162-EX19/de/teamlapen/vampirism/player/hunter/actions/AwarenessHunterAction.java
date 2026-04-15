// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter.actions;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.player.hunter.DefaultHunterAction;

public class AwarenessHunterAction extends DefaultHunterAction implements ILastingAction<IHunterPlayer>
{
    public AwarenessHunterAction() {
        super(null);
    }
    
    @Override
    public int getCooldown() {
        return Balance.hpa.AWARENESS_COOLDOWN;
    }
    
    @Override
    public boolean canBeUsedBy(final IHunterPlayer player) {
        return !player.getActionHandler().isActionActive(HunterActions.disguise_hunter);
    }
    
    @Override
    public int getMinU() {
        return 16;
    }
    
    @Override
    public int getMinV() {
        return 48;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "action.vampirism.hunter.awareness";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.hpa.AWARENESS_ENABLED;
    }
    
    @Override
    protected boolean activate(final IHunterPlayer player) {
        this.onUpdate(player);
        return true;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.hpa.AWARENESS_DURATION;
    }
    
    @Override
    public void onActivatedClient(final IHunterPlayer player) {
        this.onUpdate(player);
    }
    
    @Override
    public void onDeactivated(final IHunterPlayer player) {
        ((HunterPlayer)player).getSpecialAttributes().resetVampireNearby();
    }
    
    @Override
    public void onReActivated(final IHunterPlayer player) {
        this.onUpdate(player);
    }
    
    @Override
    public boolean onUpdate(final IHunterPlayer player) {
        if (player.getRepresentingEntity().field_70173_aa % 20 != 0) {
            if (((HunterPlayer)player).getSpecialAttributes().isVampireNearby()) {
                ((HunterPlayer)player).getSpecialAttributes().nearbyVampire();
            }
        }
        else if (this.nearbyVampire(player)) {
            ((HunterPlayer)player).getSpecialAttributes().nearbyVampire();
        }
        else {
            ((HunterPlayer)player).getSpecialAttributes().resetVampireNearby();
        }
        return false;
    }
    
    private boolean nearbyVampire(final IHunterPlayer player) {
        final List<EntityLivingBase> entities = player.getRepresentingEntity().func_130014_f_().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(player.getRepresentingEntity().field_70165_t - Balance.hpa.AWARENESS_RADIUS, player.getRepresentingEntity().field_70163_u - Balance.hpa.AWARENESS_RADIUS + 1.0, player.getRepresentingEntity().field_70161_v - Balance.hpa.AWARENESS_RADIUS, player.getRepresentingEntity().field_70165_t + Balance.hpa.AWARENESS_RADIUS, player.getRepresentingEntity().field_70163_u + Balance.hpa.AWARENESS_RADIUS + 1.0, player.getRepresentingEntity().field_70161_v + Balance.hpa.AWARENESS_RADIUS));
        for (final EntityLivingBase e : entities) {
            if (Helper.isVampire((Entity)e)) {
                return true;
            }
        }
        return false;
    }
}
