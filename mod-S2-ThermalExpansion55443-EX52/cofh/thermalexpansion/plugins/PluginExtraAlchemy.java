// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.potion.PotionType;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;

public class PluginExtraAlchemy extends PluginTEBase
{
    public static final String MOD_ID = "extraalchemy";
    public static final String MOD_NAME = "Extra Alchemy";
    
    public PluginExtraAlchemy() {
        super("extraalchemy", "Extra Alchemy");
    }
    
    @Override
    public void initializeDelegate() {
        final PotionType fuse = this.getPotionType("fuse", "normal");
        final PotionType fuseStrong = this.getPotionType("fuse", "strong");
        final PotionType fuseQuick = this.getPotionType("fuse", "quick");
        final PotionType recall = this.getPotionType("recall", "normal");
        final PotionType recallStrong = this.getPotionType("recall", "strong");
        final PotionType recallLong = this.getPotionType("recall", "long");
        final PotionType sinking = this.getPotionType("sinking", "normal");
        final PotionType sinkingStrong = this.getPotionType("sinking", "strong");
        final PotionType sinkingLong = this.getPotionType("sinking", "long");
        final PotionType dislocation = this.getPotionType("dislocation", "normal");
        final PotionType dislocationStrong = this.getPotionType("dislocation", "strong");
        final PotionType dislocationLong = this.getPotionType("dislocation", "long");
        final PotionType magnetism = this.getPotionType("magnetism", "normal");
        final PotionType magnetismStrong = this.getPotionType("magnetism", "strong");
        final PotionType magnetismLong = this.getPotionType("magnetism", "long");
        final PotionType pyper = this.getPotionType("pyper", "normal");
        final PotionType pyperStrong = this.getPotionType("pyper", "strong");
        final PotionType pyperLong = this.getPotionType("pyper", "long");
        final PotionType pacifism = this.getPotionType("pacifism", "normal");
        final PotionType pacifismStrong = this.getPotionType("pacifism", "strong");
        final PotionType pacifismLong = this.getPotionType("pacifism", "long");
        final PotionType crumbling = this.getPotionType("crumbling", "normal");
        final PotionType crumblingStrong = this.getPotionType("crumbling", "strong");
        final PotionType crumblingLong = this.getPotionType("crumbling", "long");
        final PotionType photosynthesis = this.getPotionType("photosynthesis", "normal");
        final PotionType photosynthesisStrong = this.getPotionType("photosynthesis", "strong");
        final PotionType photosynthesisLong = this.getPotionType("photosynthesis", "long");
        final PotionType hurry = this.getPotionType("hurry", "normal");
        final PotionType hurryStrong = this.getPotionType("hurry", "strong");
        final PotionType hurryLong = this.getPotionType("hurry", "long");
        final PotionType reincarnation = this.getPotionType("reincarnation", "normal");
        final PotionType reincarnationStrong = this.getPotionType("reincarnation", "strong");
        final PotionType reincarnationLong = this.getPotionType("reincarnation", "long");
        final PotionType combustion = this.getPotionType("combustion", "normal");
        final PotionType combustionStrong = this.getPotionType("combustion", "strong");
        final PotionType combustionLong = this.getPotionType("combustion", "long");
        final PotionType learning = this.getPotionType("learning", "normal");
        final PotionType learningStrong = this.getPotionType("learning", "strong");
        final PotionType learningLong = this.getPotionType("learning", "long");
        final PotionType gravity = this.getPotionType("gravity", "normal");
        final PotionType gravityStrong = this.getPotionType("gravity", "strong");
        final PotionType gravityLong = this.getPotionType("gravity", "long");
        final PotionType leech = this.getPotionType("leech", "normal");
        final PotionType leechStrong = this.getPotionType("leech", "strong");
        final PotionType leechLong = this.getPotionType("leech", "long");
        final PotionType sails = this.getPotionType("sails", "normal");
        final PotionType sailsStrong = this.getPotionType("sails", "strong");
        final PotionType sailsLong = this.getPotionType("sails", "long");
        final PotionType beheading = this.getPotionType("beheading", "normal");
        final PotionType beheadingStrong = this.getPotionType("beheading", "strong");
        final PotionType beheadingLong = this.getPotionType("beheading", "long");
        final PotionType freezing = this.getPotionType("freezing", "");
        final PotionType concentration = this.getPotionType("concentration", "normal");
        final PotionType returnNormal = this.getPotionType("return", "normal");
        final PotionType cheatDeath = this.getPotionType("cheat_death", "normal");
        final PotionType charged = this.getPotionType("charged", "normal");
        final PotionType charged2 = this.getPotionType("charged2", "normal");
        final PotionType detection = this.getPotionType("detection", "normal");
        final PotionType dispel = this.getPotionType("dispel", "normal");
        final ItemStack redstone = new ItemStack(Items.field_151137_ax);
        final ItemStack glowstone = new ItemStack(Items.field_151114_aO);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151154_bQ), fuse);
        BrewerManager.addDefaultPotionRecipes(fuse, redstone, fuseQuick);
        BrewerManager.addDefaultPotionRecipes(fuse, glowstone, fuseStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185246_r, new ItemStack(Items.field_151061_bv), recall);
        BrewerManager.addDefaultPotionRecipes(recall, redstone, recallLong);
        BrewerManager.addDefaultPotionRecipes(recall, glowstone, recallStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185248_t, new ItemStack(Items.field_151119_aD), sinking);
        BrewerManager.addDefaultPotionRecipes(sinking, redstone, sinkingLong);
        BrewerManager.addDefaultPotionRecipes(sinking, glowstone, sinkingStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185231_c, new ItemStack(Items.field_185161_cS), dislocation);
        BrewerManager.addDefaultPotionRecipes(dislocation, redstone, dislocationLong);
        BrewerManager.addDefaultPotionRecipes(dislocation, glowstone, dislocationStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151042_j), magnetism);
        BrewerManager.addDefaultPotionRecipes(magnetism, redstone, magnetismLong);
        BrewerManager.addDefaultPotionRecipes(magnetism, glowstone, magnetismStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151015_O), pyper);
        BrewerManager.addDefaultPotionRecipes(pyper, redstone, pyperLong);
        BrewerManager.addDefaultPotionRecipes(pyper, glowstone, pyperStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185253_y, new ItemStack(Items.field_151153_ao), pacifism);
        BrewerManager.addDefaultPotionRecipes(pacifism, redstone, pacifismLong);
        BrewerManager.addDefaultPotionRecipes(pacifism, glowstone, pacifismStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185232_d, new ItemStack(Items.field_151145_ak), crumbling);
        BrewerManager.addDefaultPotionRecipes(crumbling, redstone, crumblingLong);
        BrewerManager.addDefaultPotionRecipes(crumbling, glowstone, crumblingStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_185163_cU), photosynthesis);
        BrewerManager.addDefaultPotionRecipes(photosynthesis, redstone, photosynthesisLong);
        BrewerManager.addDefaultPotionRecipes(photosynthesis, glowstone, photosynthesisStrong);
        BrewerManager.addDefaultPotionRecipes(charged2, new ItemStack(Items.field_151106_aX), hurry);
        BrewerManager.addDefaultPotionRecipes(hurry, redstone, hurryLong);
        BrewerManager.addDefaultPotionRecipes(hurry, glowstone, hurryStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151116_aA), reincarnation);
        BrewerManager.addDefaultPotionRecipes(reincarnation, redstone, reincarnationLong);
        BrewerManager.addDefaultPotionRecipes(reincarnation, glowstone, reincarnationStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185231_c, new ItemStack(Blocks.field_150402_ci), combustion);
        BrewerManager.addDefaultPotionRecipes(combustion, redstone, combustionLong);
        BrewerManager.addDefaultPotionRecipes(combustion, glowstone, combustionStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185232_d, new ItemStack(Blocks.field_150368_y), learning);
        BrewerManager.addDefaultPotionRecipes(learning, redstone, learningLong);
        BrewerManager.addDefaultPotionRecipes(learning, glowstone, learningStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185232_d, new ItemStack(Items.field_151130_bT), gravity);
        BrewerManager.addDefaultPotionRecipes(gravity, redstone, gravityLong);
        BrewerManager.addDefaultPotionRecipes(gravity, glowstone, gravityStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185252_x, new ItemStack(Items.field_151060_bw), leech);
        BrewerManager.addDefaultPotionRecipes(leech, redstone, leechLong);
        BrewerManager.addDefaultPotionRecipes(leech, glowstone, leechStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185244_p, new ItemStack(Items.field_151115_aP), sails);
        BrewerManager.addDefaultPotionRecipes(sails, redstone, sailsLong);
        BrewerManager.addDefaultPotionRecipes(sails, glowstone, sailsStrong);
        BrewerManager.addDefaultPotionRecipes(charged2, new ItemStack(Items.field_151078_bh), beheading);
        BrewerManager.addDefaultPotionRecipes(beheading, redstone, beheadingLong);
        BrewerManager.addDefaultPotionRecipes(beheading, glowstone, beheadingStrong);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151126_ay), freezing);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151110_aK), concentration);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_179562_cC), returnNormal);
        BrewerManager.addDefaultPotionRecipes(charged2, new ItemStack(Items.field_151153_ao), cheatDeath);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185232_d, new ItemStack(Items.field_151043_k), charged);
        BrewerManager.addDefaultPotionRecipes(charged, new ItemStack(Items.field_179563_cD), charged2);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185231_c, new ItemStack(Items.field_151070_bp), detection);
        BrewerManager.addDefaultPotionRecipes(learningStrong, new ItemStack(Items.field_151170_bI), dispel);
    }
}
