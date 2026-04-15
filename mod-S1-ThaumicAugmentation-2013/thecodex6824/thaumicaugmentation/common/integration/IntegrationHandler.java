// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

import javax.annotation.Nullable;
import java.util.Map;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;

public class IntegrationHandler
{
    public static final String JEID_MOD_ID = "jeid";
    public static final String BOTANIA_MOD_ID = "botania";
    public static final String AURACONTROL_MOD_ID = "auracontrol";
    public static final String EB_WIZARDRY_MOD_ID = "ebwizardry";
    private static HashMap<String, IIntegrationHolder> integrations;
    
    public static void preInit() {
        if (Loader.isModLoaded("jeid")) {
            IntegrationHandler.integrations.put("jeid", new IntegrationJEID());
        }
        if (Loader.isModLoaded("botania")) {
            IntegrationHandler.integrations.put("botania", new IntegrationBotania());
        }
        if (Loader.isModLoaded("auracontrol")) {
            IntegrationHandler.integrations.put("auracontrol", new IntegrationAuraControl());
        }
        if (Loader.isModLoaded("ebwizardry")) {
            IntegrationHandler.integrations.put("ebwizardry", new IntegrationEBWizardry());
        }
        for (final IIntegrationHolder holder : IntegrationHandler.integrations.values()) {
            if (holder.registerEventBus()) {
                MinecraftForge.EVENT_BUS.register((Object)holder);
            }
            holder.preInit();
        }
    }
    
    public static void init() {
        for (final IIntegrationHolder holder : IntegrationHandler.integrations.values()) {
            holder.init();
        }
    }
    
    public static void postInit() {
        ThaumicAugmentation.getLogger().info("The following mods were detected and have integration enabled:");
        for (final Map.Entry<String, IIntegrationHolder> entry : IntegrationHandler.integrations.entrySet()) {
            entry.getValue().postInit();
            ThaumicAugmentation.getLogger().info((String)entry.getKey());
        }
    }
    
    public static boolean isIntegrationPresent(final String modid) {
        return IntegrationHandler.integrations.containsKey(modid);
    }
    
    @Nullable
    public static IIntegrationHolder getIntegration(final String modid) {
        return IntegrationHandler.integrations.get(modid);
    }
    
    static {
        IntegrationHandler.integrations = new HashMap<String, IIntegrationHolder>();
    }
}
