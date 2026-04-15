// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.ranged;

import net.minecraft.item.ItemStack;
import java.util.Optional;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class RangedRenderEvents
{
    @SubscribeEvent
    public static void onRenderPlayer(final RenderLivingEvent.Pre<EntityPlayer> event) {
        if (!(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntity();
        EnumHand right = EnumHand.MAIN_HAND;
        EnumHand left = EnumHand.OFF_HAND;
        if (player instanceof EntityPlayerSP && player.func_184591_cq() == EnumHandSide.LEFT) {
            right = EnumHand.OFF_HAND;
            left = EnumHand.MAIN_HAND;
        }
        if (event.getRenderer().func_177087_b() instanceof ModelBiped) {
            if (isCarryingLoadedCrossbow(player, right)) {
                ((ModelBiped)event.getRenderer().func_177087_b()).field_187076_m = ModelBiped.ArmPose.BOW_AND_ARROW;
            }
            else if (isCarryingLoadedCrossbow(player, left)) {
                ((ModelBiped)event.getRenderer().func_177087_b()).field_187075_l = ModelBiped.ArmPose.BOW_AND_ARROW;
            }
        }
    }
    
    private static boolean isCarryingLoadedCrossbow(final EntityPlayer entityPlayer, final EnumHand hand) {
        return Optional.ofNullable(entityPlayer).map(player -> player.func_184586_b(hand)).filter(stack -> stack.func_77973_b() == TinkerRangedWeapons.crossBow).map(stack -> TinkerRangedWeapons.crossBow.isLoaded(stack)).orElse(false);
    }
}
