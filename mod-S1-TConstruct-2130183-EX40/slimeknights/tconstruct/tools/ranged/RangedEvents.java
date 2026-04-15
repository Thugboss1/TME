// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.ranged;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Collection;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import slimeknights.tconstruct.tools.ranged.item.BoltCore;
import slimeknights.tconstruct.tools.TinkerTools;
import java.util.function.Predicate;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import java.util.List;
import slimeknights.tconstruct.library.events.TinkerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class RangedEvents
{
    @SubscribeEvent
    public static void onToolPartReplacement(final TinkerEvent.OnToolPartReplacement event) {
        if (event.toolStack.func_77973_b() == TinkerRangedWeapons.bolt) {
            final List<ItemStack> extraParts = event.replacementParts.stream().filter(Objects::nonNull).filter(stack -> stack.func_77973_b() == TinkerTools.boltCore).map((Function<? super Object, ?>)BoltCore::getHeadStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
            event.replacementParts.addAll((Collection)new ArrayList(extraParts));
        }
    }
}
