// 
// Decompiled by Procyon v0.6.0
// 

package net.shadowfacts.forgelin.preloader;

import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLCallHook;

public class ForgelinSetup implements IFMLCallHook
{
    public void injectData(final Map<String, Object> data) {
        final ClassLoader loader = data.get("classLoader");
        try {
            loader.loadClass("net.shadowfacts.forgelin.KotlinAdapter");
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException("Couldn't find Forgelin langague adapter, this shouldn't be happening", e);
        }
    }
    
    public Void call() throws Exception {
        return null;
    }
}
