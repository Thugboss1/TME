// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.bop;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class BOPCompat implements IModCompat
{
    public static final String ID = "biomesoplenty";
    static float conversion_factor;
    boolean disabled_sundamage_ominous_woods;
    
    @Override
    public String getModID() {
        return "biomesoplenty";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        this.disabled_sundamage_ominous_woods = config.getBoolean("disable_sundamage_ominous_woods", category.getName(), true, "Whether sundamage should be applied to vampires in this biome or not");
        BOPCompat.conversion_factor = config.getFloat("hell_blood_conversion_factor", category.getName(), 0.4f, 0.0f, 10.0f, "BOP Hell Blood * factor = Vampirism Blood");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            Biomes.registerNoSundamageBiomes(this);
        }
    }
    
    static {
        BOPCompat.conversion_factor = 0.3f;
    }
}
