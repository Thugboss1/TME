// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.MekanismItems;
import mekanism.api.IAlloyInteraction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemAlloy extends ItemMekanism
{
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if (MekanismConfig.current().general.allowTransmitterAlloyUpgrade.val() && CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.ALLOY_INTERACTION_CAPABILITY, side)) {
            if (!world.field_72995_K) {
                final IAlloyInteraction interaction = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.ALLOY_INTERACTION_CAPABILITY, side);
                final int ordinal = (stack.func_77973_b() == MekanismItems.EnrichedAlloy) ? 1 : ((stack.func_77973_b() == MekanismItems.ReinforcedAlloy) ? 2 : 3);
                interaction.onAlloyInteraction(player, hand, stack, ordinal);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
