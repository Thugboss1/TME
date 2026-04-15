// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api;

import thaumicenergistics.api.config.PrefixSetting;
import appeng.api.config.TerminalStyle;
import java.util.Map;

public interface IThEConfig
{
    Map<String, Integer> essentiaContainerCapacity();
    
    int tickTimeEssentiaImportBusMin();
    
    int tickTimeEssentiaImportBusMax();
    
    int tickTimeEssentiaExportBusMin();
    
    int tickTimeEssentiaExportBusMax();
    
    int tickTimeEssentiaStorageBusMin();
    
    int tickTimeEssentiaStorageBusMax();
    
    TerminalStyle terminalStyle();
    
    String modSearchPrefix();
    
    PrefixSetting modSearchSetting();
    
    String aspectSearchPrefix();
    
    PrefixSetting aspectSearchSetting();
}
