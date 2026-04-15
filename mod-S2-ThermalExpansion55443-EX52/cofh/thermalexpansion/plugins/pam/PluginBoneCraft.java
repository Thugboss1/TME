// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.pam;

import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginBoneCraft extends PluginTEBase
{
    public static final String MOD_ID = "bonecraft";
    public static final String MOD_NAME = "Pam's BoneCraft";
    
    public PluginBoneCraft() {
        super("bonecraft", "Pam's BoneCraft");
    }
    
    @Override
    public void preInitDelegate() {
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack blockFossil = this.getItemStack("pamfossil");
        final ItemStack bone = new ItemStack(Items.field_151103_aS);
        final ItemStack bonemeal = new ItemStack(Items.field_151100_aR, 1, 15);
        final ItemStack boneHelm = this.getItemStack("bonehelmitem");
        final ItemStack boneChest = this.getItemStack("bonechestitem");
        final ItemStack boneLegs = this.getItemStack("bonelegsitem");
        final ItemStack boneBoots = this.getItemStack("bonebootsitem");
        final ItemStack boneSword = this.getItemStack("bonesworditem");
        final ItemStack boneShovel = this.getItemStack("boneshovelitem");
        final ItemStack bonePickaxe = this.getItemStack("bonepickaxeitem");
        final ItemStack boneAxe = this.getItemStack("boneaxeitem");
        final ItemStack boneHoe = this.getItemStack("bonehoeitem");
        int energy = 4000;
        PulverizerManager.addRecipe(energy, blockFossil, ItemHelper.cloneStack(bone, 4), ItemHelper.cloneStack(bonemeal, 4));
        energy = 6000;
        PulverizerManager.addRecipe(energy, boneSword, ItemHelper.cloneStack(bone, 2), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, bonePickaxe, ItemHelper.cloneStack(bone, 3), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneAxe, ItemHelper.cloneStack(bone, 3), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneShovel, ItemHelper.cloneStack(bone, 1), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneHoe, ItemHelper.cloneStack(bone, 2), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneHelm, ItemHelper.cloneStack(bone, 4), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneChest, ItemHelper.cloneStack(bone, 7), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneLegs, ItemHelper.cloneStack(bone, 6), ItemHelper.cloneStack(bonemeal, 2));
        PulverizerManager.addRecipe(energy, boneBoots, ItemHelper.cloneStack(bone, 3), ItemHelper.cloneStack(bonemeal, 2));
    }
}
