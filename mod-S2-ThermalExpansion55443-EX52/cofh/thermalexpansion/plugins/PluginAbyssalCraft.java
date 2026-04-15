// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginAbyssalCraft extends PluginTEBase
{
    public static final String MOD_ID = "abyssalcraft";
    public static final String MOD_NAME = "AbyssalCraft";
    
    public PluginAbyssalCraft() {
        super("abyssalcraft", "AbyssalCraft");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack ingotAbyssalnite = ItemHelper.getOre("ingotAbyssalnite");
        final ItemStack ingotLiquifiedCoralium = ItemHelper.getOre("ingotLiquifiedCoralium");
        final ItemStack ingotDreadium = ItemHelper.getOre("ingotDreadium");
        int energy = 4000;
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("apick"), ingotAbyssalnite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("aaxe"), ingotAbyssalnite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("ashovel"), ingotAbyssalnite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("ahoe"), ingotAbyssalnite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("asword"), ingotAbyssalnite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("ahelmet"), ingotAbyssalnite, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("aplate"), ingotAbyssalnite, 4);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("alegs"), ingotAbyssalnite, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("aboots"), ingotAbyssalnite, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corpick"), ingotLiquifiedCoralium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("coraxe"), ingotLiquifiedCoralium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corshovel"), ingotLiquifiedCoralium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corhoe"), ingotLiquifiedCoralium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corsword"), ingotLiquifiedCoralium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corhelmet"), ingotLiquifiedCoralium, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corplate"), ingotLiquifiedCoralium, 4);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corlegs"), ingotLiquifiedCoralium, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("corboots"), ingotLiquifiedCoralium, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumpick"), ingotDreadium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumaxe"), ingotDreadium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumshovel"), ingotDreadium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumhoe"), ingotDreadium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumsword"), ingotDreadium, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumhelmet"), ingotDreadium, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumplate"), ingotDreadium, 4);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumlegs"), ingotDreadium, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("dreadiumboots"), ingotDreadium, 2);
        energy = 4000;
        final FluidStack liquidCoralium = FluidRegistry.getFluidStack("liquidcoralium", 20);
        if (liquidCoralium != null) {
            TransposerManager.addFillRecipe(energy, this.getItemStack("stone", 1, 5), new ItemStack(Blocks.field_150377_bs), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, new ItemStack(Blocks.field_150377_bs), this.getItemStack("stone", 1, 5), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antibeef"), new ItemStack(Items.field_151083_be), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antibone"), new ItemStack(Items.field_151103_aS, 2), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antichicken"), new ItemStack(Items.field_151077_bg), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antiflesh"), new ItemStack(Items.field_151078_bh, 2), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antispidereye"), new ItemStack(Items.field_151070_bp, 2), liquidCoralium, false);
            TransposerManager.addFillRecipe(energy, this.getItemStack("antipork"), new ItemStack(Items.field_151157_am), liquidCoralium, false);
        }
    }
}
