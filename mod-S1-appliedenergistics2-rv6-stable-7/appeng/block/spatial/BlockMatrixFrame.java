// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.spatial;

import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.Explosion;
import java.util.List;
import java.util.Arrays;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseBlock;

public class BlockMatrixFrame extends AEBaseBlock implements ICustomCollision
{
    public BlockMatrixFrame() {
        super(Material.field_151574_g);
        this.func_149752_b(6000000.0f);
        this.func_149722_s();
        this.func_149713_g(0);
        this.setOpaque(false);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> itemStacks) {
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        return Arrays.asList(new AxisAlignedBB[0]);
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        out.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return false;
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
}
