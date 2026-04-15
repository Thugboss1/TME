// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.config;

import java.io.File;

@Deprecated
public class DefaultingConfigFile extends ConfigFile
{
    public DefaultingConfigFile(final File file) {
        if (file.exists()) {
            this.load(file);
        }
    }
    
    @Override
    public void saveConfig() {
        if (this.file != null) {
            super.saveConfig();
        }
    }
}
