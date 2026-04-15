// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.modules.ModuleManager;
import java.util.Collection;
import net.minecraftforge.common.config.Property;
import forestry.modules.ForestryPluginUtil;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;
import forestry.modules.ForestryModules;
import net.minecraftforge.common.config.Configuration;
import forestry.api.modules.IModuleContainer;

public class ForestryCompatPlugins implements IModuleContainer
{
    private static final String MODULE_CONFIG_FILE_NAME = "modules.cfg";
    private static final String CONFIG_CATEGORY = "modules.plugins";
    public static final String ID = "forestry_compat";
    private Configuration config;
    
    @Override
    public String getID() {
        return "forestry_compat";
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    @Override
    public Configuration getModulesConfig() {
        return ForestryModules.getModulesConfiguration();
    }
    
    @Override
    public boolean isModuleEnabled(final IForestryModule module) {
        final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
        final String comment = ForestryPluginUtil.getComment(module);
        final Property prop = this.getModulesConfig().get("modules.plugins", info.moduleID(), true, comment);
        return prop.getBoolean();
    }
    
    @Override
    public void onConfiguredModules(final Collection<IForestryModule> activeModules, final Collection<IForestryModule> unloadedModules) {
        ModuleManager.getInternalHandler().addModules(activeModules, unloadedModules);
    }
}
