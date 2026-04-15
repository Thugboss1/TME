// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.DefaultVampireAction;

public class DarkBloodProjectileAction extends DefaultVampireAction
{
    public DarkBloodProjectileAction() {
        super(null);
    }
    
    public int getCooldown() {
        return Balance.vpa.DARK_BLOOD_PROJECTILE_COOLDOWN * 20;
    }
    
    public int getMinU() {
        return 192;
    }
    
    public int getMinV() {
        return 0;
    }
    
    public String getUnlocalizedName() {
        return "action.vampirism.vampire.dark_blood_projectile";
    }
    
    @Override
    public boolean isEnabled() {
        return Balance.vpa.DARK_BLOOD_PROJECTILE_ENABLE;
    }
    
    @Override
    protected boolean activate(final IVampirePlayer player) {
        final EntityPlayer shooter = player.getRepresentingPlayer();
        final Vec3d vec3d = shooter.func_70676_i(1.0f);
        final EntityDarkBloodProjectile projectile = new EntityDarkBloodProjectile(shooter.func_130014_f_(), shooter.field_70165_t + vec3d.field_72450_a * 1.0, shooter.field_70163_u + shooter.func_70047_e() * 0.9f, shooter.field_70161_v + vec3d.field_72449_c * 1.0, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        projectile.field_70235_a = (EntityLivingBase)shooter;
        projectile.setDamage((float)Balance.vpa.DARK_BLOOD_PROJECTILE_DAMAGE, (float)Balance.vpa.DARK_BLOOD_PROJECTILE_INDIRECT_DAMAGE);
        shooter.func_130014_f_().func_72838_d((Entity)projectile);
        return true;
    }
}
