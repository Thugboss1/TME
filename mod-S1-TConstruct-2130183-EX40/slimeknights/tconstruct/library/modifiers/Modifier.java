// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.modifiers;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLivingBase;
import java.util.Optional;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import java.util.Iterator;
import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.enchantment.Enchantment;
import java.util.Set;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.Arrays;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.Util;
import com.google.common.collect.Lists;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.List;
import java.util.Random;
import slimeknights.mantle.util.RecipeMatchRegistry;

public abstract class Modifier extends RecipeMatchRegistry implements IModifier
{
    public static final String LOC_Name = "modifier.%s.name";
    public static final String LOC_Desc = "modifier.%s.desc";
    public static final String LOC_Extra = "modifier.%s.extra";
    protected static final Random random;
    public final String identifier;
    protected final List<ModifierAspect> aspects;
    private static final AttributeModifier ANTI_KNOCKBACK_MOD;
    
    public Modifier(final String identifier) {
        this.aspects = Lists.newLinkedList();
        this.identifier = Util.sanitizeLocalizationString(identifier);
        TinkerRegistry.registerModifier(this);
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public boolean isHidden() {
        return false;
    }
    
    protected void addAspects(final ModifierAspect... aspects) {
        this.aspects.addAll(Arrays.asList(aspects));
    }
    
    public final boolean canApply(final ItemStack stack, final ItemStack original) throws TinkerGuiException {
        final Set<Enchantment> enchantments = EnchantmentHelper.func_82781_a(stack).keySet();
        final NBTTagList traits = TagUtil.getTraitsTagList(stack);
        for (int i = 0; i < traits.func_74745_c(); ++i) {
            final String id = traits.func_150307_f(i);
            final ITrait trait = TinkerRegistry.getTrait(id);
            if (trait != null) {
                if (!this.canApplyTogether(trait) || !trait.canApplyTogether(this)) {
                    throw new TinkerGuiException(Util.translateFormatted("gui.error.incompatible_trait", this.getLocalizedName(), trait.getLocalizedName()));
                }
                canApplyWithEnchantment(trait, enchantments);
            }
        }
        final NBTTagList modifiers = TagUtil.getBaseModifiersTagList(stack);
        for (int j = 0; j < modifiers.func_74745_c(); ++j) {
            final String id2 = modifiers.func_150307_f(j);
            final IModifier mod = TinkerRegistry.getModifier(id2);
            if (mod != null) {
                if (!this.canApplyTogether(mod) || !mod.canApplyTogether(this)) {
                    throw new TinkerGuiException(Util.translateFormatted("gui.error.incompatible_modifiers", this.getLocalizedName(), mod.getLocalizedName()));
                }
                canApplyWithEnchantment(mod, enchantments);
            }
        }
        canApplyWithEnchantment(this, enchantments);
        for (final ModifierAspect aspect : this.aspects) {
            if (!aspect.canApply(stack, original)) {
                return false;
            }
        }
        return this.canApplyCustom(stack);
    }
    
    private static void canApplyWithEnchantment(final IToolMod iToolMod, final Set<Enchantment> enchantments) throws TinkerGuiException {
        for (final Enchantment enchantment : enchantments) {
            if (!iToolMod.canApplyTogether(enchantment)) {
                final String enchName = I18n.func_74838_a(enchantment.func_77320_a());
                throw new TinkerGuiException(Util.translateFormatted("gui.error.incompatible_enchantments", iToolMod.getLocalizedName(), enchName));
            }
        }
    }
    
    public boolean canApplyTogether(final Enchantment enchantment) {
        return true;
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return true;
    }
    
    protected boolean canApplyCustom(final ItemStack stack) throws TinkerGuiException {
        return true;
    }
    
    public void updateNBT(final NBTTagCompound modifierTag) {
    }
    
    public void apply(final ItemStack stack) {
        final NBTTagCompound root = TagUtil.getTagSafe(stack);
        this.apply(root);
        stack.func_77982_d(root);
    }
    
    public void apply(final NBTTagCompound root) {
        if (!TinkerUtil.hasModifier(root, this.getIdentifier())) {
            final NBTTagList tagList = TagUtil.getBaseModifiersTagList(root);
            tagList.func_74742_a((NBTBase)new NBTTagString(this.getIdentifier()));
            TagUtil.setBaseModifiersTagList(root, tagList);
        }
        NBTTagCompound modifierTag = new NBTTagCompound();
        final NBTTagList tagList = TagUtil.getModifiersTagList(root);
        final int index = TinkerUtil.getIndexInList(tagList, this.identifier);
        if (index >= 0) {
            modifierTag = tagList.func_150305_b(index);
        }
        for (final ModifierAspect aspect : this.aspects) {
            aspect.updateNBT(root, modifierTag);
        }
        this.updateNBT(modifierTag);
        if (!modifierTag.func_82582_d()) {
            final ModifierNBT data = ModifierNBT.readTag(modifierTag);
            if (!this.identifier.equals(data.identifier)) {
                data.identifier = this.identifier;
                data.write(modifierTag);
            }
        }
        if (index >= 0) {
            tagList.func_150304_a(index, (NBTBase)modifierTag);
        }
        else {
            tagList.func_74742_a((NBTBase)modifierTag);
        }
        TagUtil.setModifiersTagList(root, tagList);
        this.applyEffect(root, modifierTag);
    }
    
    public String getTooltip(final NBTTagCompound modifierTag, final boolean detailed) {
        final StringBuilder sb = new StringBuilder();
        final ModifierNBT data = ModifierNBT.readTag(modifierTag);
        sb.append(this.getLocalizedName());
        if (data.level > 1) {
            sb.append(" ");
            sb.append(TinkerUtil.getRomanNumeral(data.level));
        }
        return sb.toString();
    }
    
    public String getLeveledTooltip(final NBTTagCompound modifierTag, final boolean detailed) {
        final ModifierNBT data = ModifierNBT.readInteger(modifierTag);
        return this.getLeveledTooltip(data.level, detailed ? (" " + data.extraInfo) : "");
    }
    
    public String getLeveledTooltip(final int level, @Nullable final String suffix) {
        String basic = this.getLocalizedName();
        if (level == 0) {
            return basic;
        }
        if (level > 1) {
            basic = basic + " " + TinkerUtil.getRomanNumeral(level);
        }
        for (int i = level; i > 1; --i) {
            if (I18n.func_94522_b(String.format("modifier.%s.name" + i, this.getIdentifier()))) {
                basic = I18n.func_74838_a(String.format("modifier.%s.name" + i, this.getIdentifier()));
                break;
            }
        }
        if (suffix != null) {
            basic += suffix;
        }
        return basic;
    }
    
    public String getLocalizedName() {
        return Util.translate("modifier.%s.name", this.getIdentifier());
    }
    
    public String getLocalizedDesc() {
        return Util.translate("modifier.%s.desc", this.getIdentifier());
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        return (List<String>)ImmutableList.of();
    }
    
    public boolean equalModifier(final NBTTagCompound modifierTag1, final NBTTagCompound modifierTag2) {
        final ModifierNBT data1 = ModifierNBT.readTag(modifierTag1);
        final ModifierNBT data2 = ModifierNBT.readTag(modifierTag2);
        return data1.identifier.equals(data2.identifier) && data1.level == data2.level;
    }
    
    public boolean hasTexturePerMaterial() {
        return false;
    }
    
    protected static boolean attackEntitySecondary(final DamageSource source, final float damage, final Entity entity, final boolean ignoreInvulv, final boolean resetInvulv) {
        return attackEntitySecondary(source, damage, entity, ignoreInvulv, resetInvulv, true);
    }
    
    protected static boolean attackEntitySecondary(final DamageSource source, final float damage, final Entity entity, final boolean ignoreInvulv, final boolean resetInvulv, final boolean noKnockback) {
        final Optional<EntityLivingBase> entityLivingBase = Optional.of(entity).filter(e -> e instanceof EntityLivingBase).map(e -> (EntityLivingBase)e);
        final Optional<IAttributeInstance> knockbackAttribute = entityLivingBase.map(living -> living.func_110148_a(SharedMonsterAttributes.field_111266_c)).filter(attribute -> !attribute.func_180374_a(Modifier.ANTI_KNOCKBACK_MOD));
        final float oldLastDamage = entityLivingBase.map(living -> living.field_110153_bc).orElse(0.0f);
        if (noKnockback) {
            knockbackAttribute.ifPresent(attribute -> attribute.func_111121_a(Modifier.ANTI_KNOCKBACK_MOD));
        }
        if (ignoreInvulv) {
            entity.field_70172_ad = 0;
        }
        final boolean hit = entity.func_70097_a(source, damage);
        entityLivingBase.ifPresent(living -> living.field_110153_bc += oldLastDamage);
        if (hit && resetInvulv) {
            entity.field_70172_ad = 0;
        }
        if (noKnockback) {
            knockbackAttribute.ifPresent(attribute -> attribute.func_111124_b(Modifier.ANTI_KNOCKBACK_MOD));
        }
        return hit;
    }
    
    public boolean hasItemsToApplyWith() {
        return !this.items.isEmpty();
    }
    
    static {
        random = new Random();
        ANTI_KNOCKBACK_MOD = new AttributeModifier("Anti Modifier Knockback", 1.0, 0);
    }
}
