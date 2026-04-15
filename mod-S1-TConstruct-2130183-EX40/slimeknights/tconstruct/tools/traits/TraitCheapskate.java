// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.events.TinkerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitCheapskate extends AbstractTrait
{
    public TraitCheapskate() {
        super("cheapskate", TextFormatting.GRAY);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onToolBuilding(final TinkerEvent.OnItemBuilding event) {
        if (TinkerUtil.hasTrait(event.tag, this.getIdentifier())) {
            final ToolNBT data = TagUtil.getToolStats(event.tag);
            data.durability = Math.max(1, data.durability * 80 / 100);
            TagUtil.setToolTag(event.tag, data.get());
        }
    }
}
