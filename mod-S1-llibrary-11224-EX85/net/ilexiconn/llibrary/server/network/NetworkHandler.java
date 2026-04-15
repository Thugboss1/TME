// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import com.google.common.collect.SetMultimap;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import java.util.Map;

public enum NetworkHandler
{
    INSTANCE;
    
    private Map<SimpleNetworkWrapper, Integer> idMap;
    
    private NetworkHandler() {
        this.idMap = new HashMap<SimpleNetworkWrapper, Integer>();
    }
    
    public <T extends AbstractMessage<T> & IMessageHandler<T, IMessage>> void registerMessage(final SimpleNetworkWrapper networkWrapper, final Class<T> clazz) {
        try {
            final AbstractMessage<T> message = clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            if (message.registerOnSide(Side.CLIENT)) {
                this.registerMessage(networkWrapper, clazz, Side.CLIENT);
            }
            if (message.registerOnSide(Side.SERVER)) {
                this.registerMessage(networkWrapper, clazz, Side.SERVER);
            }
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public <T extends AbstractMessage<T> & IMessageHandler<T, IMessage>> void registerMessage(final SimpleNetworkWrapper networkWrapper, final Class<T> clazz, final Side side) {
        int id = 0;
        if (this.idMap.containsKey(networkWrapper)) {
            id = this.idMap.get(networkWrapper);
        }
        networkWrapper.registerMessage((Class)clazz, (Class)clazz, id, side);
        this.idMap.put(networkWrapper, id + 1);
    }
    
    public void injectNetworkWrapper(final ModContainer mod, final ASMDataTable data) {
        final SetMultimap<String, ASMDataTable.ASMData> annotations = (SetMultimap<String, ASMDataTable.ASMData>)data.getAnnotationsFor(mod);
        if (annotations != null) {
            final Set<ASMDataTable.ASMData> targetList = annotations.get((Object)NetworkWrapper.class.getName());
            final ClassLoader classLoader = (ClassLoader)Loader.instance().getModClassLoader();
            for (final ASMDataTable.ASMData target : targetList) {
                try {
                    final Class<?> targetClass = Class.forName(target.getClassName(), true, classLoader);
                    final Field field = targetClass.getDeclaredField(target.getObjectName());
                    field.setAccessible(true);
                    final NetworkWrapper annotation = field.getAnnotation(NetworkWrapper.class);
                    final SimpleNetworkWrapper networkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel(mod.getModId());
                    field.set(null, networkWrapper);
                    for (final Class messageClass : annotation.value()) {
                        this.registerMessage(networkWrapper, (Class<AbstractMessage>)messageClass);
                    }
                }
                catch (final Exception e) {
                    LLibrary.LOGGER.fatal("Failed to inject network wrapper for mod container {}", (Object)mod, (Object)e);
                }
            }
        }
    }
}
