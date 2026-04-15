// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemMetadata extends ItemBlock
{
    public ItemMetadata(final Block block) {
        super(block);
    }
    
    public int func_77647_b(final int damage) {
        return 0;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!(this.field_150939_a instanceof IBlockMetadata)) {
            return false;
        }
        final int placedMeta = ((IBlockMetadata)this.field_150939_a).getPlacedMeta(stack, world, pos, side);
        if (placedMeta < 0) {
            return false;
        }
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        if (world.func_180495_p(pos).func_177230_c() == this.field_150939_a) {
            final TileEntityMetadata tile = TileEntityMetadata.getTile((IBlockAccess)world, pos);
            if (tile != null) {
                tile.setTileMetadata(placedMeta, false);
            }
            func_179224_a(world, player, pos, stack);
            this.field_150939_a.func_180633_a(world, pos, newState, (EntityLivingBase)player, stack);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_77653_i(final ItemStack itemStack) {
        return ((IBlockMetadata)this.field_150939_a).getDisplayName(itemStack);
    }
}
