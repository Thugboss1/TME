// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion.blood;

import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.items.IBloodPotionEffect;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.hunter.IHunterMob;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.util.text.TextFormatting;
import de.teamlapen.lib.lib.util.UtilLib;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import java.util.List;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IBloodPotionCategory;
import de.teamlapen.vampirism.api.items.IBloodPotionRegistry;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.api.items.IBloodPotionPropertyRandomizer;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Items;
import de.teamlapen.vampirism.api.VampirismAPI;

public class BloodPotions
{
    public static void register() {
        final IBloodPotionRegistry registry = VampirismAPI.bloodPotionRegistry();
        final IBloodPotionCategory normalBodyBoost = registry.getOrCreateCategory("nbb", false, "text.vampirism.blood_potion.category.normal_body_boost");
        normalBodyBoost.addItems(Items.field_151034_e, Items.field_151083_be, Items.field_151157_am, Items.field_151168_bH, Items.field_151025_P);
        registry.registerPotionEffect("vampirism:speed", normalBodyBoost, false, MobEffects.field_76424_c, 30, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 6000, 0));
        registry.registerPotionEffect("vampirism:jump", normalBodyBoost, false, MobEffects.field_76430_j, 25, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 5000, 0));
        registry.registerPotionEffect("vampirism:health", normalBodyBoost, false, MobEffects.field_180152_w, 25, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 5000, 0));
        registry.registerPotionEffect("vampirism:resistance", normalBodyBoost, false, MobEffects.field_76429_m, 30, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 6000, 0));
        final IBloodPotionCategory specialBodyBoost = registry.getOrCreateCategory("sbb", false, "text.vampirism.blood_potion.category.special_body_boost");
        specialBodyBoost.addItems(Items.field_151153_ao, Items.field_151150_bK);
        registry.registerPotionEffect("vampirism:specialSpeed", specialBodyBoost, false, MobEffects.field_76424_c, 15, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 1500, 2));
        registry.registerPotionEffect("vampirism:specialJump", specialBodyBoost, false, MobEffects.field_76430_j, 10, new IBloodPotionPropertyRandomizer.SimpleRandomizer(400, 1000, 2));
        registry.registerPotionEffect("vampirism:specialHealth", specialBodyBoost, false, MobEffects.field_180152_w, 10, new IBloodPotionPropertyRandomizer.SimpleRandomizer(400, 1000, 2));
        registry.registerPotionEffect("vampirism:specialResistance", specialBodyBoost, false, MobEffects.field_76429_m, 15, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 1500, 2));
        final IBloodPotionCategory normalVampireSkills = registry.getOrCreateCategory("nvs", false, "text.vampirism.blood_potion.category.normal_vampire_skills");
        normalVampireSkills.addItems(ModItems.vampire_fang, ModItems.blood_bottle, ModItems.item_coffin);
        registry.registerPotionEffect("vampirism:nightVision", normalVampireSkills, false, MobEffects.field_76439_r, 20, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 6000, 0));
        final IBloodPotionCategory specialVampireSkills = registry.getOrCreateCategory("svs", false, "text.vampirism.blood_potion.category.special_vampire_skills");
        specialVampireSkills.addItems(ModItems.pure_blood);
        registry.registerPotionEffect("vampirism:disguise", specialVampireSkills, false, ModPotions.disguise_as_vampire, 5, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 1500, 0));
        registry.registerPotionEffect("vampirism:specialNightVision", specialVampireSkills, false, MobEffects.field_76439_r, 20, new IBloodPotionPropertyRandomizer.SimpleRandomizer(1000, 24000, 0));
        final IBloodPotionCategory specialOtherEffects = registry.getOrCreateCategory("so", false, "text.vampirism.blood_potion.category.special_other");
        specialOtherEffects.addItems(Items.field_151045_i);
        registry.registerPotionEffect("vampirism:invisibility", specialOtherEffects, false, MobEffects.field_76441_p, 10, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 6000, 0));
        final IBloodPotionCategory badOtherEffects = registry.getOrCreateCategory("o", true, "text.vampirism.blood_potion.category.bad_others");
        registry.registerPotionEffect("vampirism:weakness", badOtherEffects, true, MobEffects.field_76437_t, 30, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 6000, 1));
        registry.registerPotionEffect("vampirism:shortNausea", badOtherEffects, true, MobEffects.field_76431_k, 20, new IBloodPotionPropertyRandomizer.SimpleRandomizer(300, 700, 0));
        registry.registerPotionEffect("vampirism:slowness", badOtherEffects, true, MobEffects.field_76421_d, 30, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 5000, 0));
        registry.registerPotionEffect("vampirism:hunger", badOtherEffects, true, MobEffects.field_76438_s, 25, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 5000, 0));
        registry.registerPotionEffect("vampirism:specialWeakness", badOtherEffects, true, MobEffects.field_76437_t, 15, new IBloodPotionPropertyRandomizer.SimpleRandomizer(600, 1500, 2));
        registry.registerPotionEffect("vampirism:specialSlowness", badOtherEffects, true, MobEffects.field_76421_d, 10, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 1000, 2));
        registry.registerPotionEffect("vampirism:longNausea", badOtherEffects, true, MobEffects.field_76431_k, 2, new IBloodPotionPropertyRandomizer.SimpleRandomizer(500, 1000, 2));
    }
    
    public static void addTooltip(final ItemStack stack, final List<String> tooltip, final IHunterPlayer player) {
        final ISkillHandler<IHunterPlayer> skillHandler = player.getSkillHandler();
        final List<ConfiguredEffect> effects = stack.func_77942_o() ? readEffectsFromNBT(stack.func_77978_p()) : Lists.newArrayList();
        Random identifyRandom = null;
        if (skillHandler.isSkillEnabled(HunterSkills.blood_potion_identify_some)) {
            final NBTTagCompound nbt = stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound();
            int seed;
            if (nbt.func_74764_b("ident_seed")) {
                seed = nbt.func_74762_e("ident_seed");
            }
            else {
                seed = stack.hashCode();
            }
            identifyRandom = new Random(seed);
        }
        for (final ConfiguredEffect effect : effects) {
            String text;
            if (identifyRandom != null && identifyRandom.nextBoolean()) {
                text = effect.getEffect().getLocName(effect.properties);
            }
            else {
                text = UtilLib.translate("text.vampirism.unknown");
            }
            if (skillHandler.isSkillEnabled(HunterSkills.blood_potion_good_or_bad)) {
                if (effect.getEffect().isBad()) {
                    text = TextFormatting.DARK_RED + text;
                }
                else {
                    text = TextFormatting.DARK_GREEN + text;
                }
            }
            tooltip.add(text);
        }
    }
    
    public static void applyEffects(final ItemStack stack, final EntityLivingBase entity) {
        if (!stack.func_77942_o()) {
            return;
        }
        final List<ConfiguredEffect> effects = readEffectsFromNBT(stack.func_77978_p());
        boolean flag = entity instanceof IHunterMob;
        float durationMult = 1.0f;
        if (!flag && entity instanceof EntityPlayer) {
            final IHunterPlayer hunterPlayer = HunterPlayer.get((EntityPlayer)entity);
            if (hunterPlayer.getLevel() > 0) {
                flag = true;
                if (hunterPlayer.getSkillHandler().isSkillEnabled(HunterSkills.blood_potion_duration)) {
                    durationMult += (float)0.3;
                }
            }
        }
        if (flag) {
            for (final ConfiguredEffect effect : effects) {
                effect.getEffect().onActivated(entity, effect.getProperties(), durationMult);
            }
        }
    }
    
    @Nonnull
    private static List<ConfiguredEffect> readEffectsFromNBT(final NBTTagCompound nbt) {
        final List<ConfiguredEffect> effects = Lists.newArrayList();
        final NBTTagCompound effectsTag = nbt.func_74775_l("effects");
        for (final String id : effectsTag.func_150296_c()) {
            final NBTTagCompound properties = effectsTag.func_74775_l(id);
            final IBloodPotionEffect effect = VampirismAPI.bloodPotionRegistry().getEffectFromId(id);
            if (effect == null) {
                VampirismMod.log.w("BloodPotions", "Cannot find effect with id %s", id);
            }
            else {
                effects.add(new ConfiguredEffect(effect, properties));
            }
        }
        return effects;
    }
    
    public static void chooseAndAddEffects(@Nonnull final ItemStack stack, @Nonnull final IHunterPlayer crafter, @Nullable final ItemStack extraItem) {
        final List<ConfiguredEffect> effects = Lists.newArrayList();
        final IBloodPotionRegistry registry = VampirismAPI.bloodPotionRegistry();
        final Random rnd = crafter.getRepresentingPlayer().func_70681_au();
        final ISkillHandler<IHunterPlayer> skillHandler = crafter.getSkillHandler();
        int good = rnd.nextInt(2) + 1;
        if (rnd.nextInt(10) == 0) {
            good = 3;
        }
        int badReductions = 0;
        if (skillHandler.isSkillEnabled(HunterSkills.blood_potion_less_bad)) {
            ++badReductions;
        }
        if (skillHandler.isSkillEnabled(HunterSkills.blood_potion_less_bad_2)) {
            ++badReductions;
        }
        int bad;
        if (badReductions == 1) {
            bad = ((rnd.nextInt(10) == 0) ? 2 : 1);
        }
        else if (badReductions == 2) {
            bad = rnd.nextInt(2);
        }
        else {
            bad = ((rnd.nextInt(10) == 0) ? 3 : (rnd.nextInt(2) + 1));
        }
        for (int extra = 0, i = 0; i < good + bad + extra; ++i) {
            final IBloodPotionEffect effect = registry.getRandomEffect(extraItem, i >= good + extra, rnd);
            boolean valid = true;
            for (final ConfiguredEffect effect2 : effects) {
                if (!effect2.getEffect().canCoexist(effect)) {
                    extra = Math.min(extra + 1, 5);
                    valid = false;
                }
            }
            if (valid) {
                effects.add(new ConfiguredEffect(effect, effect.getRandomProperties(rnd)));
            }
        }
        addEffects(stack, effects);
    }
    
    private static void addEffects(final ItemStack stack, final List<ConfiguredEffect> effects) {
        final NBTTagCompound nbt = stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound();
        final NBTTagCompound effectTag = new NBTTagCompound();
        for (final ConfiguredEffect effect : effects) {
            effectTag.func_74782_a(effect.getEffect().getId(), (NBTBase)effect.getProperties());
        }
        nbt.func_74782_a("effects", (NBTBase)effectTag);
        if (!nbt.func_74764_b("ident_seed")) {
            final int seed = stack.hashCode();
            nbt.func_74768_a("ident_seed", seed);
        }
        stack.func_77982_d(nbt);
    }
    
    @Nonnull
    public static List<String> getLocalizedCategoryHint(final ItemStack extra) {
        final IBloodPotionRegistry registry = VampirismAPI.bloodPotionRegistry();
        return registry.getLocCategoryDescForItem(extra);
    }
    
    private static class ConfiguredEffect
    {
        private final IBloodPotionEffect effect;
        private final NBTTagCompound properties;
        
        private ConfiguredEffect(final IBloodPotionEffect effect, final NBTTagCompound properties) {
            this.effect = effect;
            this.properties = properties;
        }
        
        public IBloodPotionEffect getEffect() {
            return this.effect;
        }
        
        public NBTTagCompound getProperties() {
            return this.properties;
        }
        
        @Override
        public String toString() {
            return "ConfEffect{effect=" + this.effect + ", properties=" + this.properties + '}';
        }
    }
}
