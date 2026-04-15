// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;

public class PluginComputronics extends PluginTEBase
{
    public static final String MOD_ID = "computronics";
    public static final String MOD_NAME = "Computronics";
    
    public PluginComputronics() {
        super("computronics", "Computronics");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack combCaustic = this.getItemStack("forestry_parts", 1, 0);
        final ItemStack dropCaustic = this.getItemStack("forestry_parts", 1, 1);
        final int energy = 2000;
        CentrifugeManager.addRecipe(energy, combCaustic, Arrays.asList(dropCaustic, dropCaustic), Arrays.asList(100, 30), null);
    }
}
