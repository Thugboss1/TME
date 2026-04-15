// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import net.minecraft.block.properties.IProperty;
import appeng.api.util.IOrientableBlock;
import net.minecraft.util.EnumHand;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import appeng.api.util.IOrientable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.RayTraceResult;
import appeng.util.LookDirection;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import appeng.util.Platform;
import java.util.Iterator;
import appeng.helpers.ICustomCollision;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import appeng.helpers.AEGlassMaterial;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public abstract class AEBaseBlock extends Block
{
    private boolean isOpaque;
    private boolean isFullSize;
    private boolean hasSubtypes;
    private boolean isInventory;
    protected AxisAlignedBB boundingBox;
    
    protected AEBaseBlock(final Material mat) {
        super(mat);
        this.isOpaque = true;
        this.isFullSize = true;
        this.hasSubtypes = false;
        this.isInventory = false;
        this.boundingBox = AEBaseBlock.field_185505_j;
        if (mat == AEGlassMaterial.INSTANCE || mat == Material.field_151592_s) {
            this.func_149672_a(SoundType.field_185853_f);
        }
        else if (mat == Material.field_151576_e) {
            this.func_149672_a(SoundType.field_185851_d);
        }
        else if (mat == Material.field_151575_d) {
            this.func_149672_a(SoundType.field_185848_a);
        }
        else {
            this.func_149672_a(SoundType.field_185852_e);
        }
        this.func_149713_g(255);
        this.func_149715_a(0.0f);
        this.func_149711_c(2.2f);
        this.setHarvestLevel("pickaxe", 0);
        this.field_149787_q = this.isFullSize();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, this.getAEStates());
    }
    
    public final boolean func_149721_r(final IBlockState state) {
        return this.isFullSize() && this.isOpaque();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return this.boundingBox;
    }
    
    public void func_185477_a(final IBlockState state, final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, @Nullable final Entity e, final boolean p_185477_7_) {
        final ICustomCollision collisionHandler = this.getCustomCollision(w, pos);
        if (collisionHandler != null && bb != null) {
            final List<AxisAlignedBB> tmp = new ArrayList<AxisAlignedBB>();
            collisionHandler.addCollidingBlockToList(w, pos, bb, tmp, e);
            for (final AxisAlignedBB b : tmp) {
                final AxisAlignedBB offset = b.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
                if (bb.func_72326_a(offset)) {
                    out.add(offset);
                }
            }
        }
        else {
            super.func_185477_a(state, w, pos, bb, (List)out, e, p_185477_7_);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_180640_a(final IBlockState state, final World w, final BlockPos pos) {
        final ICustomCollision collisionHandler = this.getCustomCollision(w, pos);
        if (collisionHandler != null) {
            if (Platform.isClient()) {
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                final LookDirection ld = Platform.getPlayerRay(player, Platform.getEyeOffset(player));
                final Iterable<AxisAlignedBB> bbs = collisionHandler.getSelectedBoundingBoxesFromPool(w, pos, (Entity)Minecraft.func_71410_x().field_71439_g, true);
                AxisAlignedBB br = null;
                double lastDist = 0.0;
                for (final AxisAlignedBB bb : bbs) {
                    this.boundingBox = bb;
                    final RayTraceResult r = super.func_180636_a(state, w, pos, ld.getA(), ld.getB());
                    this.boundingBox = AEBaseBlock.field_185505_j;
                    if (r != null) {
                        final double xLen = ld.getA().field_72450_a - r.field_72307_f.field_72450_a;
                        final double yLen = ld.getA().field_72448_b - r.field_72307_f.field_72448_b;
                        final double zLen = ld.getA().field_72449_c - r.field_72307_f.field_72449_c;
                        final double thisDist = xLen * xLen + yLen * yLen + zLen * zLen;
                        if (br != null && lastDist <= thisDist) {
                            continue;
                        }
                        lastDist = thisDist;
                        br = bb;
                    }
                }
                if (br != null) {
                    br = new AxisAlignedBB(br.field_72340_a + pos.func_177958_n(), br.field_72338_b + pos.func_177956_o(), br.field_72339_c + pos.func_177952_p(), br.field_72336_d + pos.func_177958_n(), br.field_72337_e + pos.func_177956_o(), br.field_72334_f + pos.func_177952_p());
                    return br;
                }
            }
            AxisAlignedBB b = null;
            for (final AxisAlignedBB bx : collisionHandler.getSelectedBoundingBoxesFromPool(w, pos, null, false)) {
                if (b == null) {
                    b = bx;
                }
                else {
                    final double minX = Math.min(b.field_72340_a, bx.field_72340_a);
                    final double minY = Math.min(b.field_72338_b, bx.field_72338_b);
                    final double minZ = Math.min(b.field_72339_c, bx.field_72339_c);
                    final double maxX = Math.max(b.field_72336_d, bx.field_72336_d);
                    final double maxY = Math.max(b.field_72337_e, bx.field_72337_e);
                    final double maxZ = Math.max(b.field_72334_f, bx.field_72334_f);
                    b = new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
                }
            }
            if (b == null) {
                b = new AxisAlignedBB(16.0, 16.0, 16.0, 0.0, 0.0, 0.0);
            }
            else {
                b = new AxisAlignedBB(b.field_72340_a + pos.func_177958_n(), b.field_72338_b + pos.func_177956_o(), b.field_72339_c + pos.func_177952_p(), b.field_72336_d + pos.func_177958_n(), b.field_72337_e + pos.func_177956_o(), b.field_72334_f + pos.func_177952_p());
            }
            return b;
        }
        return super.func_180640_a(state, w, pos);
    }
    
    public final boolean func_149662_c(final IBlockState state) {
        return this.isOpaque();
    }
    
    public RayTraceResult func_180636_a(final IBlockState state, final World w, final BlockPos pos, final Vec3d a, final Vec3d b) {
        final ICustomCollision collisionHandler = this.getCustomCollision(w, pos);
        if (collisionHandler == null) {
            this.boundingBox = AEBaseBlock.field_185505_j;
            return super.func_180636_a(state, w, pos, a, b);
        }
        final Iterable<AxisAlignedBB> bbs = collisionHandler.getSelectedBoundingBoxesFromPool(w, pos, null, true);
        RayTraceResult br = null;
        double lastDist = 0.0;
        for (final AxisAlignedBB bb : bbs) {
            this.boundingBox = bb;
            final RayTraceResult r = super.func_180636_a(state, w, pos, a, b);
            this.boundingBox = AEBaseBlock.field_185505_j;
            if (r != null) {
                final double xLen = a.field_72450_a - r.field_72307_f.field_72450_a;
                final double yLen = a.field_72448_b - r.field_72307_f.field_72448_b;
                final double zLen = a.field_72449_c - r.field_72307_f.field_72449_c;
                final double thisDist = xLen * xLen + yLen * yLen + zLen * zLen;
                if (br != null && lastDist <= thisDist) {
                    continue;
                }
                lastDist = thisDist;
                br = r;
            }
        }
        if (br != null) {
            return br;
        }
        return null;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return this.isInventory();
    }
    
    public int func_180641_l(final IBlockState state, final World worldIn, final BlockPos pos) {
        return 0;
    }
    
    public final boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.isFullSize();
    }
    
    public boolean rotateBlock(final World w, final BlockPos pos, final EnumFacing axis) {
        final IOrientable rotatable = this.getOrientable((IBlockAccess)w, pos);
        if (rotatable != null && rotatable.canBeRotated()) {
            if (this.hasCustomRotation()) {
                this.customRotateBlock(rotatable, axis);
                return true;
            }
            EnumFacing forward = rotatable.getForward();
            EnumFacing up = rotatable.getUp();
            for (int rs = 0; rs < 4; ++rs) {
                forward = Platform.rotateAround(forward, axis);
                up = Platform.rotateAround(up, axis);
                if (this.isValidOrientation(w, pos, forward, up)) {
                    rotatable.setOrientation(forward, up);
                    return true;
                }
            }
        }
        return super.rotateBlock(w, pos, axis);
    }
    
    public EnumFacing[] getValidRotations(final World w, final BlockPos pos) {
        return new EnumFacing[0];
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack is, final World world, final List<String> lines, final ITooltipFlag advancedItemTooltips) {
    }
    
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public final EnumFacing mapRotation(final IOrientable ori, final EnumFacing dir) {
        final EnumFacing forward = ori.getForward();
        final EnumFacing up = ori.getUp();
        if (forward == null || up == null) {
            return dir;
        }
        final int west_x = forward.func_96559_d() * up.func_82599_e() - forward.func_82599_e() * up.func_96559_d();
        final int west_y = forward.func_82599_e() * up.func_82601_c() - forward.func_82601_c() * up.func_82599_e();
        final int west_z = forward.func_82601_c() * up.func_96559_d() - forward.func_96559_d() * up.func_82601_c();
        EnumFacing west = null;
        for (final EnumFacing dx : EnumFacing.field_82609_l) {
            if (dx.func_82601_c() == west_x && dx.func_96559_d() == west_y && dx.func_82599_e() == west_z) {
                west = dx;
            }
        }
        if (west == null) {
            return dir;
        }
        if (dir == forward) {
            return EnumFacing.SOUTH;
        }
        if (dir == forward.func_176734_d()) {
            return EnumFacing.NORTH;
        }
        if (dir == up) {
            return EnumFacing.UP;
        }
        if (dir == up.func_176734_d()) {
            return EnumFacing.DOWN;
        }
        if (dir == west) {
            return EnumFacing.WEST;
        }
        if (dir == west.func_176734_d()) {
            return EnumFacing.EAST;
        }
        return null;
    }
    
    public String toString() {
        final String regName = (this.getRegistryName() != null) ? this.getRegistryName().func_110623_a() : "unregistered";
        return this.getClass().getSimpleName() + "[" + regName + "]";
    }
    
    protected String getUnlocalizedName(final ItemStack is) {
        return this.func_149739_a();
    }
    
    protected boolean hasCustomRotation() {
        return false;
    }
    
    protected void customRotateBlock(final IOrientable rotatable, final EnumFacing axis) {
    }
    
    protected IOrientable getOrientable(final IBlockAccess w, final BlockPos pos) {
        if (this instanceof IOrientableBlock) {
            final IOrientableBlock orientable = (IOrientableBlock)this;
            return orientable.getOrientable(w, pos);
        }
        return null;
    }
    
    protected boolean isValidOrientation(final World w, final BlockPos pos, final EnumFacing forward, final EnumFacing up) {
        return true;
    }
    
    protected ICustomCollision getCustomCollision(final World w, final BlockPos pos) {
        if (this instanceof ICustomCollision) {
            return (ICustomCollision)this;
        }
        return null;
    }
    
    protected IProperty[] getAEStates() {
        return new IProperty[0];
    }
    
    protected boolean isOpaque() {
        return this.isOpaque;
    }
    
    protected boolean setOpaque(final boolean isOpaque) {
        return this.isOpaque = isOpaque;
    }
    
    protected boolean hasSubtypes() {
        return this.hasSubtypes;
    }
    
    protected void setHasSubtypes(final boolean hasSubtypes) {
        this.hasSubtypes = hasSubtypes;
    }
    
    protected boolean isFullSize() {
        return this.isFullSize;
    }
    
    protected boolean setFullSize(final boolean isFullSize) {
        return this.isFullSize = isFullSize;
    }
    
    protected boolean isInventory() {
        return this.isInventory;
    }
    
    protected void setInventory(final boolean isInventory) {
        this.isInventory = isInventory;
    }
}
