// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nullable;

public class VampirismCompat implements IModCompat
{
    public static boolean disableVersionCheck;
    
    @Override
    public String getModID() {
        return "vampirism";
    }
    
    @Nullable
    @Override
    public String getAcceptedVersionRange() {
        return "[1.5.0,)";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        VampirismCompat.disableVersionCheck = config.getBoolean("disable_VersionCheck", category.getName(), false, "Disable to automatic version check");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            FluidRegistry.getFluid("vampirismblood").setUnlocalizedName("vampirismintegrations.blood");
        }
    }
}
