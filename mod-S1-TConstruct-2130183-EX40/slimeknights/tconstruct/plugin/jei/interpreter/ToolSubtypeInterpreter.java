// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.interpreter;

import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class ToolSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public String apply(final ItemStack itemStack) {
        final StringBuilder builder = new StringBuilder();
        builder.append(itemStack.func_77952_i());
        final NBTTagList materials = TagUtil.getBaseMaterialsTagList(itemStack);
        if (materials.func_150303_d() == TagUtil.TAG_TYPE_STRING) {
            builder.append(':');
            for (int i = 0; i < materials.func_74745_c(); ++i) {
                if (i != 0) {
                    builder.append(',');
                }
                builder.append(materials.func_150307_f(i));
            }
        }
        return builder.toString();
    }
}
