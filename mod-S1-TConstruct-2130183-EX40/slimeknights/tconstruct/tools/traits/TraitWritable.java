// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

public class TraitWritable extends AbstractTraitLeveled
{
    public TraitWritable(final int levels) {
        super("writable", String.valueOf(levels), 16777215, 3, 1);
    }
    
    @Override
    public void applyModifierEffect(final NBTTagCompound rootCompound) {
        final NBTTagCompound toolTag = TagUtil.getToolTag(rootCompound);
        final int modifiers = toolTag.func_74762_e("FreeModifiers") + this.levels;
        toolTag.func_74768_a("FreeModifiers", Math.max(0, modifiers));
        TagUtil.setToolTag(rootCompound, toolTag);
    }
}
