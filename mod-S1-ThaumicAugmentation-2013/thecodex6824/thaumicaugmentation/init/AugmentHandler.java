// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thecodex6824.thaumicaugmentation.api.augment.builder.caster.IBuilderCasterEffectProvider;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.api.aspect.AspectElementInteractionManager;
import thaumcraft.api.casters.FocusNode;
import thaumcraft.api.casters.FocusPackage;
import thaumcraft.api.casters.FocusModSplit;
import thaumcraft.api.casters.FocusEffect;
import java.util.Collection;
import thaumcraft.api.casters.IFocusElement;
import java.util.ArrayDeque;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import thecodex6824.thaumicaugmentation.api.aspect.AspectUtil;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.IBuilderCasterStrengthProvider;
import net.minecraft.util.ResourceLocation;

public class AugmentHandler
{
    public static void registerAugmentBuilderComponents() {
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_experience"), new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                if (entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    return Math.max(Math.min(player.field_71068_ca * TAConfig.experienceModifierScale.getValue(), TAConfig.experienceModifierCap.getValue()), TAConfig.experienceModifierBase.getValue());
                }
                return 1.0;
            }
        });
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_elemental"), new IBuilderCasterStrengthProvider() {
            private Aspect getAspect(final ItemStack stack) {
                if (!stack.func_77942_o() || Aspect.getAspect(stack.func_77978_p().func_74779_i("aspect")) == null) {
                    return Aspect.ORDER;
                }
                return Aspect.getAspect(stack.func_77978_p().func_74779_i("aspect"));
            }
            
            @Override
            public void appendAdditionalTooltip(final ItemStack component, final List<String> tooltip) {
                final Aspect aspect = this.getAspect(component);
                tooltip.add("  " + new TextComponentTranslation("thaumicaugmentation.text.elemental_aspect", new Object[] { AspectUtil.getChatColorForAspect(aspect) + aspect.getName() + TextFormatting.RESET }).func_150254_d());
            }
            
            @Override
            public int calculateTintColor(final ICustomCasterAugment augment) {
                return this.getAspect(augment.getStrengthProvider()).getColor();
            }
            
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                double totalMultiplier = 1.0;
                final ArrayDeque<IFocusElement> nodes = new ArrayDeque<IFocusElement>(focus.getFocus().nodes);
                while (!nodes.isEmpty()) {
                    final IFocusElement node = nodes.pop();
                    if (node instanceof FocusEffect && ((FocusEffect)node).getAspect() == this.getAspect(augment.getStrengthProvider())) {
                        totalMultiplier *= TAConfig.elementalModifierPositiveFactor.getValue();
                    }
                    else if (node instanceof FocusModSplit) {
                        for (final FocusPackage f : ((FocusModSplit)node).getSplitPackages()) {
                            nodes.addAll((Collection<?>)f.nodes);
                        }
                    }
                    else {
                        if (!(node instanceof FocusNode) || !AspectElementInteractionManager.getNegativeAspects(this.getAspect(augment.getStrengthProvider())).contains(((FocusNode)node).getAspect())) {
                            continue;
                        }
                        totalMultiplier *= TAConfig.elementalModifierNegativeFactor.getValue();
                    }
                }
                return totalMultiplier;
            }
        }, stack -> stack.func_77978_p().func_74778_a("aspect", Aspect.ORDER.getTag()));
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_overworld"), new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                return TAConfig.dimensionalModifierOverworldDims.getValue().contains(entity.field_71093_bK) ? TAConfig.dimensionalModifierOverworldPostiveFactor.getValue() : TAConfig.dimensionalModifierOverworldNegativeFactor.getValue();
            }
        });
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_nether"), new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                return TAConfig.dimensionalModifierNetherDims.getValue().contains(entity.field_71093_bK) ? TAConfig.dimensionalModifierNetherPostiveFactor.getValue() : TAConfig.dimensionalModifierNetherNegativeFactor.getValue();
            }
        });
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_end"), new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                return TAConfig.dimensionalModifierEndDims.getValue().contains(entity.field_71093_bK) ? TAConfig.dimensionalModifierEndPostiveFactor.getValue() : TAConfig.dimensionalModifierEndNegativeFactor.getValue();
            }
        });
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_emptiness"), new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity entity) {
                return TAConfig.dimensionalModifierEmptinessDims.getValue().contains(entity.field_71093_bK) ? TAConfig.dimensionalModifierEmptinessPostiveFactor.getValue() : TAConfig.dimensionalModifierEmptinessNegativeFactor.getValue();
            }
        });
        CasterAugmentBuilder.registerStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_frenzy"), new IBuilderCasterStrengthProvider() {
            @Override
            public void onTick(final ICustomCasterAugment augment, final Entity user) {
                final ItemStack stack = augment.getStrengthProvider();
                if (stack.func_77942_o() && stack.func_77978_p().func_74762_e("frenzyCooldown") > 0) {
                    final int newCooldown = stack.func_77978_p().func_74762_e("frenzyCooldown") - 1;
                    if (newCooldown == 0) {
                        stack.func_77978_p().func_74768_a("frenzy", 0);
                        stack.func_77978_p().func_74768_a("frenzyCooldown", -1);
                    }
                    else {
                        stack.func_77978_p().func_74768_a("frenzyCooldown", newCooldown);
                    }
                }
            }
            
            @Override
            public void onUnequip(final ICustomCasterAugment augment, final Entity user) {
                final ItemStack stack = augment.getStrengthProvider();
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74768_a("frenzy", 0);
                stack.func_77978_p().func_74768_a("frenzyCooldown", -1);
            }
            
            @Override
            public void onHurtEntity(final ICustomCasterAugment augment, final Entity user, final Entity attacked) {
                final ItemStack stack = augment.getStrengthProvider();
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74768_a("frenzy", Math.min(stack.func_77978_p().func_74762_e("frenzy") + 1, TAConfig.frenzyModifierMaxLevel.getValue()));
                stack.func_77978_p().func_74768_a("frenzyCooldown", (int)TAConfig.frenzyModifierCooldown.getValue());
            }
            
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity user) {
                final ItemStack stack = augment.getStrengthProvider();
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                return 1.0 + stack.func_77978_p().func_74762_e("frenzy") * TAConfig.frenzyModifierScaleFactor.getValue();
            }
        });
        CasterAugmentBuilder.registerEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_power"), new IBuilderCasterEffectProvider() {
            @Override
            public void apply(final ICustomCasterAugment augment, final Entity entity, final ItemStack caster, final FocusWrapper focus, final double strength) {
                focus.setFocusPower(focus.getFocusPower() + (focus.getOriginalFocusPower() * (float)strength - focus.getOriginalFocusPower()));
            }
        });
        CasterAugmentBuilder.registerEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_cast_speed"), new IBuilderCasterEffectProvider() {
            @Override
            public void apply(final ICustomCasterAugment augment, final Entity entity, final ItemStack caster, final FocusWrapper focus, final double strength) {
                focus.setCooldown((int)Math.ceil(focus.getCooldown() * (1.0 / strength)));
            }
        });
        CasterAugmentBuilder.registerEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_cost"), new IBuilderCasterEffectProvider() {
            @Override
            public void apply(final ICustomCasterAugment augment, final Entity entity, final ItemStack caster, final FocusWrapper focus, final double strength) {
                focus.setVisCost(focus.getVisCost() * (float)(1.0 / strength));
            }
        });
    }
}
