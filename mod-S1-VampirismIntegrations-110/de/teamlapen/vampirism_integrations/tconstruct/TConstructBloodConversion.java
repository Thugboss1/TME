// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tconstruct;

import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

class TConstructBloodConversion
{
    @GameRegistry.ObjectHolder("tconstruct:edible")
    private static Item edible;
    
    static void registerBloodConversion() {
        VampirismIntegrationsMod.log.d("TinkersConstruct", "Registering blood conversion", new Object[0]);
        if (!FluidRegistry.isFluidRegistered("blood")) {
            VampirismIntegrationsMod.log.w("TConstruct", "Cannot retrieve tinkers construct blood", new Object[0]);
        }
        else {
            BloodConversionRegistry.registerFluidConversionRatio("blood", TConstructCompat.conversion_factor);
        }
        if (TConstructBloodConversion.edible == null) {
            VampirismIntegrationsMod.log.w("TConstruct", "Cannot retrieve tinkers edible item", new Object[0]);
        }
        else {
            BloodConversionRegistry.registerItem(new ResourceLocation("tconstruct", "edible"), stack -> (stack.func_77960_j() == 33) ? 100 : 0);
        }
    }
    
    static {
        TConstructBloodConversion.edible = null;
    }
}
