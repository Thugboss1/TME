// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.evilcraft;

import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

class EvilCraftBloodConversion
{
    @GameRegistry.ObjectHolder("evilcraft:blood_orb")
    private static Item blood_orb;
    
    static void registerBloodConversion() {
        VampirismIntegrationsMod.log.d("Evilcraft", "Registering blood conversion", new Object[0]);
        if (!FluidRegistry.isFluidRegistered("evilcraftblood")) {
            VampirismIntegrationsMod.log.w("Evilcraft", "Cannot find evilcraft blood", new Object[0]);
        }
        else {
            BloodConversionRegistry.registerFluidConversionRatio("evilcraftblood", EvilCraftCompat.conversionFactor);
        }
        if (EvilCraftBloodConversion.blood_orb == null) {
            VampirismIntegrationsMod.log.w("Evilcraft", "Cannot get blood orb item", new Object[0]);
        }
        else {
            BloodConversionRegistry.registerItem(new ResourceLocation("evilcraft", "blood_orb"), (int)(EvilCraftCompat.conversionFactor * 3500.0f));
        }
    }
}
