// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import mekanism.common.tile.transmitter.TileEntityThermodynamicConductor;
import mekanism.common.tile.transmitter.TileEntityRestrictiveTransporter;
import mekanism.common.tile.transmitter.TileEntityDiversionTransporter;
import mekanism.common.tile.transmitter.TileEntityLogisticalTransporter;
import mekanism.common.tile.transmitter.TileEntityPressurizedTube;
import mekanism.common.tile.transmitter.TileEntityMechanicalPipe;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.entity.EntityLivingBase;
import mekanism.common.tier.BaseTier;
import net.minecraft.util.NonNullList;
import mekanism.client.render.particle.MekanismParticleHelper;
import net.minecraft.client.particle.ParticleManager;
import mekanism.common.base.ITierItem;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.MekanismBlocks;
import mekanism.api.IMekWrench;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import mekanism.common.integration.wrenches.Wrenches;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import mekanism.common.util.MultipartUtils;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.util.List;
import java.util.Collections;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.IExtendedBlockState;
import mekanism.common.block.property.PropertyConnection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.integration.multipart.MultipartMekanism;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.ITileEntityProvider;

public class BlockTransmitter extends BlockTileDrops implements ITileEntityProvider
{
    public static AxisAlignedBB[] smallSides;
    public static AxisAlignedBB[] largeSides;
    public static AxisAlignedBB smallDefault;
    public static AxisAlignedBB largeDefault;
    
    public BlockTransmitter() {
        super(Material.field_76233_E);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        this.func_149711_c(1.0f);
        this.func_149752_b(10.0f);
    }
    
    private static AxisAlignedBB getDefaultForTile(final TileEntitySidedPipe tile) {
        if (tile == null || tile.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) {
            return BlockTransmitter.smallDefault;
        }
        return BlockTransmitter.largeDefault;
    }
    
    private static void setDefaultForTile(final TileEntitySidedPipe tile, final AxisAlignedBB box) {
        if (tile == null) {
            return;
        }
        if (box == null) {
            throw new IllegalStateException("box should not be null");
        }
        if (tile.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) {
            BlockTransmitter.smallDefault = box;
        }
        else {
            BlockTransmitter.largeDefault = box;
        }
    }
    
    private static TileEntitySidedPipe getTileEntitySidedPipe(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = MekanismUtils.getTileEntitySafe(world, pos);
        TileEntitySidedPipe sidedPipe = null;
        if (tileEntity instanceof TileEntitySidedPipe) {
            sidedPipe = (TileEntitySidedPipe)tileEntity;
        }
        else if (Mekanism.hooks.MCMPLoaded) {
            final TileEntity childEntity = MultipartMekanism.unwrapTileEntity(world);
            if (childEntity instanceof TileEntitySidedPipe) {
                sidedPipe = (TileEntitySidedPipe)childEntity;
            }
        }
        return sidedPipe;
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe(worldIn, pos);
        if (tile != null) {
            state = state.func_177226_a((IProperty)BlockStateTransmitter.tierProperty, (Comparable)tile.getBaseTier());
        }
        return state;
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        final BlockStateTransmitter.TransmitterType type = BlockStateTransmitter.TransmitterType.get(meta);
        return this.func_176223_P().func_177226_a((IProperty)BlockStateTransmitter.typeProperty, (Comparable)type);
    }
    
    public int func_176201_c(final IBlockState state) {
        final BlockStateTransmitter.TransmitterType type = (BlockStateTransmitter.TransmitterType)state.func_177229_b((IProperty)BlockStateTransmitter.typeProperty);
        return type.ordinal();
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateTransmitter(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public IBlockState getExtendedState(@Nonnull final IBlockState state, final IBlockAccess w, final BlockPos pos) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe(w, pos);
        if (tile != null) {
            return tile.getExtendedState(state);
        }
        final TileEntitySidedPipe.ConnectionType[] typeArray = { TileEntitySidedPipe.ConnectionType.NORMAL, TileEntitySidedPipe.ConnectionType.NORMAL, TileEntitySidedPipe.ConnectionType.NORMAL, TileEntitySidedPipe.ConnectionType.NORMAL, TileEntitySidedPipe.ConnectionType.NORMAL, TileEntitySidedPipe.ConnectionType.NORMAL };
        final PropertyConnection connectionProp = new PropertyConnection((byte)0, (byte)0, typeArray, true);
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)OBJModel.OBJProperty.INSTANCE, (Object)new OBJModel.OBJState((List)Collections.emptyList(), true)).withProperty((IUnlistedProperty)PropertyConnection.INSTANCE, (Object)connectionProp);
    }
    
    @Nonnull
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe(world, pos);
        if (tile != null && tile.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) {
            return BlockTransmitter.smallSides[6];
        }
        return BlockTransmitter.largeSides[6];
    }
    
    @Deprecated
    public void func_185477_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean b) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe((IBlockAccess)world, pos);
        if (tile != null) {
            final List<AxisAlignedBB> boxes = tile.getCollisionBoxes(entityBox.func_72317_d((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p())));
            for (final AxisAlignedBB box : boxes) {
                collidingBoxes.add(box.func_186670_a(pos));
            }
        }
    }
    
    @Nonnull
    @Deprecated
    public AxisAlignedBB func_180640_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos) {
        return getDefaultForTile(getTileEntitySidedPipe((IBlockAccess)world, pos)).func_186670_a(pos);
    }
    
    @Deprecated
    public RayTraceResult func_180636_a(final IBlockState blockState, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final Vec3d start, @Nonnull final Vec3d end) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe((IBlockAccess)world, pos);
        if (tile == null) {
            return null;
        }
        final List<AxisAlignedBB> boxes = tile.getCollisionBoxes();
        final MultipartUtils.AdvancedRayTraceResult result = MultipartUtils.collisionRayTrace(pos, start, end, boxes);
        if (result != null && result.valid()) {
            setDefaultForTile(tile, result.bounds);
        }
        return (result != null) ? result.hit : null;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b()) {
            return false;
        }
        final IMekWrench wrenchHandler = Wrenches.getHandler(stack);
        if (wrenchHandler != null) {
            final RayTraceResult raytrace = new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), facing, pos);
            if (wrenchHandler.canUseWrench(player, hand, stack, raytrace) && player.func_70093_af()) {
                if (!world.field_72995_K) {
                    MekanismUtils.dismantleBlock(this, state, world, pos);
                }
                return true;
            }
        }
        return false;
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        ItemStack itemStack = ItemStack.field_190927_a;
        final TileEntitySidedPipe tileEntity = getTileEntitySidedPipe(world, pos);
        if (tileEntity != null) {
            itemStack = new ItemStack(MekanismBlocks.Transmitter, 1, tileEntity.getTransmitterType().ordinal());
            if (!itemStack.func_77942_o()) {
                itemStack.func_77982_d(new NBTTagCompound());
            }
            final ITierItem tierItem = (ITierItem)itemStack.func_77973_b();
            tierItem.setBaseTier(itemStack, tileEntity.getBaseTier());
        }
        return itemStack;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        if (!target.field_72313_a.equals((Object)RayTraceResult.Type.BLOCK)) {
            return super.addHitEffects(state, world, target, manager);
        }
        return MekanismParticleHelper.addBlockHitEffects(world, target.func_178782_a(), target.field_178784_b, manager) || super.addHitEffects(state, world, target, manager);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateTransmitter.TransmitterType type : BlockStateTransmitter.TransmitterType.values()) {
            if (type.hasTiers()) {
                for (final BaseTier tier : BaseTier.values()) {
                    if (tier.isObtainable()) {
                        list.add((Object)MekanismUtils.getTransmitter(type, tier, 1));
                    }
                }
            }
            else {
                list.add((Object)MekanismUtils.getTransmitter(type, BaseTier.BASIC, 1));
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe((IBlockAccess)world, pos);
        if (tile != null) {
            tile.onAdded();
        }
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos neighbor) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe((IBlockAccess)world, pos);
        if (tile != null) {
            final EnumFacing side = EnumFacing.func_176737_a((float)(neighbor.func_177958_n() - pos.func_177958_n()), (float)(neighbor.func_177956_o() - pos.func_177956_o()), (float)(neighbor.func_177952_p() - pos.func_177952_p()));
            tile.onNeighborBlockChange(side);
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileEntitySidedPipe tile = getTileEntitySidedPipe(world, pos);
        if (tile != null) {
            final EnumFacing side = EnumFacing.func_176737_a((float)(neighbor.func_177958_n() - pos.func_177958_n()), (float)(neighbor.func_177956_o() - pos.func_177956_o()), (float)(neighbor.func_177952_p() - pos.func_177952_p()));
            tile.onNeighborTileChange(side);
        }
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        final BlockStateTransmitter.TransmitterType type = (BlockStateTransmitter.TransmitterType)state.func_177229_b((IProperty)BlockStateTransmitter.typeProperty);
        return (layer == BlockRenderLayer.TRANSLUCENT && (type == BlockStateTransmitter.TransmitterType.LOGISTICAL_TRANSPORTER || type == BlockStateTransmitter.TransmitterType.DIVERSION_TRANSPORTER)) || layer == BlockRenderLayer.CUTOUT;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Deprecated
    public boolean func_149637_q(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        final BlockStateTransmitter.TransmitterType type = BlockStateTransmitter.TransmitterType.get(meta);
        switch (type) {
            case UNIVERSAL_CABLE: {
                return new TileEntityUniversalCable();
            }
            case MECHANICAL_PIPE: {
                return new TileEntityMechanicalPipe();
            }
            case PRESSURIZED_TUBE: {
                return new TileEntityPressurizedTube();
            }
            case LOGISTICAL_TRANSPORTER: {
                return new TileEntityLogisticalTransporter();
            }
            case DIVERSION_TRANSPORTER: {
                return new TileEntityDiversionTransporter();
            }
            case RESTRICTIVE_TRANSPORTER: {
                return new TileEntityRestrictiveTransporter();
            }
            case THERMODYNAMIC_CONDUCTOR: {
                return new TileEntityThermodynamicConductor();
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        BlockTransmitter.smallSides = new AxisAlignedBB[7];
        BlockTransmitter.largeSides = new AxisAlignedBB[7];
        BlockTransmitter.smallSides[0] = new AxisAlignedBB(0.3, 0.0, 0.3, 0.7, 0.3, 0.7);
        BlockTransmitter.smallSides[1] = new AxisAlignedBB(0.3, 0.7, 0.3, 0.7, 1.0, 0.7);
        BlockTransmitter.smallSides[2] = new AxisAlignedBB(0.3, 0.3, 0.0, 0.7, 0.7, 0.3);
        BlockTransmitter.smallSides[3] = new AxisAlignedBB(0.3, 0.3, 0.7, 0.7, 0.7, 1.0);
        BlockTransmitter.smallSides[4] = new AxisAlignedBB(0.0, 0.3, 0.3, 0.3, 0.7, 0.7);
        BlockTransmitter.smallSides[5] = new AxisAlignedBB(0.7, 0.3, 0.3, 1.0, 0.7, 0.7);
        BlockTransmitter.smallSides[6] = new AxisAlignedBB(0.3, 0.3, 0.3, 0.7, 0.7, 0.7);
        BlockTransmitter.largeSides[0] = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.25, 0.75);
        BlockTransmitter.largeSides[1] = new AxisAlignedBB(0.25, 0.75, 0.25, 0.75, 1.0, 0.75);
        BlockTransmitter.largeSides[2] = new AxisAlignedBB(0.25, 0.25, 0.0, 0.75, 0.75, 0.25);
        BlockTransmitter.largeSides[3] = new AxisAlignedBB(0.25, 0.25, 0.75, 0.75, 0.75, 1.0);
        BlockTransmitter.largeSides[4] = new AxisAlignedBB(0.0, 0.25, 0.25, 0.25, 0.75, 0.75);
        BlockTransmitter.largeSides[5] = new AxisAlignedBB(0.75, 0.25, 0.25, 1.0, 0.75, 0.75);
        BlockTransmitter.largeSides[6] = new AxisAlignedBB(0.25, 0.25, 0.25, 0.75, 0.75, 0.75);
        BlockTransmitter.smallDefault = BlockTransmitter.smallSides[6];
        BlockTransmitter.largeDefault = BlockTransmitter.largeSides[6];
    }
}
