// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import java.util.Random;
import noppes.npcs.CustomItems;
import net.minecraft.item.ItemStack;
import noppes.npcs.blocks.tiles.TileDoor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.BlockDoor;

public abstract class BlockNpcDoorInterface extends BlockDoor implements ITileEntityProvider
{
    public BlockNpcDoorInterface() {
        super(Material.field_151575_d);
        this.field_149758_A = true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileDoor();
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(CustomItems.scriptedDoorTool, 1, this.func_180651_a(state));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        if (state.func_177229_b((IProperty)BlockNpcDoorInterface.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER) {
            final IBlockState iblockstate1 = worldIn.func_180495_p(pos.func_177984_a());
            if (iblockstate1.func_177230_c() == this) {
                state = state.func_177226_a((IProperty)BlockNpcDoorInterface.field_176521_M, iblockstate1.func_177229_b((IProperty)BlockNpcDoorInterface.field_176521_M)).func_177226_a((IProperty)BlockNpcDoorInterface.field_176522_N, iblockstate1.func_177229_b((IProperty)BlockNpcDoorInterface.field_176522_N));
            }
        }
        else {
            final IBlockState iblockstate1 = worldIn.func_180495_p(pos.func_177977_b());
            if (iblockstate1.func_177230_c() == this) {
                state = state.func_177226_a((IProperty)BlockNpcDoorInterface.field_176520_a, iblockstate1.func_177229_b((IProperty)BlockNpcDoorInterface.field_176520_a)).func_177226_a((IProperty)BlockNpcDoorInterface.field_176519_b, iblockstate1.func_177229_b((IProperty)BlockNpcDoorInterface.field_176519_b));
            }
        }
        return state;
    }
    
    public Block func_149663_c(final String name) {
        this.setRegistryName(name);
        return super.func_149663_c(name);
    }
}
