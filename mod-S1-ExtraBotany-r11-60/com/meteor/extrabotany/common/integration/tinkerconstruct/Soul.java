// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.tinkerconstruct;

import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

public class Soul extends AbstractTraitLeveled
{
    public static final Soul soul;
    
    public Soul() {
        super("soul", "1", 49151, 3, 1);
    }
    
    public void applyModifierEffect(final NBTTagCompound rootCompound) {
        final NBTTagCompound toolTag = TagUtil.getToolTag(rootCompound);
        final int modifiers = toolTag.func_74762_e("FreeModifiers") + 3;
        toolTag.func_74768_a("FreeModifiers", Math.max(0, modifiers));
        TagUtil.setToolTag(rootCompound, toolTag);
    }
    
    static {
        soul = new Soul();
    }
}
