// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import tk.zeitheron.botanicadds.blocks.tiles.TileGaiaPlate;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.Block;

public class BlockGaiaPlate extends Block implements ITileBlock<TileGaiaPlate>, ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockGaiaPlate() {
        super(Material.field_151576_e);
        this.func_149663_c("gaia_plate");
        this.func_149711_c(3.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        BotaniaAPI.blacklistBlockFromMagnet((Block)this, 32767);
    }
    
    public Class<TileGaiaPlate> getTileClass() {
        return TileGaiaPlate.class;
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockGaiaPlate.AABB;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b()) {
            if (!world.field_72995_K) {
                final ItemStack target = stack.func_77979_a(1);
                final EntityItem item = new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, target);
                item.func_174867_a(40);
                final EntityItem entityItem = item;
                final EntityItem entityItem2 = item;
                final EntityItem entityItem3 = item;
                final double field_70159_w = 0.0;
                entityItem3.field_70179_y = field_70159_w;
                entityItem2.field_70181_x = field_70159_w;
                entityItem.field_70159_w = field_70159_w;
                world.func_72838_d((Entity)item);
            }
            return true;
        }
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileGaiaPlate plate = (TileGaiaPlate)world.func_175625_s(pos);
        int val = (int)(plate.getCurrentMana() / (double)plate.maxMana * 15.0);
        if (plate.getCurrentMana() > 0) {
            val = Math.max(val, 1);
        }
        return val;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconBA.gaia_plate;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.1875, 1.0);
    }
}
