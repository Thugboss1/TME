// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemFertilizer;
import net.minecraft.item.ItemStack;

public class PluginExU2 extends PluginTEBase
{
    public static final String MOD_ID = "extrautils2";
    public static final String MOD_NAME = "Extra Utilities 2";
    
    public PluginExU2() {
        super("extrautils2", "Extra Utilities 2");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack[] cobblestone = new ItemStack[8];
        final ItemStack[] dirt = new ItemStack[4];
        final ItemStack[] sand = new ItemStack[2];
        final ItemStack[] gravel = new ItemStack[2];
        final ItemStack[] netherrack = new ItemStack[6];
        for (int i = 0; i < cobblestone.length; ++i) {
            cobblestone[i] = this.getItemStack("compressedcobblestone", 1, i);
        }
        for (int i = 0; i < dirt.length; ++i) {
            dirt[i] = this.getItemStack("compresseddirt", 1, i);
        }
        for (int i = 0; i < sand.length; ++i) {
            sand[i] = this.getItemStack("compressedsand", 1, i);
        }
        for (int i = 0; i < gravel.length; ++i) {
            gravel[i] = this.getItemStack("compressedgravel", 1, i);
        }
        for (int i = 0; i < netherrack.length; ++i) {
            netherrack[i] = this.getItemStack("compressednetherrack", 1, i);
        }
        final ItemStack enderLily = this.getItemStack("enderlilly", 1);
        final ItemStack redOrchid = this.getItemStack("redorchid", 1);
        InsolatorManager.addRecipe(120000, 4000, enderLily, ItemFertilizer.fertilizerFlux, new ItemStack(Items.field_151079_bi), enderLily, 100);
        InsolatorManager.addRecipe(120000, 4000, redOrchid, ItemFertilizer.fertilizerFlux, new ItemStack(Items.field_151137_ax), redOrchid, 100);
    }
}
