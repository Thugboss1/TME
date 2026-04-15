// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.potions;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.entity.IEntity;
import net.minecraft.item.ItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.api.potions.IPotion;
import net.minecraft.potion.PotionEffect;
import crafttweaker.api.potions.IPotionEffect;

public class MCPotionEffect implements IPotionEffect
{
    private final PotionEffect potionEffect;
    
    public MCPotionEffect(final PotionEffect potionEffect) {
        this.potionEffect = potionEffect;
    }
    
    @Override
    public int compareTo(final IPotion other) {
        return this.potionEffect.compareTo((PotionEffect)other.getInternal());
    }
    
    @Override
    public int getDuration() {
        return this.potionEffect.func_76459_b();
    }
    
    @Override
    public IPotion getPotion() {
        return new MCPotion(this.potionEffect.func_188419_a());
    }
    
    @Override
    public boolean doesShowParticles() {
        return this.potionEffect.func_188418_e();
    }
    
    @Override
    public int getAmplifier() {
        return this.potionEffect.func_76458_c();
    }
    
    @Override
    public List<IItemStack> getCurativeItems() {
        return (List)this.potionEffect.getCurativeItems().stream().map(MCItemStack::new).collect(Collectors.toList());
    }
    
    @Override
    public String getEffectName() {
        return this.potionEffect.func_76453_d();
    }
    
    @Override
    public boolean isAmbient() {
        return this.potionEffect.func_82720_e();
    }
    
    @Override
    public boolean isPotionDurationMax() {
        return this.potionEffect.func_100011_g();
    }
    
    @Override
    public boolean isCurativeItem(final IItemStack item) {
        return this.potionEffect.isCurativeItem((ItemStack)item.getInternal());
    }
    
    @Override
    public void setIsPotionDurationMax(final boolean potionDurationMax) {
        this.potionEffect.func_100012_b(potionDurationMax);
    }
    
    @Override
    public void performEffect(final IEntity entity) {
        if (entity.getInternal() instanceof EntityLivingBase) {
            this.potionEffect.func_76457_b((EntityLivingBase)entity.getInternal());
        }
    }
    
    @Override
    public void combine(final IPotionEffect other) {
        this.potionEffect.func_76452_a(CraftTweakerMC.getPotionEffect(other));
    }
    
    @Override
    public Object getInternal() {
        return this.potionEffect;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCPotionEffect that = (MCPotionEffect)o;
        return Objects.equals(this.potionEffect, that.potionEffect);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.potionEffect);
    }
}
