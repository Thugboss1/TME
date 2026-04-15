// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm.plugin;

import java.util.Map;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.ilexiconn.llibrary.server.asm.Descriptors;
import net.ilexiconn.llibrary.server.asm.MappingHandler;
import net.ilexiconn.llibrary.server.asm.MethodPatcher;
import net.ilexiconn.llibrary.server.asm.ClassPatcher;

public final class ClassPatchers
{
    private ClassPatchers() {
    }
    
    public static MethodPatcher patchMethod(final ClassPatcher instance, final Object obj, String method, final Object... params) {
        final String desc = MappingHandler.INSTANCE.getClassMapping(Descriptors.method(params));
        method = MappingHandler.INSTANCE.getMethodMapping(obj, method, desc) + desc;
        final String cls = (String)ReflectionHelper.getPrivateValue((Class)ClassPatcher.class, (Object)instance, new String[] { "cls" });
        final MethodPatcher patcher = new MethodPatcher(instance, cls, method);
        final Map<String, MethodPatcher> patcherMap = (Map<String, MethodPatcher>)ReflectionHelper.getPrivateValue((Class)ClassPatcher.class, (Object)instance, new String[] { "patcherMap" });
        patcherMap.put(method, patcher);
        return patcher;
    }
}
