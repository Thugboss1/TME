// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration2;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.IPostBlock;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWoodenPost extends TileEntityIEBase implements IPostBlock, IEBlockInterfaces.IFaceShape, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IHasObjProperty, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IHammerInteraction
{
    public static ArrayList<? extends Enum> postMetaProperties;
    public byte dummy;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    static ArrayList<String> emptyDisplayList;
    
    public static boolean _Immovable() {
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.dummy = nbt.func_74771_c("dummy");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74774_a("dummy", this.dummy);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.func_174877_v().func_177982_a(-1, 0, -1), this.func_174877_v().func_177982_a(1, 4, 1));
    }
    
    @Override
    public ArrayList<String> compileDisplayList() {
        if (this.dummy != 0) {
            return TileEntityWoodenPost.emptyDisplayList;
        }
        final ArrayList<String> list = new ArrayList<String>();
        list.add("base");
        for (int i = 0; i <= 2; ++i) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, 1 + i, 0));
            if (te instanceof TileEntityWoodenPost) {
                for (final EnumFacing f : EnumFacing.field_176754_o) {
                    if (((TileEntityWoodenPost)te).hasConnection(f)) {
                        if (i == 2) {
                            final TileEntityWoodenPost arm = (TileEntityWoodenPost)this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(0, 1 + i, 0).func_177972_a(f));
                            final boolean down = arm.hasConnection(EnumFacing.DOWN);
                            if (down) {
                                list.add("arm_" + f.func_176742_j() + "_down");
                            }
                            else {
                                list.add("arm_" + f.func_176742_j() + "_up");
                            }
                        }
                        else {
                            list.add("con_" + i + "_" + f.func_176742_j());
                        }
                    }
                }
            }
        }
        return list;
    }
    
    @Override
    public BlockFaceShape getFaceShape(final EnumFacing side) {
        if (this.dummy == 0) {
            return (side == EnumFacing.DOWN) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.UNDEFINED;
        }
        if (this.dummy >= 3) {
            return (side == EnumFacing.UP || (this.dummy > 3 && side == EnumFacing.DOWN)) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.UNDEFINED;
        }
        return BlockFaceShape.CENTER;
    }
    
    public boolean hasConnection(final EnumFacing dir) {
        final BlockPos pos = this.func_174877_v().func_177972_a(dir);
        if (this.dummy > 0 && this.dummy < 3) {
            final IBlockState state = this.field_145850_b.func_180495_p(pos);
            for (final Enum meta : TileEntityWoodenPost.postMetaProperties) {
                if (state.func_177228_b().containsValue((Object)meta)) {
                    return false;
                }
            }
            final AxisAlignedBB boundingBox = state.func_185900_c((IBlockAccess)this.field_145850_b, pos);
            final double minX = boundingBox.field_72340_a;
            final double maxX = boundingBox.field_72336_d;
            final double minZ = boundingBox.field_72339_c;
            final double maxZ = boundingBox.field_72334_f;
            final boolean connect = (dir == EnumFacing.NORTH) ? (maxZ == 1.0) : ((dir == EnumFacing.SOUTH) ? (minZ == 0.0) : ((dir == EnumFacing.WEST) ? (maxX == 1.0) : (minX == 0.0)));
            return connect && ((dir.func_176740_k() == EnumFacing.Axis.Z && minX > 0.0 && maxX < 1.0) || (dir.func_176740_k() == EnumFacing.Axis.X && minZ > 0.0 && maxZ < 1.0));
        }
        if (this.dummy == 3) {
            final TileEntity te = this.field_145850_b.func_175625_s(pos);
            return te instanceof TileEntityWoodenPost && ((TileEntityWoodenPost)te).dummy - 3 == dir.ordinal();
        }
        if (this.dummy <= 3) {
            return false;
        }
        if (this.field_145850_b.func_175623_d(pos)) {
            return false;
        }
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        if (state.func_185904_a().func_76222_j()) {
            return false;
        }
        final AxisAlignedBB boundingBox = state.func_185900_c((IBlockAccess)this.field_145850_b, pos);
        return (dir == EnumFacing.UP) ? (boundingBox.field_72338_b == 0.0) : (dir == EnumFacing.DOWN && boundingBox.field_72337_e == 1.0);
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.dummy == 0) {
            return new float[] { 0.25f, 0.0f, 0.25f, 0.75f, 1.0f, 0.75f };
        }
        if (this.dummy <= 2) {
            return new float[] { this.hasConnection(EnumFacing.WEST) ? 0.0f : 0.375f, 0.0f, this.hasConnection(EnumFacing.NORTH) ? 0.0f : 0.375f, this.hasConnection(EnumFacing.EAST) ? 1.0f : 0.625f, 1.0f, this.hasConnection(EnumFacing.SOUTH) ? 1.0f : 0.625f };
        }
        if (this.dummy == 3) {
            return new float[] { this.hasConnection(EnumFacing.WEST) ? 0.0f : 0.3125f, 0.0f, this.hasConnection(EnumFacing.NORTH) ? 0.0f : 0.3125f, this.hasConnection(EnumFacing.EAST) ? 1.0f : 0.6875f, 1.0f, this.hasConnection(EnumFacing.SOUTH) ? 1.0f : 0.6875f };
        }
        final float down = this.hasConnection(EnumFacing.DOWN) ? 0.0f : 0.4375f;
        final float up = (down > 0.0f) ? 1.0f : 0.5625f;
        if (this.dummy - 3 == 2) {
            return new float[] { 0.3125f, down, 0.3125f, 0.6875f, up, 1.0f };
        }
        if (this.dummy - 3 == 3) {
            return new float[] { 0.3125f, down, 0.0f, 0.6875f, up, 0.6875f };
        }
        if (this.dummy - 3 == 4) {
            return new float[] { 0.3125f, down, 0.3125f, 1.0f, up, 0.6875f };
        }
        if (this.dummy - 3 == 5) {
            return new float[] { 0.0f, down, 0.3125f, 0.6875f, up, 0.6875f };
        }
        return null;
    }
    
    @Override
    public boolean isDummy() {
        return this.dummy != 0;
    }
    
    @Override
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int i = 1; i <= 3; ++i) {
            this.field_145850_b.func_175656_a(pos.func_177982_a(0, i, 0), state);
            ((TileEntityWoodenPost)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).dummy = (byte)i;
            this.field_145850_b.func_175641_c(pos.func_177982_a(0, i, 0), this.func_145838_q(), 255, 0);
        }
    }
    
    @Override
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        if (this.dummy <= 3) {
            for (int i = 0; i <= 3; ++i) {
                if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0)) instanceof TileEntityWoodenPost) {
                    this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0));
                }
                if (i == 3) {
                    for (final EnumFacing facing : EnumFacing.field_176754_o) {
                        final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0).func_177972_a(facing));
                        if (te instanceof TileEntityWoodenPost && ((TileEntityWoodenPost)te).dummy == 3 + facing.ordinal()) {
                            this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0).func_177972_a(facing));
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (this.dummy == 3 && side.func_176740_k() != EnumFacing.Axis.Y) {
            final BlockPos offsetPos = this.func_174877_v().func_177972_a(side);
            if (!this.field_145850_b.func_175623_d(offsetPos)) {
                return false;
            }
            TileEntity perpendicular = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(side.func_176746_e()));
            if (perpendicular instanceof TileEntityWoodenPost && ((TileEntityWoodenPost)perpendicular).dummy - 3 == side.func_176746_e().ordinal()) {
                return false;
            }
            perpendicular = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(side.func_176735_f()));
            if (perpendicular instanceof TileEntityWoodenPost && ((TileEntityWoodenPost)perpendicular).dummy - 3 == side.func_176735_f().ordinal()) {
                return false;
            }
            this.field_145850_b.func_175656_a(offsetPos, this.field_145850_b.func_180495_p(this.func_174877_v()));
            ((TileEntityWoodenPost)this.field_145850_b.func_175625_s(offsetPos)).dummy = (byte)(3 + side.ordinal());
            this.markBlockForUpdate(offsetPos, null);
            this.markBlockForUpdate(this.func_174877_v().func_177982_a(0, -3, 0), null);
        }
        else if (this.dummy > 3) {
            final EnumFacing f = EnumFacing.func_82600_a(this.dummy - 3).func_176734_d();
            this.field_145850_b.func_175698_g(this.func_174877_v());
            this.markBlockForUpdate(this.func_174877_v().func_177972_a(f).func_177982_a(0, -3, 0), null);
        }
        return false;
    }
    
    @Override
    public boolean canConnectTransformer(final IBlockAccess world, final BlockPos pos) {
        return this.dummy > 0 && this.dummy <= 3;
    }
    
    static {
        TileEntityWoodenPost.postMetaProperties = Lists.newArrayList((Object[])new Enum[] { BlockTypes_WoodenDevice1.POST, BlockTypes_MetalDecoration2.ALUMINUM_POST, BlockTypes_MetalDecoration2.STEEL_POST });
        TileEntityWoodenPost.emptyDisplayList = new ArrayList<String>();
    }
}
