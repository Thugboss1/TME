// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import java.util.Iterator;
import java.util.List;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.items.ItemHunterCoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class FreezeVampireAction extends DefaultVampireAction
{
    public FreezeVampireAction() {
        super(null);
    }
    
    public boolean activate(final IVampirePlayer vampire) {
        final EntityPlayer player = vampire.getRepresentingPlayer();
        final List l = player.func_130014_f_().func_175674_a((Entity)player, player.func_174813_aQ().func_72314_b(10.0, 5.0, 10.0), vampire.getNonFriendlySelector(true, false)::test);
        for (final Object o : l) {
            if (o instanceof EntityBlindingBat) {
                continue;
            }
            if (!(o instanceof EntityLivingBase)) {
                continue;
            }
            if (o instanceof EntityPlayer && ItemHunterCoat.isFullyEquipped((EntityPlayer)o)) {
                continue;
            }
            final EntityLivingBase e = (EntityLivingBase)o;
            e.func_70690_d(new PotionEffect(ModPotions.freeze, Balance.vpa.FREEZE_DURATION * 20, 10));
            VampLib.proxy.getParticleHandler().spawnParticles(player.func_130014_f_(), ModParticles.GENERIC_PARTICLE, e.field_70165_t, e.field_70163_u + e.field_70131_O / 2.0f, e.field_70161_v, 20, 1.0, e.func_70681_au(), 2, 20, 15790320, 0.4);
        }
        return l.size() > 0;
    }
    
    public int getCooldown() {
        return Balance.vpa.FREEZE_COOLDOWN * 20;
    }
    
    public int getMinU() {
        return 144;
    }
    
    public int getMinV() {
        return 0;
    }
    
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.freeze";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.FREEZE_ENABLED;
    }
}
