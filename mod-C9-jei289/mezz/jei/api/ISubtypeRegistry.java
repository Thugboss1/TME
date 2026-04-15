// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public interface ISubtypeRegistry
{
    void useNbtForSubtypes(final Item... p0);
    
    @Deprecated
    void registerNbtInterpreter(final Item p0, final ISubtypeInterpreter p1);
    
    void registerSubtypeInterpreter(final Item p0, final ISubtypeInterpreter p1);
    
    @Nullable
    String getSubtypeInfo(final ItemStack p0);
    
    boolean hasSubtypeInterpreter(final ItemStack p0);
    
    @FunctionalInterface
    public interface ISubtypeInterpreter extends Function<ItemStack, String>
    {
        public static final String NONE = "";
        
        String apply(final ItemStack p0);
        
        @Deprecated
        @Nullable
        default String getSubtypeInfo(final ItemStack itemStack) {
            return this.apply(itemStack);
        }
    }
}
