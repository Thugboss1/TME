// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.wsd;

import net.minecraft.world.storage.WorldSavedData;
import io.github.phantamanta44.libnine.LibNine;
import java.util.function.Supplier;
import java.util.HashMap;
import net.minecraft.world.World;
import java.util.function.Function;
import java.util.Map;
import io.github.phantamanta44.libnine.Virtue;

public class WSDManager
{
    private final Virtue virtue;
    private final Map<IWSDIdentity<? extends L9WSD>, Function<World, ? extends L9WSD>> factoryMap;
    
    public WSDManager(final Virtue virtue) {
        this.virtue = virtue;
        this.factoryMap = new HashMap<IWSDIdentity<? extends L9WSD>, Function<World, ? extends L9WSD>>();
    }
    
    public <T extends L9WSD> void register(final WSDIdentity<T> identity, final Function<World, T> factory) {
        this.factoryMap.put(identity, factory);
    }
    
    public <T extends L9WSD> void register(final WSDGlobalIdentity<T> identity, final Supplier<T> factory) {
        this.factoryMap.put((WSDGlobalIdentity<? extends L9WSD>)identity, w -> factory.get());
    }
    
    public <T extends L9WSD> T get(final WSDIdentity<T> identity, final World world) {
        return (T)this.get0(identity, world);
    }
    
    public <T extends L9WSD> T get(final WSDGlobalIdentity<T> identity) {
        return (T)this.get0(identity, LibNine.PROXY.getAnySidedWorld());
    }
    
    private L9WSD get0(final IWSDIdentity<?> identity, final World world) {
        final String identifier = this.getIdentifier(identity);
        L9WSD data = (L9WSD)world.getPerWorldStorage().func_75742_a((Class)identity.getType(), identifier);
        if (data == null) {
            data = this.factoryMap.get(identity).apply(world);
            world.getPerWorldStorage().func_75745_a(identifier, (WorldSavedData)data);
        }
        return data;
    }
    
    private String getIdentifier(final IWSDIdentity<?> identity) {
        return String.format("%s:%s_%s", this.virtue.getModId(), identity.getPrefix(), identity.getIdentifier());
    }
}
