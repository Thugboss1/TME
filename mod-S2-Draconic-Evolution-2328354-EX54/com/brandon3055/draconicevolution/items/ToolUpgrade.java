// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Locale;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import java.util.Collection;
import com.brandon3055.draconicevolution.api.fusioncrafting.FusionRecipeAPI;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import java.util.List;
import com.brandon3055.draconicevolution.api.itemupgrade.FusionUpgradeRecipe;
import java.util.LinkedList;
import java.util.Map;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.items.ItemBCore;

public class ToolUpgrade extends ItemBCore implements IRenderOverride
{
    public static final Map<Integer, String> ID_TO_NAME;
    public static final Map<String, Integer> NAME_TO_ID;
    public static final Map<String, Integer> NAME_MAX_LEVEL;
    public static final String RF_CAPACITY = "rfCap";
    public static final String DIG_SPEED = "digSpeed";
    public static final String DIG_AOE = "digAOE";
    public static final String ATTACK_DAMAGE = "attackDmg";
    public static final String ATTACK_AOE = "attackAOE";
    public static final String ARROW_DAMAGE = "arrowDmg";
    public static final String DRAW_SPEED = "drawSpeed";
    public static final String ARROW_SPEED = "arrowSpeed";
    public static final String SHIELD_CAPACITY = "shieldCap";
    public static final String SHIELD_RECOVERY = "shieldRec";
    public static final String MOVE_SPEED = "moveSpeed";
    public static final String JUMP_BOOST = "jumpBoost";
    public static final Map<String, LinkedList<FusionUpgradeRecipe>> RECIPE_MAP;
    public static final List<IFusionRecipe> upgradeRecipes;
    private static final int[] UPGRADE_COST;
    private int tick;
    
    public ToolUpgrade() {
        this.func_77627_a(true);
    }
    
    private static void registerUpgrade(final int id, final String upgrade, final int maxLevel) {
        ToolUpgrade.ID_TO_NAME.put(id, upgrade);
        ToolUpgrade.NAME_TO_ID.put(upgrade, id);
        ToolUpgrade.NAME_MAX_LEVEL.put(upgrade, maxLevel);
    }
    
    private static void registerRecipe(final String name, final int level) {
        FusionUpgradeRecipe recipe = null;
        switch (level) {
            case 0: {
                recipe = new FusionUpgradeRecipe(name, new ItemStack((Item)DEFeatures.toolUpgrade, 1, (int)ToolUpgrade.NAME_TO_ID.get(name)), ToolUpgrade.UPGRADE_COST[level], level, level + 1, new Object[] { Items.field_151153_ao, Items.field_151153_ao, "gemDiamond", "gemDiamond", Items.field_151061_bv, Items.field_151061_bv, DEFeatures.draconicCore });
                break;
            }
            case 1: {
                recipe = new FusionUpgradeRecipe(name, new ItemStack((Item)DEFeatures.toolUpgrade, 1, (int)ToolUpgrade.NAME_TO_ID.get(name)), ToolUpgrade.UPGRADE_COST[level], level, level + 1, new Object[] { Items.field_151156_bN, Items.field_151156_bN, DEFeatures.draconicCore, DEFeatures.draconicCore, Items.field_151166_bC, Items.field_151166_bC, DEFeatures.wyvernCore });
                break;
            }
            case 2: {
                recipe = new FusionUpgradeRecipe(name, new ItemStack((Item)DEFeatures.toolUpgrade, 1, (int)ToolUpgrade.NAME_TO_ID.get(name)), ToolUpgrade.UPGRADE_COST[level], level, level + 1, new Object[] { Items.field_151156_bN, Items.field_151156_bN, DEFeatures.wyvernCore, DEFeatures.wyvernCore, Blocks.field_150475_bE, Blocks.field_150475_bE, DEFeatures.awakenedCore });
                break;
            }
            case 3: {
                recipe = new FusionUpgradeRecipe(name, new ItemStack((Item)DEFeatures.toolUpgrade, 1, (int)ToolUpgrade.NAME_TO_ID.get(name)), ToolUpgrade.UPGRADE_COST[level], level, level + 1, new Object[] { DEFeatures.wyvernCore, DEFeatures.wyvernCore, DEFeatures.awakenedCore, DEFeatures.awakenedCore, Blocks.field_150380_bt, Blocks.field_150380_bt, DEFeatures.chaoticCore });
                break;
            }
        }
        if (recipe != null) {
            if (!ToolUpgrade.RECIPE_MAP.containsKey(name)) {
                ToolUpgrade.RECIPE_MAP.put(name, new LinkedList<FusionUpgradeRecipe>());
            }
            ToolUpgrade.RECIPE_MAP.get(name).add(recipe);
            FusionRecipeAPI.addRecipe(recipe);
            ToolUpgrade.upgradeRecipes.add(recipe);
        }
    }
    
    public static Collection<IFusionRecipe> createUpgradeRecipes() {
        ToolUpgrade.upgradeRecipes.clear();
        for (final String upgrade : ToolUpgrade.NAME_TO_ID.keySet()) {
            for (int i = 0; i < ToolUpgrade.NAME_MAX_LEVEL.get(upgrade); ++i) {
                registerRecipe(upgrade, i);
            }
        }
        return ToolUpgrade.upgradeRecipes;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final Integer meta : ToolUpgrade.ID_TO_NAME.keySet()) {
                subItems.add((Object)new ItemStack((Item)this, 1, (int)meta));
            }
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + ToolUpgrade.ID_TO_NAME.get(stack.func_77952_i());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        if (!InfoHelper.isShiftKeyDown()) {
            tooltip.add(I18n.func_135052_a("upgrade.de.holdShiftForRecipes.info", new Object[] { TextFormatting.AQUA + "" + TextFormatting.ITALIC, TextFormatting.RESET + "" + TextFormatting.GRAY }));
        }
        else if (ToolUpgrade.ID_TO_NAME.containsKey(stack.func_77952_i()) && ToolUpgrade.RECIPE_MAP.containsKey(ToolUpgrade.ID_TO_NAME.get(stack.func_77952_i()))) {
            if (!InfoHelper.isCtrlKeyDown()) {
                this.tick = ClientEventHandler.elapsedTicks;
            }
            final LinkedList<FusionUpgradeRecipe> recipes = ToolUpgrade.RECIPE_MAP.get(ToolUpgrade.ID_TO_NAME.get(stack.func_77952_i()));
            final FusionUpgradeRecipe recipe = recipes.get(this.tick / 100 % recipes.size());
            tooltip.add(InfoHelper.ITC() + I18n.func_135052_a("upgrade.de.level.info", new Object[0]) + ": " + InfoHelper.HITC() + I18n.func_135052_a("upgrade.level." + (recipe.getRecipeTier() + 1), new Object[0]) + TextFormatting.DARK_GRAY + " " + (5 - this.tick % 100 / 20));
            for (final Object o : recipe.getRecipeIngredients()) {
                final ItemStack ingredient = OreDictHelper.resolveObject(o);
                if (!ingredient.func_190926_b()) {
                    tooltip.add("-" + ingredient.func_82833_r());
                }
            }
            tooltip.add(TextFormatting.BLUE + I18n.func_135052_a("upgrade.de.holdCTRLToPause.info", new Object[0]));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        for (final Integer meta : ToolUpgrade.ID_TO_NAME.keySet()) {
            final String fullName = "draconicevolution:" + feature.getName();
            final String variant = "type=" + ToolUpgrade.ID_TO_NAME.get(meta).toLowerCase(Locale.ENGLISH);
            ModelLoader.setCustomModelResourceLocation((Item)this, (int)meta, new ModelResourceLocation(fullName, variant));
        }
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    static {
        ID_TO_NAME = new HashMap<Integer, String>();
        NAME_TO_ID = new HashMap<String, Integer>();
        NAME_MAX_LEVEL = new HashMap<String, Integer>();
        RECIPE_MAP = new HashMap<String, LinkedList<FusionUpgradeRecipe>>();
        upgradeRecipes = new ArrayList<IFusionRecipe>();
        UPGRADE_COST = new int[] { 32000, 512000, 32000000, 256000000 };
        registerUpgrade(0, "rfCap", 4);
        registerUpgrade(1, "digSpeed", 4);
        registerUpgrade(2, "digAOE", 4);
        registerUpgrade(3, "attackDmg", 4);
        registerUpgrade(4, "attackAOE", 4);
        registerUpgrade(5, "arrowDmg", 4);
        registerUpgrade(6, "drawSpeed", 3);
        registerUpgrade(7, "arrowSpeed", 4);
        registerUpgrade(8, "shieldCap", 4);
        registerUpgrade(9, "shieldRec", 4);
        registerUpgrade(10, "moveSpeed", 4);
        registerUpgrade(11, "jumpBoost", 4);
    }
}
