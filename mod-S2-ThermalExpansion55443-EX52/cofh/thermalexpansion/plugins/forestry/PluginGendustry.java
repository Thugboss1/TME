// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.forestry;

import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginGendustry extends PluginTEBase
{
    public static final String PARENT_ID = "forestry";
    public static final String MOD_ID = "gendustry";
    public static final String MOD_NAME = "Gendustry";
    
    public PluginGendustry() {
        super("gendustry", "Gendustry");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack dropHoney = this.getItemStack("forestry", "honey_drop", 1, 0);
        final ItemStack wax = this.getItemStack("forestry", "beeswax", 1, 0);
        final ItemStack[] tintedCombs = new ItemStack[16];
        final ItemStack[] tintedDrops = new ItemStack[16];
        final int tintedStart = 10;
        for (int i = 0; i < 16; ++i) {
            tintedCombs[i] = this.getItemStack("honey_comb", 1, i + tintedStart);
            tintedDrops[i] = this.getItemStack("honey_drop", 1, i + tintedStart);
        }
        final int energy = 2000;
        for (int j = 0; j < 16; ++j) {
            CentrifugeManager.addRecipe(energy, tintedCombs[j], Arrays.asList(tintedDrops[j], dropHoney, wax), Arrays.asList(100, 30, 50), null);
        }
    }
}
