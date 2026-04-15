// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.interpreter;

import net.minecraft.item.Item;
import slimeknights.tconstruct.library.tools.Pattern;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class PatternSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public String apply(final ItemStack itemStack) {
        final String meta = itemStack.func_77952_i() + ":";
        final Item part = Pattern.getPartFromTag(itemStack);
        if (part == null) {
            return meta;
        }
        return meta + part.getRegistryName();
    }
}
