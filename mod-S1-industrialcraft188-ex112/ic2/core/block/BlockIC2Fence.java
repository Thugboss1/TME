// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.block.type.IExtBlockType;
import ic2.core.block.state.IIdProvider;
import java.util.IdentityHashMap;
import net.minecraft.block.properties.PropertyBool;
import java.util.EnumMap;
import java.util.Collections;
import net.minecraft.util.math.Vec3i;
import ic2.core.util.Ic2BlockPos;
import ic2.api.item.ItemWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockFence;
import net.minecraft.tileentity.TileEntity;
import ic2.core.network.NetworkManager;
import ic2.core.block.machine.tileentity.TileEntityMagnetizer;
import ic2.core.IC2;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import ic2.core.util.Util;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import ic2.core.ref.BlockName;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import java.util.Map;

public class BlockIC2Fence extends BlockMultiID<IC2FenceType>
{
    public static final Map<EnumFacing, IProperty<Boolean>> connectProperties;
    private static final double halfThickness = 0.125;
    private static final double height = 1.5;
    private static final Map<IProperty<Boolean>, AxisAlignedBB> aabbs;
    
    public static BlockIC2Fence create() {
        return BlockMultiID.create(BlockIC2Fence.class, IC2FenceType.class, new Object[0]);
    }
    
    private BlockIC2Fence() {
        super(BlockName.fence, Material.field_151573_f);
        IBlockState defaultState = this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.typeProperty, (Comparable)this.typeProperty.getDefault());
        for (final IProperty<Boolean> property : BlockIC2Fence.connectProperties.values()) {
            defaultState = defaultState.func_177226_a((IProperty)property, (Comparable)false);
        }
        this.func_180632_j(defaultState);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final BlockName name) {
        final Item item = Item.func_150898_a((Block)this);
        if (item == null || item == Items.field_190931_a) {
            return;
        }
        final ResourceLocation loc = Util.getName(item);
        if (loc == null) {
            return;
        }
        for (final IBlockState state : this.getTypeStates()) {
            ModelLoader.setCustomModelResourceLocation(item, this.func_176201_c(state), new ModelResourceLocation(loc.toString() + "/" + ((IC2FenceType)state.func_177229_b((IProperty)this.typeProperty)).getName(), (String)null));
        }
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        final List<IProperty<?>> properties = new ArrayList<IProperty<?>>();
        properties.add((IProperty<?>)this.getTypeProperty());
        properties.addAll(BlockIC2Fence.connectProperties.values());
        return new BlockStateContainer((Block)this, (IProperty[])properties.toArray(new IProperty[0]));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        boolean isPole = true;
        boolean magnetizerConnected = false;
        IBlockState ret = state;
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final IBlockState neighborState = world.func_180495_p(pos.func_177972_a(facing));
            if (isFence(neighborState)) {
                isPole = false;
                if (magnetizerConnected) {
                    break;
                }
                ret = ret.func_177226_a((IProperty)BlockIC2Fence.connectProperties.get(facing), (Comparable)true);
            }
            else if (isPole && getMagnetizer(world, pos.func_177972_a(facing), facing, world.func_180495_p(pos.func_177972_a(facing)), false) != null) {
                magnetizerConnected = true;
                ret = ret.func_177226_a((IProperty)BlockIC2Fence.connectProperties.get(facing), (Comparable)true);
            }
        }
        if (!isPole && magnetizerConnected) {
            ret = state;
            for (final EnumFacing facing : EnumFacing.field_176754_o) {
                final IBlockState neighborState = world.func_180495_p(pos.func_177972_a(facing));
                if (isFence(neighborState)) {
                    ret = ret.func_177226_a((IProperty)BlockIC2Fence.connectProperties.get(facing), (Comparable)true);
                }
            }
        }
        return ret;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        return side.func_176740_k() == EnumFacing.Axis.Y;
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return (face.func_176740_k() != EnumFacing.Axis.Y) ? BlockFaceShape.MIDDLE_POLE : BlockFaceShape.CENTER;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity rawEntity) {
        if (!(rawEntity instanceof EntityPlayer)) {
            return;
        }
        final boolean powered = this.isPowered(world, pos, (IC2FenceType)state.func_177229_b((IProperty)this.typeProperty));
        final EntityPlayer player = (EntityPlayer)rawEntity;
        final boolean metalShoes = hasMetalShoes(player);
        final boolean descending = player.func_70093_af();
        final boolean slow = player.field_70181_x >= -0.25 || player.field_70181_x < 1.6;
        if (slow) {
            player.field_70143_R = 0.0f;
        }
        if (!powered) {
            if (descending && !slow && metalShoes) {
                final EntityPlayer entityPlayer = player;
                entityPlayer.field_70181_x *= 0.9;
            }
        }
        else if (descending) {
            if (!slow) {
                final EntityPlayer entityPlayer2 = player;
                entityPlayer2.field_70181_x *= 0.8;
            }
        }
        else {
            final EntityPlayer entityPlayer3 = player;
            entityPlayer3.field_70181_x += 0.075;
            if (player.field_70181_x > 0.0) {
                final EntityPlayer entityPlayer4 = player;
                entityPlayer4.field_70181_x *= 1.03;
            }
            final double maxSpeed = IC2.keyboard.isAltKeyDown(player) ? 0.1 : (metalShoes ? 1.5 : 0.5);
            player.field_70181_x = Math.min(player.field_70181_x, maxSpeed);
        }
        if (!world.field_72995_K) {
            final List<TileEntityMagnetizer> magnetizers = this.getMagnetizers((IBlockAccess)world, pos, false);
            for (final TileEntityMagnetizer magnetizer : magnetizers) {
                IC2.network.get(true).updateTileEntityField(magnetizer, "energy");
            }
        }
    }
    
    public void func_185477_a(IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB mask, final List<AxisAlignedBB> result, final Entity collidingEntity, final boolean isActualState) {
        if (!isActualState) {
            state = this.func_176221_a(state, (IBlockAccess)world, pos);
        }
        func_185492_a(pos, mask, (List)result, (AxisAlignedBB)BlockIC2Fence.aabbs.get(null));
        for (final IProperty<Boolean> property : BlockIC2Fence.connectProperties.values()) {
            if (state.func_177229_b((IProperty)property)) {
                func_185492_a(pos, mask, (List)result, (AxisAlignedBB)BlockIC2Fence.aabbs.get(property));
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final AxisAlignedBB ret = BlockIC2Fence.aabbs.get(null);
        double xS = ret.field_72340_a;
        final double yS = 0.0;
        double zS = ret.field_72339_c;
        double xE = ret.field_72336_d;
        final double yE = 1.0;
        double zE = ret.field_72334_f;
        state = this.func_176221_a(state, world, pos);
        for (final IProperty<Boolean> property : BlockIC2Fence.connectProperties.values()) {
            if (state.func_177229_b((IProperty)property)) {
                final AxisAlignedBB aabb = BlockIC2Fence.aabbs.get(property);
                xS = Math.min(xS, aabb.field_72340_a);
                zS = Math.min(zS, aabb.field_72339_c);
                xE = Math.max(xE, aabb.field_72336_d);
                zE = Math.max(zE, aabb.field_72334_f);
            }
        }
        return new AxisAlignedBB(xS, 0.0, zS, xE, 1.0, zE);
    }
    
    private static boolean isFence(final IBlockState state) {
        return state.func_177230_c() instanceof BlockIC2Fence || state.func_177230_c() instanceof BlockFence;
    }
    
    private static TileEntityMagnetizer getMagnetizer(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final IBlockState state, final boolean checkPower) {
        if (state.func_177230_c() != BlockName.te.getInstance()) {
            return null;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityMagnetizer) {
            final TileEntityMagnetizer ret = (TileEntityMagnetizer)te;
            if (side != null && !side.func_176734_d().equals((Object)ret.getFacing())) {
                return null;
            }
            if (!checkPower || ret.canBoost()) {
                return ret;
            }
        }
        return null;
    }
    
    public static boolean hasMetalShoes(final EntityPlayer player) {
        final ItemStack shoes = (ItemStack)player.field_71071_by.field_70460_b.get(0);
        if (shoes != null) {
            final Item item = shoes.func_77973_b();
            if (item == Items.field_151167_ab || item == Items.field_151151_aj || item == Items.field_151029_X || ItemWrapper.isMetalArmor(shoes, player)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isPowered(final World world, final BlockPos start, final IC2FenceType type) {
        if (!type.canBoost) {
            return false;
        }
        final List<TileEntityMagnetizer> magnetizers = this.getMagnetizers((IBlockAccess)world, start, true);
        if (magnetizers.isEmpty()) {
            return false;
        }
        final double multiplier = 1.0 / magnetizers.size();
        for (final TileEntityMagnetizer magnetizer : magnetizers) {
            magnetizer.boost(multiplier);
        }
        return true;
    }
    
    private List<TileEntityMagnetizer> getMagnetizers(final IBlockAccess world, final BlockPos start, final boolean checkPower) {
        final int maxRange = 20;
        final List<TileEntityMagnetizer> ret = new ArrayList<TileEntityMagnetizer>();
        final Ic2BlockPos center = new Ic2BlockPos((Vec3i)start);
        final Ic2BlockPos tmp = new Ic2BlockPos();
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final Ic2BlockPos nPos = tmp.set((Vec3i)center).move(facing);
            final IBlockState state = nPos.getBlockState(world);
            if (isFence(state)) {
                return Collections.emptyList();
            }
            final TileEntityMagnetizer te;
            if ((te = getMagnetizer(world, nPos, facing, state, checkPower)) != null) {
                ret.add(te);
            }
        }
        if (!ret.isEmpty()) {
            return ret;
        }
        int minDir = 0;
        int maxDir = 2;
        for (int dy = 1; dy <= 20; ++dy) {
            boolean abort = false;
            int dir = minDir;
            while (dir < maxDir) {
                final int offset = dir * 2 - 1;
                center.setY(start.func_177956_o() + offset * dy);
                final IBlockState centerState = center.getBlockState(world);
                if (!(centerState.func_177230_c() instanceof BlockIC2Fence) || !((IC2FenceType)centerState.func_177229_b((IProperty)this.typeProperty)).canBoost) {
                    if (dir == 0) {
                        minDir = 1;
                    }
                    else {
                        maxDir = 1;
                    }
                    if (minDir == maxDir) {
                        abort = true;
                        break;
                    }
                    break;
                }
                else {
                    final int oldSize = ret.size();
                    for (final EnumFacing facing2 : EnumFacing.field_176754_o) {
                        final Ic2BlockPos nPos2 = tmp.set((Vec3i)center).move(facing2);
                        final IBlockState state2 = nPos2.getBlockState(world);
                        if (isFence(state2)) {
                            if (dir == 0) {
                                minDir = 1;
                            }
                            else {
                                maxDir = 1;
                            }
                            if (minDir == maxDir) {
                                abort = true;
                            }
                            while (ret.size() > oldSize) {
                                ret.remove(ret.size() - 1);
                            }
                            break;
                        }
                        final TileEntityMagnetizer te2;
                        if ((te2 = getMagnetizer(world, nPos2, facing2, state2, checkPower)) != null) {
                            abort = true;
                            ret.add(te2);
                        }
                    }
                    ++dir;
                }
            }
            if (abort) {
                break;
            }
        }
        return ret;
    }
    
    private static Map<EnumFacing, IProperty<Boolean>> getConnectProperties() {
        final Map<EnumFacing, IProperty<Boolean>> ret = new EnumMap<EnumFacing, IProperty<Boolean>>(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            ret.put(facing, (IProperty<Boolean>)PropertyBool.func_177716_a(facing.func_176610_l()));
        }
        return ret;
    }
    
    private static Map<IProperty<Boolean>, AxisAlignedBB> getAabbs() {
        final Map<IProperty<Boolean>, AxisAlignedBB> ret = new IdentityHashMap<IProperty<Boolean>, AxisAlignedBB>(BlockIC2Fence.connectProperties.size() + 1);
        final double spaceL = 0.375;
        final double spaceR = 0.625;
        ret.put(null, new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.5, 0.625));
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            double start;
            double end;
            if (facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                start = 0.0;
                end = 0.375;
            }
            else {
                start = 0.625;
                end = 1.0;
            }
            AxisAlignedBB aabb;
            if (facing.func_176740_k() == EnumFacing.Axis.X) {
                aabb = new AxisAlignedBB(start, 0.0, 0.375, end, 1.5, 0.625);
            }
            else {
                aabb = new AxisAlignedBB(0.375, 0.0, start, 0.625, 1.5, end);
            }
            ret.put(BlockIC2Fence.connectProperties.get(facing), aabb);
        }
        return ret;
    }
    
    static {
        connectProperties = getConnectProperties();
        aabbs = getAabbs();
    }
    
    public enum IC2FenceType implements IIdProvider, IExtBlockType
    {
        iron(true, 5.0f, 10.0f);
        
        public final boolean canBoost;
        private final float hardness;
        private final float explosionResistance;
        
        private IC2FenceType(final boolean canBoost, final float hardness, final float explosionResistance) {
            this.canBoost = canBoost;
            this.hardness = hardness;
            this.explosionResistance = explosionResistance;
        }
        
        @Override
        public String getName() {
            return this.name();
        }
        
        @Override
        public int getId() {
            return this.ordinal();
        }
        
        @Override
        public float getHardness() {
            return this.hardness;
        }
        
        @Override
        public float getExplosionResistance() {
            return this.explosionResistance;
        }
    }
}
