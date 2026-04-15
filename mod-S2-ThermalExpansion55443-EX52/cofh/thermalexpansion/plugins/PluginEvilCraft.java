// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.Fluid;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginEvilCraft extends PluginTEBase
{
    public static final String MOD_ID = "evilcraft";
    public static final String MOD_NAME = "EvilCraft";
    
    public PluginEvilCraft() {
        super("evilcraft", "EvilCraft");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack bloodOrb = this.getItemStack("blood_orb", 1, 1);
        final ItemStack bloodWaxedCoal = this.getItemStack("blood_waxed_coal");
        final ItemStack darkGem = this.getItemStack("dark_gem");
        final ItemStack darkPowerGem = this.getItemStack("dark_power_gem");
        final ItemStack poisonSac = this.getItemStack("poison_sac");
        final ItemStack logUndead = this.getItemStack("undead_log");
        final ItemStack saplingUndead = this.getItemStack("undead_sapling");
        final Block blockLogUndead = this.getBlock("undead_log");
        final Block blockLeavesUndead = this.getBlock("undead_leaves");
        final Fluid fluidBlood = FluidRegistry.getFluid("evilcraftblood");
        int energy = 4800;
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingUndead, ItemHelper.cloneStack(logUndead, 6), new ItemStack((Block)Blocks.field_150330_I), 100);
        energy = 2400;
        if (fluidBlood != null) {
            TransposerManager.addExtractRecipe(energy, logUndead, this.getItemStack("hardened_blood_shard"), new FluidStack(fluidBlood, 100), 25, false);
        }
        EnchanterManager.addDefaultEnchantmentRecipe(bloodOrb, "evilcraft:life_stealing", 1);
        EnchanterManager.addDefaultEnchantmentRecipe(poisonSac, "evilcraft:poison_tip", 2);
        EnchanterManager.addDefaultEnchantmentRecipe(bloodWaxedCoal, "evilcraft:unusing", 3);
        if (fluidBlood != null) {
            TapperManager.addItemMapping(logUndead, new FluidStack(fluidBlood, 10));
            TapperManager.addBlockStateMapping(new ItemStack(blockLogUndead, 1, 1), new FluidStack(fluidBlood, 50));
            this.addLeafMapping(blockLogUndead, 1, blockLeavesUndead, 0);
        }
    }
}
