// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitBonusSpeed extends AbstractTrait
{
    protected final float speed;
    
    public TraitBonusSpeed(final String identifier, final float speed) {
        super(identifier, 16777215);
        this.speed = speed;
    }
    
    @Override
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        if (!TinkerUtil.hasTrait(rootCompound, this.identifier)) {
            final ToolNBT toolStats;
            final ToolNBT data = toolStats = TagUtil.getToolStats(rootCompound);
            toolStats.speed += this.speed;
            TagUtil.setToolTag(rootCompound, data.get());
        }
        super.applyEffect(rootCompound, modifierTag);
    }
}
