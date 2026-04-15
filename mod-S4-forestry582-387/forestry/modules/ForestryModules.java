// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import java.util.Collection;
import net.minecraftforge.common.config.Property;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;
import java.io.File;
import forestry.Forestry;
import net.minecraftforge.common.config.Configuration;
import forestry.api.modules.IModuleContainer;

public class ForestryModules implements IModuleContainer
{
    private static final String MODULE_CONFIG_FILE_NAME = "modules.cfg";
    private static final String CONFIG_CATEGORY = "modules";
    private static Configuration config;
    
    @Override
    public String getID() {
        return "forestry";
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    @Override
    public Configuration getModulesConfig() {
        return getModulesConfiguration();
    }
    
    public static final Configuration getModulesConfiguration() {
        if (ForestryModules.config == null) {
            ForestryModules.config = new Configuration(new File(Forestry.instance.getConfigFolder(), "modules.cfg"));
        }
        return ForestryModules.config;
    }
    
    @Override
    public boolean isModuleEnabled(final IForestryModule module) {
        final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
        final String comment = ForestryPluginUtil.getComment(module);
        final Property prop = this.getModulesConfig().get("modules", info.moduleID(), true, comment);
        return prop.getBoolean();
    }
    
    @Override
    public void onConfiguredModules(final Collection<IForestryModule> activeModules, final Collection<IForestryModule> unloadedModules) {
        ModuleManager.getInternalHandler().addModules(activeModules, unloadedModules);
    }
}
