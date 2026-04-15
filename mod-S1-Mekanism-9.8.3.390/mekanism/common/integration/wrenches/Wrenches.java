// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.wrenches;

import javax.annotation.Nullable;
import mekanism.api.IMekWrench;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;

public enum Wrenches
{
    MEKANISM_PASSTHROUGH(IMekWrench.class.getName(), (Supplier<MekWrenchProxy>)MekPassthrough::new), 
    BUILDCRAFT("buildcraft.api.tools.IToolWrench", (Supplier<MekWrenchProxy>)BuildCraftProxy::new), 
    COFH("cofh.api.item.IToolHammer", (Supplier<MekWrenchProxy>)CofhProxy::new), 
    IC2("ic2.core.item.tool.ItemToolWrench", (Supplier<MekWrenchProxy>)IC2Proxy::new);
    
    private final String classname;
    private final Supplier<MekWrenchProxy> mekProxy;
    private Class<?> itemClass;
    private boolean enabled;
    private MekWrenchProxy provider;
    
    private Wrenches(final String clazz, final Supplier<MekWrenchProxy> mekProxy) {
        this.classname = clazz;
        this.mekProxy = mekProxy;
    }
    
    public static void initialise() {
        for (final Wrenches w : values()) {
            Label_0099: {
                try {
                    w.itemClass = Class.forName(w.classname);
                }
                catch (final ClassNotFoundException e) {
                    w.enabled = false;
                    w.provider = null;
                    w.itemClass = null;
                    break Label_0099;
                }
                try {
                    w.provider = w.mekProxy.get();
                }
                catch (final Exception e2) {
                    w.enabled = false;
                    w.provider = null;
                }
                w.enabled = (w.provider != null);
            }
        }
    }
    
    @Nullable
    public static IMekWrench getHandler(final ItemStack it) {
        for (final Wrenches w : values()) {
            if (w.canHandle(it)) {
                return w.provider.get(it);
            }
        }
        return null;
    }
    
    private boolean canHandle(final ItemStack it) {
        return this.enabled && this.provider != null && this.itemClass != null && this.itemClass.isInstance(it.func_77973_b());
    }
}
