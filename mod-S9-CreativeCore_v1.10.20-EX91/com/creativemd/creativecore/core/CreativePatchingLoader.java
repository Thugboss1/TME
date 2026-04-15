// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.core;

import com.creativemd.creativecore.transformer.TransformerNames;
import java.util.Map;
import java.io.File;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

public class CreativePatchingLoader implements IFMLLoadingPlugin
{
    public static File location;
    
    public String[] getASMTransformerClass() {
        return null;
    }
    
    public String getModContainerClass() {
        return CreativeCoreDummy.class.getName();
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        CreativePatchingLoader.location = data.get("coremodLocation");
        TransformerNames.obfuscated = data.get("runtimeDeobfuscationEnabled");
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
}
