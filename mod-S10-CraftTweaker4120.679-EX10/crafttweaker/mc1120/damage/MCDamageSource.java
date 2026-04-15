// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.damage;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.entity.IEntity;
import net.minecraft.util.DamageSource;
import crafttweaker.api.damage.IDamageSource;

public class MCDamageSource implements IDamageSource
{
    private final DamageSource source;
    
    public MCDamageSource(final DamageSource source) {
        this.source = source;
    }
    
    @Override
    public boolean canHarmInCreative() {
        return this.source.func_76357_e();
    }
    
    @Override
    public String getDamageType() {
        return this.source.func_76355_l();
    }
    
    @Override
    public String getDeathMessage(final IEntity entity) {
        return (entity.getInternal() instanceof EntityLivingBase) ? this.source.func_151519_b((EntityLivingBase)entity.getInternal()).func_150254_d() : "ERROR";
    }
    
    @Override
    public float getHungerDamage() {
        return this.source.func_76345_d();
    }
    
    @Override
    public IEntity getImmediateSource() {
        return CraftTweakerMC.getIEntity(this.source.func_76364_f());
    }
    
    @Override
    public IEntity getTrueSource() {
        return CraftTweakerMC.getIEntity(this.source.func_76346_g());
    }
    
    @Override
    public boolean isCreativePlayer() {
        return this.source.func_180136_u();
    }
    
    @Override
    public boolean isDamageAbsolute() {
        return this.source.func_151517_h();
    }
    
    @Override
    public boolean isDifficultyScaled() {
        return this.source.func_151517_h();
    }
    
    @Override
    public boolean isExplosion() {
        return this.source.func_94541_c();
    }
    
    @Override
    public boolean isFireDamage() {
        return this.source.func_76347_k();
    }
    
    @Override
    public boolean isMagicDamage() {
        return this.source.func_82725_o();
    }
    
    @Override
    public boolean isProjectile() {
        return this.source.func_76352_a();
    }
    
    @Override
    public IDamageSource setDamageAllowedInCreativeMode() {
        return new MCDamageSource(this.source.func_76359_i());
    }
    
    @Override
    public IDamageSource setDamageBypassesArmor() {
        return new MCDamageSource(this.source.func_76348_h());
    }
    
    @Override
    public IDamageSource setDamageIsAbsolute() {
        return new MCDamageSource(this.source.func_151518_m());
    }
    
    @Override
    public IDamageSource setDifficultyScaled() {
        return new MCDamageSource(this.source.func_76351_m());
    }
    
    @Override
    public IDamageSource setExplosion() {
        return new MCDamageSource(this.source.func_94540_d());
    }
    
    @Override
    public IDamageSource setFireDamage() {
        return new MCDamageSource(this.source.func_76361_j());
    }
    
    @Override
    public IDamageSource setMagicDamage() {
        return new MCDamageSource(this.source.func_82726_p());
    }
    
    @Override
    public IDamageSource setProjectile() {
        return new MCDamageSource(this.source.func_76349_b());
    }
    
    @Override
    public Object getInternal() {
        return this.source;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCDamageSource that = (MCDamageSource)o;
        return Objects.equals(this.source, that.source);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.source);
    }
}
