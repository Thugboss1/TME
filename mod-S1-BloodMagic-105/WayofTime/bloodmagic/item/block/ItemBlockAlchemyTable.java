// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.block;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.tile.TileAlchemyTable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemBlock;

public class ItemBlockAlchemyTable extends ItemBlock implements IVariantProvider
{
    public ItemBlockAlchemyTable(final Block block) {
        super(block);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final float yaw = player.field_70177_z;
        final EnumFacing direction = EnumFacing.func_176733_a((double)yaw);
        if (direction.func_96559_d() != 0) {
            return false;
        }
        if (!world.func_175623_d(pos.func_177972_a(direction))) {
            return false;
        }
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        if (!world.func_180501_a(pos.func_177972_a(direction), newState, 3)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this.field_150939_a) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileAlchemyTable) {
                ((TileAlchemyTable)tile).setInitialTableParameters(direction, false, pos.func_177972_a(direction));
            }
            final TileEntity slaveTile = world.func_175625_s(pos.func_177972_a(direction));
            if (slaveTile instanceof TileAlchemyTable) {
                ((TileAlchemyTable)slaveTile).setInitialTableParameters(direction, true, pos);
            }
            func_179224_a(world, player, pos, stack);
            this.field_150939_a.func_180633_a(world, pos, state, (EntityLivingBase)player, stack);
        }
        return true;
    }
    
    public void gatherVariants(final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"inventory");
    }
}
