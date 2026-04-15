// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api;

import net.minecraft.init.Blocks;
import net.minecraft.util.text.TextFormatting;
import java.util.HashSet;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import java.util.ArrayList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import com.gamerforea.eventhelper.util.EventUtils;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import com.meteor.extrabotany.common.crafting.recipe.RecipeOmniviolet;
import com.meteor.extrabotany.common.crafting.recipe.RecipeStonesia;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import java.util.List;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.lexicon.KnowledgeType;
import net.minecraft.block.state.IBlockState;

public class ExtraBotanyAPI
{
    public static IBlockState dimensionState;
    public static final KnowledgeType dreamKnowledge;
    public static LexiconCategory dreamCategory;
    public static final List<RecipePedestal> pedestalRecipes;
    public static final List<RecipeStonesia> stonesiaRecipes;
    public static final List<RecipeOmniviolet> omnivioletRecipes;
    public static final ItemArmor.ArmorMaterial orichalcosArmorMaterial;
    public static final ItemArmor.ArmorMaterial shadowiumArmorMaterial;
    public static final Item.ToolMaterial shadowiumToolMaterial;
    public static final ItemArmor.ArmorMaterial goblinslayerArmorMaterial;
    public static final Item.ToolMaterial manasteelHammer;
    public static final Item.ToolMaterial elementiumHammer;
    public static final Item.ToolMaterial terrasteelHammer;
    public static final Item.ToolMaterial ultimateHammer;
    public static final Set<Block> gaiaBreakBlacklist;
    
    public static void blacklistBlockFromGaiaGuardian(final Block block) {
        ExtraBotanyAPI.gaiaBreakBlacklist.add(block);
    }
    
    public static RecipeManaInfusion registerManaDimensionRecipe(final ItemStack output, final Object input, final int mana) {
        final RecipeManaInfusion recipe = BotaniaAPI.registerManaInfusionRecipe(output, input, mana);
        recipe.setCatalyst(ExtraBotanyAPI.dimensionState);
        return recipe;
    }
    
    public static RecipePedestal registerPedestalRecipe(final ItemStack output, final ItemStack input) {
        final RecipePedestal recipe = new RecipePedestal(output, input);
        ExtraBotanyAPI.pedestalRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeStonesia registerStonesiaRecipe(final int output, final Object input) {
        final RecipeStonesia recipe = new RecipeStonesia(output, input);
        ExtraBotanyAPI.stonesiaRecipes.add(recipe);
        return recipe;
    }
    
    public static RecipeOmniviolet registerOmnivioletRecipe(final int output, final ItemStack input) {
        final RecipeOmniviolet recipe = new RecipeOmniviolet(output, input);
        ExtraBotanyAPI.omnivioletRecipes.add(recipe);
        return recipe;
    }
    
    public static void unlockAdvancement(final EntityPlayer player, final String name) {
        if (player instanceof EntityPlayerMP) {
            final PlayerAdvancements advancements = ((EntityPlayerMP)player).func_192039_O();
            final AdvancementManager manager = ((WorldServer)player.func_130014_f_()).func_191952_z();
            final Advancement advancement = manager.func_192778_a(new ResourceLocation("extrabotany", "main/" + name));
            if (advancement != null) {
                advancements.func_192750_a(advancement, "ebt_trigger");
            }
        }
    }
    
    public static boolean cantAttack(final EntityLivingBase attacker, final EntityLivingBase target) {
        return ExtraBotany.isTableclothServer && attacker instanceof EntityPlayer && EventUtils.cantAttack((EntityPlayer)attacker, (Entity)target);
    }
    
    public static float dealTrueDamage(final EntityLivingBase player, final EntityLivingBase target, float amount) {
        float result = 0.0f;
        if (target == null) {
            return result;
        }
        if (!(target instanceof EntityLivingBase)) {
            return result;
        }
        if (!target.func_70089_S()) {
            return result;
        }
        if (amount < 0.0f) {
            return result;
        }
        if (player != null && cantAttack(player, target)) {
            return result;
        }
        target.func_70097_a(DamageSource.field_76376_m.func_151518_m().func_76348_h(), 0.01f);
        final float health = target.func_110143_aJ();
        if (target instanceof EntityPlayer && ((EntityPlayer)target).func_184812_l_()) {
            return result;
        }
        if (ConfigHandler.ENABLE_TRUEDAMAGE) {
            if (!target.func_184222_aU()) {
                amount *= 0.5f;
            }
            if (health > 0.0f) {
                final float postHealth = Math.max(1.0f, health - amount);
                target.func_70606_j(postHealth);
                if (health <= amount) {
                    if (target instanceof EntityPlayer) {
                        target.func_174812_G();
                    }
                    else {
                        target.func_70097_a(DamageSource.field_76376_m.func_151518_m().func_76348_h(), 2.14748365E9f);
                    }
                }
                result = health - postHealth;
            }
        }
        else {
            target.func_70097_a(DamageSource.func_76354_b((Entity)player, (Entity)target), amount);
        }
        return result;
    }
    
    public static void addPotionEffect(final EntityLivingBase entity, final Potion potion, final int time, final int max, final boolean multi) {
        if (!entity.func_70644_a(potion)) {
            entity.func_70690_d(new PotionEffect(potion, time, 0));
        }
        else {
            final int amp = entity.func_70660_b(potion).func_76458_c();
            final int t = multi ? (time + 200 * amp) : time;
            entity.func_70690_d(new PotionEffect(potion, t, Math.min(max, amp + 1)));
        }
    }
    
    public static void addPotionEffect(final EntityLivingBase entity, final Potion potion, final int max) {
        addPotionEffect(entity, potion, 100, max, false);
    }
    
    static {
        pedestalRecipes = new ArrayList<RecipePedestal>();
        stonesiaRecipes = new ArrayList<RecipeStonesia>();
        omnivioletRecipes = new ArrayList<RecipeOmniviolet>();
        orichalcosArmorMaterial = EnumHelper.addArmorMaterial("ORICHALCOS", "orichalcos", 50, new int[] { 4, 7, 8, 3 }, 50, SoundEvents.field_187716_o, 4.0f);
        shadowiumArmorMaterial = EnumHelper.addArmorMaterial("SHADOWIUM", "shadowium", 23, new int[] { 3, 7, 6, 3 }, 28, SoundEvents.field_187713_n, 1.5f);
        shadowiumToolMaterial = EnumHelper.addToolMaterial("SHADOWIUM", 3, 880, 6.5f, 2.0f, 12);
        goblinslayerArmorMaterial = EnumHelper.addArmorMaterial("GOBLINSLAYER", "goblinslayer", 21, new int[] { 3, 6, 6, 3 }, 40, SoundEvents.field_187725_r, 2.5f);
        manasteelHammer = EnumHelper.addToolMaterial("MANASTEELHAMMER", 3, 400, 6.8f, 2.0f, 20);
        elementiumHammer = EnumHelper.addToolMaterial("ELEMENTIUMHAMMER", 3, 900, 6.8f, 2.0f, 20);
        terrasteelHammer = EnumHelper.addToolMaterial("TERRASTEELHAMMER", 4, 3000, 9.8f, 3.0f, 26);
        ultimateHammer = EnumHelper.addToolMaterial("ULTIMATEHAMMER", 4, 3000, 10.5f, 3.0f, 40);
        gaiaBreakBlacklist = new HashSet<Block>();
        dreamKnowledge = BotaniaAPI.registerKnowledgeType("dream", TextFormatting.DARK_RED, false);
        blacklistBlockFromGaiaGuardian((Block)Blocks.field_150461_bJ);
    }
}
