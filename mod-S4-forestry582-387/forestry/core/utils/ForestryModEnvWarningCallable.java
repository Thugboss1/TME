// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.google.common.base.Joiner;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;
import java.util.ArrayList;
import forestry.modules.ModuleManager;
import net.minecraftforge.fml.common.ICrashCallable;

public class ForestryModEnvWarningCallable implements ICrashCallable
{
    private final String disabledModulesMessage;
    
    public static void register() {
        final Set<IForestryModule> configDisabledModules = ModuleManager.configDisabledModules;
        if (!configDisabledModules.isEmpty()) {
            final List<String> disabledModuleNames = new ArrayList<String>();
            for (final IForestryModule module : configDisabledModules) {
                final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
                disabledModuleNames.add(info.name());
            }
            final String disabledModulesMessage = "Modules have been disabled in the config: " + Joiner.on(", ").join((Iterable)disabledModuleNames);
            final ForestryModEnvWarningCallable callable = new ForestryModEnvWarningCallable(disabledModulesMessage);
            FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)callable);
        }
    }
    
    private ForestryModEnvWarningCallable(final String disabledModulesMessage) {
        this.disabledModulesMessage = disabledModulesMessage;
    }
    
    public String call() {
        return this.disabledModulesMessage;
    }
    
    public String getLabel() {
        return "forestry ";
    }
}
