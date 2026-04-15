// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;

public class ModEmerald extends ToolModifier
{
    public ModEmerald() {
        super("emerald", 4322180);
        this.addAspects(new ModifierAspect.SingleAspect(this), new ModifierAspect.DataAspect((T)this), ModifierAspect.freeModifier);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final ToolNBT data = TagUtil.getToolStats(rootCompound);
        final ToolNBT base = TagUtil.getOriginalToolStats(rootCompound);
        final ToolNBT toolNBT = data;
        toolNBT.durability += base.durability / 2;
        if (data.harvestLevel < 2) {
            final ToolNBT toolNBT2 = data;
            ++toolNBT2.harvestLevel;
        }
        TagUtil.setToolTag(rootCompound, data.get());
    }
}
