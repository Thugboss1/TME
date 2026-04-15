// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.interpreter;

import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class ToolPartSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public String apply(final ItemStack itemStack) {
        final String meta = itemStack.func_77952_i() + ":";
        final Material material = TinkerUtil.getMaterialFromStack(itemStack);
        if (material == null) {
            return meta;
        }
        return meta + material.getIdentifier();
    }
}
