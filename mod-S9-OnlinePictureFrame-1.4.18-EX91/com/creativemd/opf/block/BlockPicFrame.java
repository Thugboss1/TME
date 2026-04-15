// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.block;

import net.minecraft.block.BlockDirectional;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.init.Blocks;
import com.creativemd.creativecore.client.rendering.RenderBox;
import java.util.ArrayList;
import com.creativemd.opf.gui.SubContainerPic;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import com.creativemd.opf.gui.SubGuiPic;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import com.creativemd.opf.OPFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import com.creativemd.creativecore.common.utils.math.box.AlignedBox;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.creativemd.creativecore.common.block.TileEntityState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import com.creativemd.creativecore.client.rendering.model.ICreativeRendered;
import com.creativemd.creativecore.common.gui.opener.IGuiCreator;
import net.minecraft.block.BlockContainer;

public class BlockPicFrame extends BlockContainer implements IGuiCreator, ICreativeRendered
{
    public static final PropertyDirection FACING;
    
    public BlockPicFrame() {
        super(Material.field_151575_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockPicFrame.FACING, (Comparable)EnumFacing.EAST));
        this.func_149647_a(CreativeTabs.field_78031_c);
        this.func_149752_b(2.5f);
        this.func_149711_c(2.0f);
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)new TileEntityState(state, world.func_175625_s(pos));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockPicFrame.FACING, (Comparable)facing);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockPicFrame.FACING, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockPicFrame.FACING)).func_176745_a();
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockPicFrame.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockPicFrame.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)BlockPicFrame.FACING)));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockPicFrame.FACING });
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        final AlignedBox cube = new AlignedBox(0.0f, 0.0f, 0.0f, 0.05f, 1.0f, 1.0f);
        final EnumFacing direction = (EnumFacing)blockState.func_177229_b((IProperty)BlockPicFrame.FACING);
        return rotateCube(cube, direction).getBB();
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity te = source.func_175625_s(pos);
        if (te instanceof TileEntityPicFrame) {
            return TileEntityPicFrame.getBoundingBox((TileEntityPicFrame)te, te.func_145832_p());
        }
        final AlignedBox cube = new AlignedBox(0.0f, 0.0f, 0.0f, 0.05f, 1.0f, 1.0f);
        final EnumFacing direction = (EnumFacing)state.func_177229_b((IProperty)BlockPicFrame.FACING);
        return rotateCube(cube, direction).getBB();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K && OPFrame.CONFIG.canInteract(player, world)) {
            GuiHandler.openGui(player, world, pos);
        }
        return true;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return (TileEntity)new TileEntityPicFrame();
    }
    
    @SideOnly(Side.CLIENT)
    public SubGui getGui(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityPicFrame) {
            return new SubGuiPic((TileEntityPicFrame)te);
        }
        return null;
    }
    
    public SubContainer getContainer(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityPicFrame) {
            return (SubContainer)new SubContainerPic((TileEntityPicFrame)te, player);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public ArrayList<RenderBox> getRenderingCubes(final IBlockState state, final TileEntity te, final ItemStack stack) {
        final ArrayList<RenderBox> cubes = new ArrayList<RenderBox>();
        RenderBox cube = new RenderBox(0.0f, 0.0f, 0.0f, 0.03f, 1.0f, 1.0f, Blocks.field_150344_f);
        if (te instanceof TileEntityPicFrame && ((TileEntityPicFrame)te).visibleFrame) {
            cube = new RenderBox(rotateCube((AlignedBox)cube, (EnumFacing)state.func_177229_b((IProperty)BlockPicFrame.FACING)), cube);
            cubes.add(cube);
        }
        else if (!(te instanceof TileEntityPicFrame)) {
            cubes.add(cube);
        }
        return cubes;
    }
    
    public static AlignedBox rotateCube(final AlignedBox cube, final EnumFacing direction) {
        return rotateCube(cube, direction, new Vec3d(0.5, 0.5, 0.5));
    }
    
    public static AlignedBox rotateCube(final AlignedBox cube, final EnumFacing direction, final Vec3d center) {
        final AlignedBox rotateCube = new AlignedBox(cube);
        applyCubeRotation(rotateCube, direction, center);
        return rotateCube;
    }
    
    public static Vec3d applyVectorRotation(final Vec3d vector, final EnumFacing EnumFacing) {
        final double tempX = vector.field_72450_a;
        final double tempY = vector.field_72448_b;
        final double tempZ = vector.field_72449_c;
        double posX = tempX;
        double posY = tempY;
        double posZ = tempZ;
        switch (EnumFacing) {
            case UP: {
                posX = -tempY;
                posY = tempX;
                break;
            }
            case DOWN: {
                posX = tempY;
                posY = -tempX;
                break;
            }
            case SOUTH: {
                posX = -tempZ;
                posZ = tempX;
                break;
            }
            case NORTH: {
                posX = tempZ;
                posZ = -tempX;
                break;
            }
            case WEST: {
                posX = -tempX;
                posZ = -tempZ;
                break;
            }
        }
        return new Vec3d(posX, posY, posZ);
    }
    
    public static void applyCubeRotation(final AlignedBox cube, final EnumFacing EnumFacing, final Vec3d center) {
        float minX = cube.minX;
        float minY = cube.minY;
        float minZ = cube.minZ;
        float maxX = cube.maxX;
        float maxY = cube.maxY;
        float maxZ = cube.maxZ;
        if (center != null) {
            minX -= (float)center.field_72450_a;
            minY -= (float)center.field_72448_b;
            minZ -= (float)center.field_72449_c;
            maxX -= (float)center.field_72450_a;
            maxY -= (float)center.field_72448_b;
            maxZ -= (float)center.field_72449_c;
        }
        Vec3d min = applyVectorRotation(new Vec3d((double)minX, (double)minY, (double)minZ), EnumFacing);
        Vec3d max = applyVectorRotation(new Vec3d((double)maxX, (double)maxY, (double)maxZ), EnumFacing);
        if (center != null) {
            min = min.func_72441_c(center.field_72450_a, center.field_72448_b, center.field_72449_c);
            max = max.func_72441_c(center.field_72450_a, center.field_72448_b, center.field_72449_c);
        }
        if (min.field_72450_a < max.field_72450_a) {
            cube.minX = (float)min.field_72450_a;
            cube.maxX = (float)max.field_72450_a;
        }
        else {
            cube.minX = (float)max.field_72450_a;
            cube.maxX = (float)min.field_72450_a;
        }
        if (min.field_72448_b < max.field_72448_b) {
            cube.minY = (float)min.field_72448_b;
            cube.maxY = (float)max.field_72448_b;
        }
        else {
            cube.minY = (float)max.field_72448_b;
            cube.maxY = (float)min.field_72448_b;
        }
        if (min.field_72449_c < max.field_72449_c) {
            cube.minZ = (float)min.field_72449_c;
            cube.maxZ = (float)max.field_72449_c;
        }
        else {
            cube.minZ = (float)max.field_72449_c;
            cube.maxZ = (float)min.field_72449_c;
        }
    }
    
    static {
        FACING = BlockDirectional.field_176387_N;
    }
}
