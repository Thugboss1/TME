// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.util.Platform;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

public final class AEItemStackRegistry
{
    private static final WeakHashMap<AESharedItemStack, WeakReference<AESharedItemStack>> SERVER_REGISTRY;
    private static final WeakHashMap<AESharedItemStack, WeakReference<AESharedItemStack>> CLIENT_REGISTRY;
    
    private AEItemStackRegistry() {
    }
    
    private static WeakHashMap<AESharedItemStack, WeakReference<AESharedItemStack>> registry() {
        if (Platform.isClient()) {
            return AEItemStackRegistry.CLIENT_REGISTRY;
        }
        return AEItemStackRegistry.SERVER_REGISTRY;
    }
    
    static synchronized AESharedItemStack getRegisteredStack(@Nonnull final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            throw new IllegalArgumentException("stack cannot be empty");
        }
        final int oldStackSize = itemStack.func_190916_E();
        itemStack.func_190920_e(1);
        final AESharedItemStack search = new AESharedItemStack(itemStack);
        final WeakReference<AESharedItemStack> weak = registry().get(search);
        AESharedItemStack ret = null;
        if (weak != null) {
            ret = weak.get();
        }
        if (ret == null) {
            ret = new AESharedItemStack(itemStack.func_77946_l());
            registry().put(ret, new WeakReference<AESharedItemStack>(ret));
        }
        itemStack.func_190920_e(oldStackSize);
        return ret;
    }
    
    static {
        SERVER_REGISTRY = new WeakHashMap<AESharedItemStack, WeakReference<AESharedItemStack>>();
        CLIENT_REGISTRY = new WeakHashMap<AESharedItemStack, WeakReference<AESharedItemStack>>();
    }
}
