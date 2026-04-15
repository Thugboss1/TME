// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterEffectProvider;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterStrengthProvider;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import thecodex6824.thaumicaugmentation.api.augment.Augment;

public class AugmentCasterCustom extends Augment implements ICustomCasterAugment
{
    protected ItemStack strength;
    protected ItemStack effect;
    protected ResourceLocation strengthLoc;
    protected ResourceLocation effectLoc;
    
    public AugmentCasterCustom() {
        this.strength = ItemStack.field_190927_a;
        this.effect = ItemStack.field_190927_a;
    }
    
    @Override
    public void onEquip(final Entity user) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onEquip(this, user);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onEquip(this, user);
        }
    }
    
    @Override
    public void onUnequip(final Entity user) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onUnequip(this, user);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onUnequip(this, user);
        }
    }
    
    @Override
    public boolean onCastPre(final ItemStack caster, final FocusWrapper focus, final Entity user) {
        if (!this.strength.func_190926_b() && !this.effect.func_190926_b() && this.strengthLoc != null && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).apply(this, user, caster, focus, CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).calculateStrength(this, focus, user));
        }
        return super.onCastPre(caster, focus, user);
    }
    
    @Override
    public boolean onDamaged(final Entity user, @Nullable final Entity attacker) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onDamaged(this, user, attacker);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onDamaged(this, user, attacker);
        }
        return super.onDamaged(user, attacker);
    }
    
    @Override
    public boolean onHurt(final Entity user, @Nullable final Entity attacker) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onHurt(this, user, attacker);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onHurt(this, user, attacker);
        }
        return super.onHurt(user, attacker);
    }
    
    @Override
    public boolean onDamagedEntity(final Entity user, final Entity attacked) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onDamagedEntity(this, user, attacked);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onDamagedEntity(this, user, attacked);
        }
        return super.onDamagedEntity(user, attacked);
    }
    
    @Override
    public boolean onHurtEntity(final Entity user, final Entity attacked) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onHurtEntity(this, user, attacked);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onHurtEntity(this, user, attacked);
        }
        return super.onHurtEntity(user, attacked);
    }
    
    @Override
    public boolean onTick(final Entity user) {
        if (!this.strength.func_190926_b() && this.strengthLoc != null) {
            CasterAugmentBuilder.getStrengthProvider(this.strengthLoc).onTick(this, user);
        }
        if (!this.effect.func_190926_b() && this.effectLoc != null) {
            CasterAugmentBuilder.getEffectProvider(this.effectLoc).onTick(this, user);
        }
        return super.onTick(user);
    }
    
    @Override
    public boolean isCompatible(final ItemStack otherAugment) {
        final IAugment a = (IAugment)otherAugment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
        if (a != null && a instanceof ICustomCasterAugment) {
            final ICustomCasterAugment aug = (ICustomCasterAugment)a;
            return !aug.getStrengthProvider().func_77977_a().equals(this.strength.func_77977_a());
        }
        return true;
    }
    
    @Override
    public void setStrengthProvider(final ItemStack s) {
        this.strength = s.func_77946_l();
        this.strengthLoc = (this.strength.func_77942_o() ? new ResourceLocation(this.strength.func_77978_p().func_74779_i("id")) : null);
    }
    
    @Override
    public ItemStack getStrengthProvider() {
        return this.strength;
    }
    
    @Override
    public void setEffectProvider(final ItemStack e) {
        this.effect = e.func_77946_l();
        this.effectLoc = (this.effect.func_77942_o() ? new ResourceLocation(this.effect.func_77978_p().func_74779_i("id")) : null);
    }
    
    @Override
    public ItemStack getEffectProvider() {
        return this.effect;
    }
    
    @Override
    public boolean hasAdditionalAugmentTooltip() {
        return true;
    }
    
    @Override
    public void appendAdditionalAugmentTooltip(final List<String> tooltip) {
        tooltip.add(new TextComponentTranslation(this.strength.func_77977_a(), new Object[0]).func_150254_d());
        CasterAugmentBuilder.getStrengthProvider(ItemCustomCasterStrengthProvider.getProviderID(this.strength)).appendAdditionalTooltip(this.strength, tooltip);
        tooltip.add(new TextComponentTranslation(this.effect.func_77977_a(), new Object[0]).func_150254_d());
        CasterAugmentBuilder.getEffectProvider(ItemCustomCasterEffectProvider.getProviderID(this.effect)).appendAdditionalTooltip(this.effect, tooltip);
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("strength", 10)) {
            this.strength = new ItemStack(nbt.func_74775_l("strength"));
            this.strengthLoc = (this.strength.func_77942_o() ? new ResourceLocation(this.strength.func_77978_p().func_74779_i("id")) : null);
        }
        if (nbt.func_150297_b("effect", 10)) {
            this.effect = new ItemStack(nbt.func_74775_l("effect"));
            this.effectLoc = (this.effect.func_77942_o() ? new ResourceLocation(this.effect.func_77978_p().func_74779_i("id")) : null);
        }
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        if (!this.strength.func_190926_b()) {
            tag.func_74782_a("strength", (NBTBase)this.strength.serializeNBT());
        }
        if (!this.effect.func_190926_b()) {
            tag.func_74782_a("effect", (NBTBase)this.effect.serializeNBT());
        }
        return tag;
    }
}
