// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import java.util.Collections;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginTechReborn extends PluginTEBase
{
    public static final String MOD_ID = "techreborn";
    public static final String MOD_NAME = "Tech Reborn";
    
    public PluginTechReborn() {
        super("techreborn", "Tech Reborn");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack logRubber = this.getItemStack("rubber_log", 1, 0);
        final ItemStack saplingRubber = this.getItemStack("rubber_sapling", 1, 0);
        InsolatorManager.addDefaultTreeRecipe(saplingRubber, ItemHelper.cloneStack(logRubber, 6), saplingRubber);
        int energy = 2000;
        TransposerManager.addFillRecipe(energy, ItemHelper.getOre("ingotHotTungstensteel"), ItemHelper.getOre("ingotTungstensteel"), new FluidStack(TFFluids.fluidCryotheum, 200), false);
        energy = 2000;
        CentrifugeManager.addRecipe(energy * 16, ItemHelper.getOre("dustRedGarnet", 16), Arrays.asList(ItemHelper.getOre("dustSpessartine", 8), ItemHelper.getOre("dustAlmandine", 5), ItemHelper.getOre("dustPyrope", 3)), null);
        CentrifugeManager.addRecipe(energy * 16, ItemHelper.getOre("dustYellowGarnet", 16), Arrays.asList(ItemHelper.getOre("dustGrossular", 8), ItemHelper.getOre("dustAndradite", 5), ItemHelper.getOre("dustUvarovite", 3)), null);
        CentrifugeManager.addRecipe(energy * 2, ItemHelper.getOre("dustDarkAshes", 2), Collections.singletonList(ItemHelper.getOre("dustAshes")), null);
        CentrifugeManager.addRecipe(energy * 8, ItemHelper.getOre("dustMarble", 8), Arrays.asList(ItemHelper.getOre("dustCalcite", 7), ItemHelper.getOre("dustMagnesium")), null);
        CentrifugeManager.addRecipe(energy * 16, ItemHelper.getOre("dustBasalt", 16), Arrays.asList(ItemHelper.getOre("dustFlint", 8), ItemHelper.getOre("dustDarkAshes", 4), ItemHelper.getOre("dustCalcite", 3), ItemHelper.getOre("dustPeridot")), null);
    }
}
