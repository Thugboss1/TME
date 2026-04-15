// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.config;

import java.io.File;
import binnie.core.modules.ModuleContainer;
import net.minecraftforge.common.config.Configuration;
import binnie.core.modules.IConfigHandler;

public class ConfigurationMain implements IConfigHandler
{
    public static boolean alterLemon;
    public static boolean hopeField;
    private final Configuration config;
    
    public ConfigurationMain(final ModuleContainer container) {
        this.config = new Configuration(new File(container.getConfigFolder(), "main.cfg"));
    }
    
    @Override
    public void loadConfig() {
        ConfigurationMain.hopeField = this.config.getBoolean("village.hopeField", "general", ConfigurationMain.hopeField, "Adds a hope field to the village generation.");
        ConfigurationMain.alterLemon = this.config.getBoolean("lemon.citrus.family", "general", ConfigurationMain.alterLemon, "Uses reflection to convert the Forestry lemon tree to the Citrus family.");
        if (this.config.hasChanged()) {
            this.config.save();
        }
    }
    
    static {
        ConfigurationMain.alterLemon = true;
        ConfigurationMain.hopeField = true;
    }
}
