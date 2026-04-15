// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core;

import org.apache.logging.log4j.LogManager;
import com.bloodnbonesgaming.bnbgamingcore.util.ReflectionHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ModuleDisableHandler;
import com.bloodnbonesgaming.bnbgamingcore.core.util.BNBGamingClassTransformer;
import com.bloodnbonesgaming.bnbgamingcore.core.util.BNBGamingCoreConfig;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ObfHelper;
import java.util.Map;
import com.bloodnbonesgaming.bnbgamingcore.ModBNBGamingCore;
import java.io.File;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.Name("BNBGamingCore")
@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.TransformerExclusions({ "com.bloodnbonesgaming.bnbgamingcore.core", "squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore" })
public class BNBGamingCorePlugin implements IFMLLoadingPlugin
{
    public static final Logger log;
    private static BNBGamingCorePlugin INSTANCE;
    private static String[] acceptableMinecraftVersions;
    private File mcLocation;
    
    public BNBGamingCorePlugin() {
        if (BNBGamingCorePlugin.INSTANCE != null) {
            throw new IllegalStateException("BNBGamingCore has already been instantiated! Use getInstance()");
        }
        BNBGamingCorePlugin.INSTANCE = this;
    }
    
    public String[] getASMTransformerClass() {
        String versions = "";
        for (int i = 0; i < BNBGamingCorePlugin.acceptableMinecraftVersions.length; ++i) {
            versions = versions.concat(BNBGamingCorePlugin.acceptableMinecraftVersions[i] + " ");
        }
        if (isMinecraftVersionAcceptable()) {
            BNBGamingCorePlugin.log.info("Minecraft version is 1.12.2 and BNBGamingCore accepts versions " + versions + ". It will be registered.");
            return new String[] { BNBGamingCoreClassTransformer.class.getName() };
        }
        BNBGamingCorePlugin.log.error("Minecraft version is 1.12.2 and BNBGamingCore accepts versions " + versions + ". It will not be registered.");
        return null;
    }
    
    public String getModContainerClass() {
        if (isMinecraftVersionAcceptable()) {
            return ModBNBGamingCore.class.getName();
        }
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        if (isMinecraftVersionAcceptable()) {
            ObfHelper.setObfuscated(data.get("runtimeDeobfuscationEnabled"));
            this.mcLocation = data.get("mcLocation");
            this.init();
        }
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    public void init() {
        BNBGamingCoreConfig.init(new File(this.mcLocation, "/config/BNBGamingCore.cfg"));
        for (final IClassTransformerModule module : BNBGamingClassTransformer.getTransformerModules()) {
            if (module.canBeDisabled() && BNBGamingCoreConfig.disabledModules.contains(module.getModuleName())) {
                BNBGamingClassTransformer.disableTransformerModule(module.getModuleName());
                BNBGamingCorePlugin.log.debug("Disabled ASM module " + module.getModuleName());
            }
        }
        ModuleDisableHandler.init(this.mcLocation);
    }
    
    public static BNBGamingCorePlugin getInstance() {
        if (BNBGamingCorePlugin.INSTANCE == null) {
            final StackTraceElement st = ReflectionHelper.retrieveCallingStackTraceElement();
            throw new IllegalStateException("BNBGamingCore has not been instantiated yet! The method " + st.getClassName() + "." + st.getMethodName() + " needs to fix its load order!");
        }
        return BNBGamingCorePlugin.INSTANCE;
    }
    
    public static boolean isMinecraftVersionAcceptable() {
        for (int i = 0; i < BNBGamingCorePlugin.acceptableMinecraftVersions.length; ++i) {
            if ("1.12.2".equals(BNBGamingCorePlugin.acceptableMinecraftVersions[i]) || (BNBGamingCorePlugin.acceptableMinecraftVersions[i].endsWith(",") && "1.12.2".startsWith(BNBGamingCorePlugin.acceptableMinecraftVersions[i].substring(0, BNBGamingCorePlugin.acceptableMinecraftVersions[i].length() - 1)))) {
                return true;
            }
        }
        return false;
    }
    
    public File getMcLocation() {
        return this.mcLocation;
    }
    
    static {
        log = LogManager.getLogger("BnBGamingCore");
        BNBGamingCorePlugin.acceptableMinecraftVersions = new String[] { "1.12," };
    }
}
