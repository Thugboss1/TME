// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemFertilizer;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginAstralSorcery extends PluginTEBase
{
    public static final String MOD_ID = "astralsorcery";
    public static final String MOD_NAME = "Astral Sorcery";
    
    public PluginAstralSorcery() {
        super("astralsorcery", "Astral Sorcery");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack faintAmaranth = this.getItemStack("blockcustomflower", 1);
        final ItemStack dustAstralStarmetal = ItemHelper.getOre("dustAstralStarmetal");
        final int energy = 4000;
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreAquamarine"), ItemHelper.getOre("gemAquamarine", 6));
        InsolatorManager.addRecipe(120000, 4000, faintAmaranth, ItemFertilizer.fertilizerFlux, new ItemStack(Items.field_151114_aO), faintAmaranth, 100);
        EnchanterManager.addDefaultEnchantmentRecipe(dustAstralStarmetal, "astralsorcery:enchantment.as.nightvision", 3);
    }
}
