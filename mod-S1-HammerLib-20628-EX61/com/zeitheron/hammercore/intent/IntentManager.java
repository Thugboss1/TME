// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.intent;

import javax.annotation.Nullable;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import com.zeitheron.hammercore.utils.NPEUtils;
import java.util.Optional;
import java.util.stream.Stream;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;

public class IntentManager
{
    private static final IIntentHandler DEF_INTENT;
    private static final IndexedMap<String, IndexedMap<Class, IIntentHandler>> intents;
    
    public static <T> void registerIntentHandler(final String name, final Class<T> data, final IIntentHandler<T> intent) {
        IndexedMap<Class, IIntentHandler> ints = IntentManager.intents.get(name);
        if (ints == null) {
            IntentManager.intents.put(name, ints = new IndexedMap<Class, IIntentHandler>());
        }
        ints.put(data, intent);
    }
    
    public static <T> IIntentHandler<T> getIntentHandler(final String name, final Class<T> data) {
        final IndexedMap<Class, IIntentHandler> ints = IntentManager.intents.get(name);
        if (ints != null) {
            final Stream<Class> str = (Stream<Class>)ints.getKeys().stream().filter(c -> c.isAssignableFrom(data));
            final Optional<Class> opt = (Optional<Class>)str.findFirst();
            return opt.isPresent() ? ints.get(opt.get()) : IntentManager.DEF_INTENT;
        }
        return IntentManager.DEF_INTENT;
    }
    
    @Nullable
    public static <T> Object sendIntent(final String name, final T data) {
        NPEUtils.checkNotNull(data, "data can not be null!");
        NPEUtils.checkNotNull(name, "name can not be null!");
        final IIntentHandler intent = getIntentHandler(name, data.getClass());
        final ModContainer mc = Loader.instance().activeModContainer();
        if (intent != null) {
            return intent.execute((mc != null) ? mc.getModId() : "hammercore", data);
        }
        return null;
    }
    
    static {
        DEF_INTENT = ((modid, data) -> null);
        intents = new IndexedMap<String, IndexedMap<Class, IIntentHandler>>();
    }
}
