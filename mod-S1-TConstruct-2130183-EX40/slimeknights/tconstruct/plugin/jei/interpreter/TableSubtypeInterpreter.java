// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.interpreter;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class TableSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public String apply(final ItemStack itemStack) {
        final String meta = itemStack.func_77960_j() + ":";
        final NBTTagCompound tag = TagUtil.getTagSafe(itemStack).func_74775_l("textureBlock");
        final ItemStack legs = new ItemStack(tag);
        if (!legs.func_190926_b()) {
            return meta + legs.func_77973_b().getRegistryName() + ":" + legs.func_77960_j();
        }
        return meta;
    }
}
