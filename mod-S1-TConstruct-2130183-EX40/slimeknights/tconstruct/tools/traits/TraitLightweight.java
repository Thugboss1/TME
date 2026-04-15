// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.tools.ProjectileLauncherNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitLightweight extends AbstractTrait
{
    private final float bonus = 0.1f;
    
    public TraitLightweight() {
        super("lightweight", 65280);
    }
    
    @Override
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final ToolNBT data = TagUtil.getToolStats(rootCompound);
        data.attackSpeedMultiplier = 1.1f;
        TagUtil.setToolTag(rootCompound, data.get());
        if (TinkerUtil.hasCategory(rootCompound, Category.LAUNCHER)) {
            final ProjectileLauncherNBT projectileLauncherNBT;
            final ProjectileLauncherNBT launcherData = projectileLauncherNBT = new ProjectileLauncherNBT(TagUtil.getToolTag(rootCompound));
            projectileLauncherNBT.drawSpeed += launcherData.drawSpeed * 0.1f;
            TagUtil.setToolTag(rootCompound, launcherData.get());
        }
    }
    
    @Override
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        event.setNewSpeed(event.getNewSpeed() * 1.1f);
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.dfPercent.format(0.10000000149011612)));
    }
}
