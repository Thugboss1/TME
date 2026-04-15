// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.block.properties.PropertyBool;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.util.math.RayTraceResult;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.model.PassthruModelBlock;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.backend.model.Box;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.multiblockstate.XUBlockStateMulti;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import java.util.HashSet;
import java.util.EnumMap;
import com.rwtema.extrautils2.backend.MultiBlockStateBuilder;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockTransferPipe extends XUBlockStatic implements IPipe
{
    public static final Map<EnumFacing, IProperty<Boolean>> SIDE_BLOCKED;
    public static MultiBlockStateBuilder<BlockTransferPipe> stateBuilder;
    EnumMap<EnumFacing, HashSet<IBlockState>> canOutputPipeStates;
    IBlockState defaultSimple;
    IBlockState allSides;
    
    public BlockTransferPipe() {
        super(Material.field_151571_B, MapColor.field_151665_m);
    }
    
    public static boolean isUnblocked(@Nonnull final IBlockState state, final EnumFacing facing) {
        return !(boolean)state.func_177229_b((IProperty)BlockTransferPipe.SIDE_BLOCKED.get(facing));
    }
    
    public static boolean shouldConnectPipe(final IBlockAccess world, final BlockPos pos, final EnumFacing facing, final IPipe pipe) {
        final BlockPos offset = pos.func_177972_a(facing);
        final IPipe otherPipe = TransferHelper.getPipe(world, offset);
        return otherPipe != null && ((pipe.canOutput(world, pos, facing, null) && otherPipe.canInput(world, offset, facing.func_176734_d())) || (pipe.canInput(world, pos, facing) && otherPipe.canOutput(world, offset, facing.func_176734_d(), null)));
    }
    
    public static boolean shouldConnectTile(final IBlockAccess world, final BlockPos pos, final EnumFacing facing, final IPipe pipe) {
        final BlockPos offset = pos.func_177972_a(facing);
        if (pipe.canOutputTile(world, pos, facing) && TransferHelper.getPipe(world, offset) == null) {
            for (final CapGetter<?> cap : CapGetter.caps) {
                if (pipe.hasCapability(world, pos, facing, cap)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean allowOverride() {
        return false;
    }
    
    public boolean isToolEffective(final String type, @Nonnull final IBlockState state) {
        return true;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player) {
        return true;
    }
    
    @Override
    public void setBlockState(final XUBlockStateCreator creator) {
        super.setBlockState(creator);
        if (!BlockTransferPipe.stateBuilder.initialized) {
            return;
        }
        final XUBlockStateMulti defaultState = BlockTransferPipe.stateBuilder.defaultState;
        this.allSides = (IBlockState)defaultState;
        this.defaultSimple = (IBlockState)defaultState;
        for (final IProperty<Boolean> propertyBool : BlockTransferPipe.SIDE_BLOCKED.values()) {
            this.allSides = this.allSides.func_177226_a((IProperty)propertyBool, (Comparable)true);
            this.defaultSimple = this.defaultSimple.func_177226_a((IProperty)propertyBool, (Comparable)false);
        }
        this.canOutputPipeStates = new EnumMap<EnumFacing, HashSet<IBlockState>>(EnumFacing.class);
        for (final EnumFacing a : EnumFacing.values()) {
            final HashSet<IBlockState> set = new HashSet<IBlockState>();
            for (final IBlockState genericPipeState : BlockTransferPipe.stateBuilder.genericPipeStates) {
                if (isUnblocked(genericPipeState, a.func_176734_d())) {
                    set.add(genericPipeState);
                }
            }
            this.canOutputPipeStates.put(a, set);
        }
    }
    
    @Override
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!ItemStackHelper.holdingWrench(playerIn)) {
            return false;
        }
        final EnumFacing facing = EnumFacing.func_176737_a(hitX - 0.5f, hitY - 0.5f, hitZ - 0.5f);
        final BlockPos offset = pos.func_177972_a(facing);
        if (!TransferHelper.isInputtingPipe((IBlockAccess)worldIn, offset, facing.func_176734_d()) && !TransferHelper.hasValidCapability((IBlockAccess)worldIn, offset, facing.func_176734_d())) {
            return false;
        }
        final IBlockState newState = state.func_177231_a((IProperty)BlockTransferPipe.SIDE_BLOCKED.get(facing));
        worldIn.func_175656_a(pos, newState);
        return true;
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBoxI(6, 6, 6, 10, 10, 10, "transfernodes/pipes");
        for (final EnumFacing facing : EnumFacing.values()) {
            if (isUnblocked(state, facing)) {
                model.addBoxI(6, 0, 6, 10, 6, 10, "transfernodes/pipes").rotateToSide(facing).tint = facing.ordinal();
            }
        }
        return model;
    }
    
    @Override
    public void registerTextures() {
        super.registerTextures();
        Textures.register("transfernodes/pipes_oneway", "transfernodes/pipes_nozzle");
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable IBlockState state) {
        if (state == null) {
            state = world.func_180495_p(pos);
        }
        final IPipe pipe = TransferHelper.getPipe(world, pos);
        if (pipe == null) {
            return super.getWorldModel(world, pos, state);
        }
        final BoxModel model = new BoxModel();
        final Box center_box = model.addBoxI(6, 6, 6, 10, 10, 10, "transfernodes/pipes");
        for (final EnumFacing facing : EnumFacing.values()) {
            if (shouldConnectPipe(world, pos, facing, pipe)) {
                final boolean value = pipe.canOutput(world, pos, facing, null);
                Box box;
                if (value) {
                    box = model.addBoxI(6, 0, 6, 10, 6, 10, "transfernodes/pipes");
                }
                else {
                    box = model.addBoxI(6, 0, 6, 10, 6, 10, "transfernodes/pipes_oneway");
                }
                box.setTint(facing.ordinal());
                box.rotateToSide(facing).setInvisible(facing, facing.func_176734_d());
                center_box.setInvisible(facing);
            }
            else if (shouldConnectTile(world, pos, facing, pipe)) {
                model.addBoxI(6, 0, 6, 10, 6, 10, "transfernodes/pipes").rotateToSide(facing).setTint(facing.ordinal()).setInvisible(facing, facing.func_176734_d());
                if (pipe.shouldTileConnectionShowNozzle(world, pos, facing)) {
                    model.addBoxI(5, 0, 5, 11, 3, 11, "transfernodes/pipes_nozzle").rotateToSide(facing).setTint(facing.ordinal());
                }
            }
        }
        return model;
    }
    
    @Override
    public boolean canInput(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        return true;
    }
    
    @Override
    public boolean canOutput(final IBlockAccess world, final BlockPos pos, final EnumFacing dir, final IBuffer buffer) {
        return isUnblocked(world.func_180495_p(pos), dir);
    }
    
    @Override
    public boolean canOutputTile(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        return isUnblocked(world.func_180495_p(pos), dir);
    }
    
    @Override
    public <T> boolean hasCapability(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final CapGetter<T> capability) {
        if (!isUnblocked(world.func_180495_p(pos), side)) {
            return false;
        }
        final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side));
        return tileEntity != null && capability.hasInterface((ICapabilityProvider)tileEntity, side.func_176734_d());
    }
    
    @Override
    public <T> T getCapability(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final CapGetter<T> capability) {
        if (!isUnblocked(world.func_180495_p(pos), side)) {
            return null;
        }
        final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side));
        if (tileEntity != null) {
            return capability.getInterface((ICapabilityProvider)tileEntity, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public PassthruModelBlock createPassthruModel(final IBlockState state, final ModelResourceLocation location) {
        return new PassthruModelBlock(this, state, location);
    }
    
    @Override
    public boolean shouldTileConnectionShowNozzle(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        return true;
    }
    
    @Override
    public boolean mayHavePriorities() {
        return false;
    }
    
    @Nonnull
    @Override
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return XU2Entries.pipe.newStack();
    }
    
    @Override
    public GrocketPipeFilter.Priority getPriority(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        return GrocketPipeFilter.Priority.NORMAL;
    }
    
    @Nonnull
    public String func_149739_a() {
        return "tile.extrautils2:pipe";
    }
    
    static {
        SIDE_BLOCKED = XUBlockStateCreator.createDirectionBooleanMap("blocked", (name, side) -> PropertyBool.func_177716_a(name));
        BlockTransferPipe.stateBuilder = new MultiBlockStateBuilder<BlockTransferPipe>(BlockTransferPipe.class, new Object[0]).addWorldProperties(BlockTransferPipe.SIDE_BLOCKED.values());
    }
}
