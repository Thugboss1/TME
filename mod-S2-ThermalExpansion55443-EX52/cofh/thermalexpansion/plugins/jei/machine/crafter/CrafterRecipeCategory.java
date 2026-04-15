// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.crafter;

import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiCrafter;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;

public class CrafterRecipeCategory
{
    public static boolean enable;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        if (!CrafterRecipeCategory.enable) {
            return;
        }
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!CrafterRecipeCategory.enable) {
            return;
        }
        registry.addRecipeClickArea((Class)GuiCrafter.class, 92, 21, 24, 16, new String[] { "minecraft.crafting" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCrafter, new String[] { "minecraft.crafting" });
        final IRecipeTransferRegistry transferRegistry = registry.getRecipeTransferRegistry();
        transferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new CrafterRecipeTransferHandler(), "minecraft.crafting");
    }
    
    static {
        CrafterRecipeCategory.enable = true;
    }
}
