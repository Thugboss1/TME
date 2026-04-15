// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.integration.industrialcraft2;

import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Loader;
import li.cil.scannable.integration.ModProxy;

public enum ModProxyIndustrialCraft2 implements ModProxy
{
    INSTANCE;
    
    @Override
    public boolean isAvailable() {
        return Loader.isModLoaded("ic2");
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        ElectricItemManagerScanner.init();
    }
}
