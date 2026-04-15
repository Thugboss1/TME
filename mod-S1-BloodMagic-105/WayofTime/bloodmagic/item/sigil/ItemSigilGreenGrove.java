// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.IGrowable;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemSigilGreenGrove extends ItemSigilToggleableBase
{
    public ItemSigilGreenGrove() {
        super("green_grove", 150);
    }
    
    @Override
    public boolean onSigilUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos blockPos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (PlayerHelper.isFakePlayer(player)) {
            return false;
        }
        if (NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess() && this.applyBonemeal(world, blockPos, player, stack)) {
            if (!world.field_72995_K) {
                world.func_175718_b(2005, blockPos, 0);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World worldIn, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final int range = 3;
        final int verticalRange = 2;
        final int posX = (int)Math.round(player.field_70165_t - 0.5);
        final int posY = (int)player.field_70163_u;
        final int posZ = (int)Math.round(player.field_70161_v - 0.5);
        for (int ix = posX - range; ix <= posX + range; ++ix) {
            for (int iz = posZ - range; iz <= posZ + range; ++iz) {
                for (int iy = posY - verticalRange; iy <= posY + verticalRange; ++iy) {
                    final BlockPos blockPos = new BlockPos(ix, iy, iz);
                    final IBlockState state = worldIn.func_180495_p(blockPos);
                    if (!BloodMagicAPI.INSTANCE.getBlacklist().getGreenGrove().contains(state) && state.func_177230_c() instanceof IGrowable && worldIn.field_73012_v.nextInt(50) == 0) {
                        final IBlockState preBlockState = worldIn.func_180495_p(blockPos);
                        state.func_177230_c().func_180650_b(worldIn, blockPos, state, worldIn.field_73012_v);
                        final IBlockState newState = worldIn.func_180495_p(blockPos);
                        if (!newState.equals(preBlockState) && !worldIn.field_72995_K) {
                            worldIn.func_175718_b(2005, blockPos, 0);
                        }
                    }
                }
            }
        }
    }
    
    private boolean applyBonemeal(final World worldIn, final BlockPos target, final EntityPlayer player, final ItemStack sigilStack) {
        final IBlockState iblockstate = worldIn.func_180495_p(target);
        final BonemealEvent event = new BonemealEvent(player, worldIn, target, iblockstate, EnumHand.MAIN_HAND, sigilStack);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return false;
        }
        if (event.getResult() == Event.Result.ALLOW) {
            return true;
        }
        if (iblockstate.func_177230_c() instanceof IGrowable) {
            final IGrowable igrowable = (IGrowable)iblockstate.func_177230_c();
            if (igrowable.func_176473_a(worldIn, target, iblockstate, worldIn.field_72995_K)) {
                if (!worldIn.field_72995_K && igrowable.func_180670_a(worldIn, worldIn.field_73012_v, target, iblockstate)) {
                    igrowable.func_176474_b(worldIn, worldIn.field_73012_v, target, iblockstate);
                }
                return true;
            }
        }
        return false;
    }
}
