// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import org.apache.logging.log4j.LogManager;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.12.2")
public class HCASM implements IFMLLoadingPlugin
{
    public static boolean runtimeDeobfEnabled;
    public static final Logger ASM_LOG;
    
    public String[] getASMTransformerClass() {
        return new String[] { HammerCoreTransformer.class.getName() };
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        HCASM.runtimeDeobfEnabled = data.get("runtimeDeobfuscationEnabled");
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    static {
        HCASM.runtimeDeobfEnabled = false;
        ASM_LOG = LogManager.getLogger("Hammer Core [ASM]");
    }
}
