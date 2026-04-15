// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.core.blocks.IBlockRotatable;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.core.tiles.TileForestry;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.ItemTooltipUtil;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.core.blocks.IBlockWithMeta;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;

public class ItemBlockForestry<B extends Block> extends ItemBlock
{
    public ItemBlockForestry(final B block) {
        super((Block)block);
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public B func_179223_d() {
        return (B)super.func_179223_d();
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    public String func_77667_c(final ItemStack itemstack) {
        final Block block = this.func_179223_d();
        if (block instanceof IBlockWithMeta) {
            final IBlockWithMeta blockMeta = (IBlockWithMeta)block;
            final int meta = itemstack.func_77960_j();
            return block.func_149739_a() + "." + blockMeta.getNameFromMeta(meta);
        }
        return block.func_149739_a();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, (List)tooltip, advanced);
        ItemTooltipUtil.addInformation(stack, world, tooltip, advanced);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (placed) {
            if (this.field_150939_a.hasTileEntity(newState) && stack.func_77973_b() instanceof ItemBlockNBT && stack.func_77978_p() != null) {
                final TileForestry tile = TileUtil.getTile((IBlockAccess)world, pos, TileForestry.class);
                if (tile != null) {
                    tile.func_145839_a(stack.func_77978_p());
                    tile.func_174878_a(pos);
                }
            }
            if (this.field_150939_a instanceof IBlockRotatable) {
                ((IBlockRotatable)this.field_150939_a).rotateAfterPlacement(player, world, pos, side);
            }
        }
        return placed;
    }
}
