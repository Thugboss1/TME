// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class RegenVampireAction extends DefaultVampireAction
{
    public RegenVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        final EntityPlayer player = vampire.getRepresentingPlayer();
        final int dur = Balance.vpa.REGEN_DURATION * 20;
        player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, dur, 0));
        player.func_70690_d(new PotionEffect(ModPotions.thirst, dur, 2));
        return true;
    }
    
    public int getCooldown() {
        return Balance.vpa.REGEN_COOLDOWN * 20;
    }
    
    public int getMinU() {
        return 80;
    }
    
    public int getMinV() {
        return 0;
    }
    
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.regen";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.REGEN_ENABLED;
    }
}
