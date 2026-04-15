// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tan;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class TANCompat implements IModCompat
{
    static final String MODID = "toughasnails";
    static boolean replace_hyperthermia;
    static boolean replace_hypothermia;
    static boolean thirst_limit;
    
    @Override
    public String getModID() {
        return "toughasnails";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        TANCompat.replace_hyperthermia = config.getBoolean("replace_hyperthermia", category.getName(), true, "");
        TANCompat.replace_hypothermia = config.getBoolean("replace_hypothermia", category.getName(), true, "");
        TANCompat.thirst_limit = config.getBoolean("limit_thirst", category.getName(), true, "");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            TANRegistration.registerPotions();
            if (TANCompat.thirst_limit) {
                MinecraftForge.EVENT_BUS.register((Object)new ThirstHandler());
            }
            TANRegistration.registerCampfire();
        }
    }
}
