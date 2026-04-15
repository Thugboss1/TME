// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.bloodmagic;

import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import net.minecraftforge.fluids.FluidRegistry;

class BloodmagicBloodConversion
{
    static void registerBloodConversion() {
        if (!FluidRegistry.isFluidRegistered("lifeessence")) {
            VampirismIntegrationsMod.log.w("Bloodmagic", "Cannot find life essence fluid", new Object[0]);
        }
        else {
            BloodConversionRegistry.registerFluidConversionRatio("lifeessence", BloodmagicCompat.conversion_factor);
        }
    }
}
