// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModCreative extends Modifier
{
    public ModCreative() {
        super("creative");
    }
    
    @Override
    public boolean isHidden() {
        return true;
    }
    
    @Override
    public void updateNBT(final NBTTagCompound modifierTag) {
        final ModifierNBT tag;
        final ModifierNBT data = tag = ModifierNBT.readTag(modifierTag);
        ++tag.level;
        data.write(modifierTag);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final NBTTagCompound toolTag = TagUtil.getToolTag(rootCompound);
        final ModifierNBT data = ModifierNBT.readTag(modifierTag);
        final int modifiers = toolTag.func_74762_e("FreeModifiers") + data.level;
        toolTag.func_74768_a("FreeModifiers", Math.max(0, modifiers));
    }
}
