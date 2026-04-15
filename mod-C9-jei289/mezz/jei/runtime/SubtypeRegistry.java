// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.runtime;

import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import mezz.jei.util.Log;
import mezz.jei.util.ErrorUtil;
import java.util.IdentityHashMap;
import net.minecraft.item.Item;
import java.util.Map;
import mezz.jei.api.ISubtypeRegistry;

public class SubtypeRegistry implements ISubtypeRegistry
{
    private final Map<Item, ISubtypeInterpreter> interpreters;
    
    public SubtypeRegistry() {
        this.interpreters = new IdentityHashMap<Item, ISubtypeInterpreter>();
    }
    
    @Override
    public void useNbtForSubtypes(final Item... items) {
        for (final Item item : items) {
            this.registerSubtypeInterpreter(item, AllNbt.INSTANCE);
        }
    }
    
    @Override
    public void registerNbtInterpreter(final Item item, final ISubtypeInterpreter interpreter) {
        this.registerSubtypeInterpreter(item, interpreter);
    }
    
    @Override
    public void registerSubtypeInterpreter(final Item item, final ISubtypeInterpreter interpreter) {
        ErrorUtil.checkNotNull(item, "item ");
        ErrorUtil.checkNotNull(interpreter, "interpreter");
        if (this.interpreters.containsKey(item)) {
            Log.get().error("An interpreter is already registered for this item: {}", (Object)item, (Object)new IllegalArgumentException());
            return;
        }
        this.interpreters.put(item, interpreter);
    }
    
    @Nullable
    @Override
    public String getSubtypeInfo(final ItemStack itemStack) {
        ErrorUtil.checkNotEmpty(itemStack);
        final Item item = itemStack.func_77973_b();
        final ISubtypeInterpreter subtypeInterpreter = this.interpreters.get(item);
        if (subtypeInterpreter != null) {
            return subtypeInterpreter.getSubtypeInfo(itemStack);
        }
        return null;
    }
    
    @Override
    public boolean hasSubtypeInterpreter(final ItemStack itemStack) {
        ErrorUtil.checkNotEmpty(itemStack);
        final Item item = itemStack.func_77973_b();
        return this.interpreters.containsKey(item);
    }
    
    private static class AllNbt implements ISubtypeInterpreter
    {
        public static final AllNbt INSTANCE;
        
        @Override
        public String apply(final ItemStack itemStack) {
            final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
            if (nbtTagCompound == null || nbtTagCompound.func_82582_d()) {
                return "";
            }
            return nbtTagCompound.toString();
        }
        
        static {
            INSTANCE = new AllNbt();
        }
    }
}
