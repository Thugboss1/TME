// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.minecraft;

import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.CoreModManager;
import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

public class HookLibPlugin implements IFMLLoadingPlugin
{
    private static boolean obf;
    private static boolean checked;
    
    public String[] getLibraryRequestClass() {
        return null;
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    public String[] getASMTransformerClass() {
        return new String[] { PrimaryClassTransformer.class.getName() };
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
    }
    
    public static boolean getObfuscated() {
        if (!HookLibPlugin.checked) {
            try {
                final Field deobfField = CoreModManager.class.getDeclaredField("deobfuscatedEnvironment");
                deobfField.setAccessible(true);
                HookLibPlugin.obf = !deobfField.getBoolean(null);
                System.out.println(" Obfuscated: " + HookLibPlugin.obf);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            HookLibPlugin.checked = true;
        }
        return HookLibPlugin.obf;
    }
}
