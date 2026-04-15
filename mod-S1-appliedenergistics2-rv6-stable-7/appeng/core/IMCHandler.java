// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.imc.IMCP2PAttunement;
import java.util.Locale;
import appeng.api.config.TunnelType;
import appeng.core.api.imc.IMCMatterCannon;
import appeng.core.api.imc.IMCGrinder;
import appeng.core.api.imc.IMCSpatial;
import appeng.core.api.imc.IMCBlackListSpatial;
import java.util.HashMap;
import appeng.core.api.IIMCProcessor;
import java.util.Map;

public class IMCHandler
{
    private static final int INITIAL_PROCESSORS_CAPACITY = 20;
    private final Map<String, IIMCProcessor> processors;
    
    public IMCHandler() {
        (this.processors = new HashMap<String, IIMCProcessor>(20)).put("blacklist-block-spatial", new IMCBlackListSpatial());
        this.processors.put("whitelist-spatial", new IMCSpatial());
        this.processors.put("add-grindable", new IMCGrinder());
        this.processors.put("add-mattercannon-ammo", new IMCMatterCannon());
        for (final TunnelType type : TunnelType.values()) {
            this.processors.put("add-p2p-attunement-" + type.name().replace('_', '-').toLowerCase(Locale.ENGLISH), new IMCP2PAttunement());
        }
    }
    
    void handleIMCEvent(final FMLInterModComms.IMCEvent event) {
        for (final FMLInterModComms.IMCMessage message : event.getMessages()) {
            final String key = message.key;
            try {
                final IIMCProcessor handler = this.processors.get(key);
                if (handler == null) {
                    throw new IllegalStateException("Invalid IMC Called: " + key);
                }
                handler.process(message);
            }
            catch (final Exception t) {
                AELog.warn("Problem detected when processing IMC " + key + " from " + message.getSender(), new Object[0]);
                AELog.debug(t);
            }
        }
    }
}
