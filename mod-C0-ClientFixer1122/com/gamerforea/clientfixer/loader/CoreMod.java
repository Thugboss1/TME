// 
// Decompiled by Procyon v0.6.0
// 

package com.gamerforea.clientfixer.loader;

import java.util.Map;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.Name("ClientFixer")
@IFMLLoadingPlugin.SortingIndex(1001)
public final class CoreMod implements IFMLLoadingPlugin
{
    public static final String MODID = "ClientFixer";
    public static final String NAME = "ClientFixer";
    public static final String VERSION = "1.12.2-1.9";
    public static boolean isObfuscated;
    public static boolean patchFatRussianFont;
    
    public CoreMod() {
        final Configuration config = new Configuration(new File("config", "ClientFixer.cfg"));
        config.load();
        CoreMod.patchFatRussianFont = config.getBoolean("FatRussianFont", "tweaks", true, "\u0412\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u043f\u043e\u0434\u0434\u0435\u0440\u0436\u043a\u0443 \u0442\u043e\u043b\u0441\u0442\u044b\u0445 \u0440\u0443\u0441\u0441\u043a\u0438\u0445 \u0448\u0440\u0438\u0444\u0442\u043e\u0432. \u0424\u0430\u0439\u043b \u0448\u0440\u0438\u0444\u0442\u043e\u0432 - ascii_fat.png");
        config.save();
    }
    
    public String[] getASMTransformerClass() {
        return new String[] { "com.gamerforea.clientfixer.asm.ASMTransformer" };
    }
    
    public String getModContainerClass() {
        return "com.gamerforea.clientfixer.loader.ModContainer";
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        CoreMod.isObfuscated = data.get("runtimeDeobfuscationEnabled");
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    static {
        CoreMod.isObfuscated = false;
        CoreMod.patchFatRussianFont = false;
    }
}
