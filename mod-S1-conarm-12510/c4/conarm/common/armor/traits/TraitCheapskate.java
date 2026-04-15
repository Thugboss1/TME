// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import c4.conarm.lib.armor.ArmorNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import c4.conarm.lib.events.ArmoryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitCheapskate extends AbstractArmorTrait
{
    public TraitCheapskate() {
        super("cheapskate", TextFormatting.GRAY);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onArmorBuilding(final ArmoryEvent.OnItemBuilding evt) {
        if (TinkerUtil.hasTrait(evt.tag, this.getIdentifier())) {
            final ArmorNBT data = ArmorTagUtil.getArmorStats(evt.tag);
            data.durability = Math.max(1, data.durability * 80 / 100);
            TagUtil.setToolTag(evt.tag, data.get());
        }
    }
}
