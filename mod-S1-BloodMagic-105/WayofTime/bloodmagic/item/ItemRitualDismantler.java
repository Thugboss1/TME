// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import java.util.Iterator;
import java.util.List;
import WayofTime.bloodmagic.ritual.Ritual;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.block.BlockRitualStone;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.RitualComponent;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.util.helper.RitualHelper;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemRitualDismantler extends Item implements IVariantProvider
{
    public ItemRitualDismantler() {
        this.func_77655_b("bloodmagic.ritualDismantler");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        final TileEntity tileEntity = world.func_175625_s(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if (tileEntity instanceof TileMasterRitualStone) {
            final TileMasterRitualStone masterRitualStone = (TileMasterRitualStone)tileEntity;
            final EnumFacing direction = masterRitualStone.getDirection();
            final String ritualName = RitualHelper.getValidRitual(world, pos);
            masterRitualStone.setActive(false);
            if (ritualName.equals("")) {
                world.func_175698_g(pos);
                ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER));
                NetworkHelper.getSoulNetwork(player).syphon(SoulTicket.item(stack, 100));
                return EnumActionResult.SUCCESS;
            }
            final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(ritualName);
            final List<RitualComponent> components = Lists.newArrayList();
            ritual.gatherComponents(components::add);
            for (final RitualComponent component : components) {
                final BlockPos newPos = pos.func_177971_a((Vec3i)component.getOffset(direction));
                if (world.func_180495_p(newPos).func_177230_c() instanceof BlockRitualStone) {
                    world.func_175698_g(newPos);
                    ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(RegistrarBloodMagicBlocks.RITUAL_STONE));
                }
            }
            NetworkHelper.getSoulNetwork(player).syphon(SoulTicket.item(stack, 200));
            return EnumActionResult.SUCCESS;
        }
        else {
            if (player.func_70093_af() && block instanceof BlockRitualStone) {
                block.removedByPlayer(world.func_180495_p(pos), world, pos, player, false);
                ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(RegistrarBloodMagicBlocks.RITUAL_STONE));
                NetworkHelper.getSoulNetwork(player).syphon(SoulTicket.item(stack, 50));
                return EnumActionResult.SUCCESS;
            }
            return EnumActionResult.FAIL;
        }
    }
}
