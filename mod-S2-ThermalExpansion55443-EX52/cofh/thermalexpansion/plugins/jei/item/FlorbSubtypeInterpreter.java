// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.item;

import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class FlorbSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public static final FlorbSubtypeInterpreter INSTANCE;
    
    private FlorbSubtypeInterpreter() {
    }
    
    public String apply(final ItemStack stack) {
        if (stack.func_77978_p() == null || !stack.func_77978_p().func_74764_b("Fluid")) {
            return "";
        }
        return stack.func_77978_p().func_74779_i("Fluid");
    }
    
    static {
        INSTANCE = new FlorbSubtypeInterpreter();
    }
}
