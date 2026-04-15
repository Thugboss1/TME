// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.integration;

import li.cil.scannable.integration.industrialcraft2.ModProxyIndustrialCraft2;
import java.util.ArrayList;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.List;

public enum Integration
{
    INSTANCE;
    
    private static final List<ModProxy> proxies;
    
    public static void preInit(final FMLPreInitializationEvent event) {
        Integration.proxies.stream().filter(ModProxy::isAvailable).forEach(proxy -> proxy.preInit(event));
    }
    
    public static void init(final FMLInitializationEvent event) {
        Integration.proxies.stream().filter(ModProxy::isAvailable).forEach(proxy -> proxy.init(event));
    }
    
    public static void postInit(final FMLPostInitializationEvent event) {
        Integration.proxies.stream().filter(ModProxy::isAvailable).forEach(proxy -> proxy.postInit(event));
    }
    
    static {
        (proxies = new ArrayList<ModProxy>()).add(ModProxyIndustrialCraft2.INSTANCE);
    }
}
