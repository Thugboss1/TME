// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.replicator;

import net.bdew.lib.block.BlockTooltip$class;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.GenTraversableOnce;
import net.bdew.gendustry.misc.BlockTooltipHelper$;
import scala.Option$;
import scala.collection.immutable.List$;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.Option;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.bdew.lib.block.HasTE$class;
import net.bdew.lib.block.BaseBlockMixin;
import net.bdew.lib.block.BaseBlockMixin$class;
import scala.collection.immutable.List;
import net.bdew.gendustry.gui.BlockGuiWrenchable$class;
import net.bdew.lib.covers.BlockCoverable$class;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.bdew.lib.block.BlockKeepData$class;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import scala.runtime.BoxedUnit;
import net.minecraft.item.ItemBlock;
import net.bdew.lib.block.BlockKeepData;
import net.bdew.lib.block.BlockTooltip;
import net.bdew.gendustry.gui.BlockGuiWrenchable;
import net.bdew.lib.covers.BlockCoverable;
import net.bdew.lib.block.HasTE;
import net.bdew.gendustry.machines.BaseMachineBlock;

public final class BlockReplicator$ extends BaseMachineBlock implements HasTE<TileReplicator>, BlockCoverable, BlockGuiWrenchable, BlockTooltip, BlockKeepData
{
    public static final BlockReplicator$ MODULE$;
    private final Class<TileReplicator> TEClass;
    private int guiId;
    private final ItemBlock itemBlockInstance;
    private volatile boolean bitmap$0;
    
    static {
        new BlockReplicator$();
    }
    
    private int guiId$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.guiId = MachineReplicator$.MODULE$.guiId();
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.guiId;
        }
    }
    
    public ItemBlock itemBlockInstance() {
        return this.itemBlockInstance;
    }
    
    public void net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        this.itemBlockInstance = x$1;
    }
    
    public ItemStack getSavedBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockKeepData$class.getSavedBlock((BlockKeepData)this, world, pos, state);
    }
    
    public ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return BlockKeepData$class.getDrops((BlockKeepData)this, world, pos, state, fortune);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return BlockKeepData$class.removedByPlayer((BlockKeepData)this, state, world, pos, player, willHarvest);
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        BlockKeepData$class.harvestBlock((BlockKeepData)this, world, player, pos, state, te, stack);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockKeepData$class.getPickBlock((BlockKeepData)this, state, target, world, pos, player);
    }
    
    public void restoreTileEntity(final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        BlockKeepData$class.restoreTileEntity((BlockKeepData)this, world, pos, is, player);
    }
    
    public void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
    }
    
    public boolean tryFluidInteract(final World world, final BlockPos pos, final EntityPlayer player, final EnumFacing side) {
        return BlockGuiWrenchable$class.tryFluidInteract(this, world, pos, player, side);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return BlockGuiWrenchable$class.onBlockActivated(this, world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public List<IUnlistedProperty<?>> getUnlistedProperties() {
        return (List<IUnlistedProperty<?>>)BlockCoverable$class.getUnlistedProperties((BlockCoverable)this);
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockCoverable$class.getExtendedState((BlockCoverable)this, state, world, pos);
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return BlockCoverable$class.canRenderInLayer((BlockCoverable)this, state, layer);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return BlockCoverable$class.canProvidePower((BlockCoverable)this, state);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockCoverable$class.getWeakPower((BlockCoverable)this, blockState, blockAccess, pos, side);
    }
    
    public void coverChanged(final World w, final BlockPos pos, final EnumFacing side) {
        BlockCoverable$class.coverChanged((BlockCoverable)this, w, pos, side);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        BlockCoverable$class.breakBlock((BlockCoverable)this, world, pos, state);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return HasTE$class.createNewTileEntity((HasTE)this, world, meta);
    }
    
    public Object getTE(final World w, final BlockPos pos) {
        return HasTE$class.getTE((HasTE)this, w, pos);
    }
    
    public Option<TileReplicator> getTE(final IBlockAccess w, final BlockPos pos) {
        return (Option<TileReplicator>)HasTE$class.getTE((HasTE)this, w, pos);
    }
    
    public IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return HasTE$class.getExtendedStateFromTE((HasTE)this, state, world, pos, te);
    }
    
    public Class<TileReplicator> TEClass() {
        return this.TEClass;
    }
    
    public int guiId() {
        return this.bitmap$0 ? this.guiId : this.guiId$lzycompute();
    }
    
    public List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        List empty;
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("data")) {
            final NBTTagCompound data = stack.func_77978_p().func_74775_l("data");
            empty = (List)((List)((List)((List)List$.MODULE$.empty().$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getPowerTooltip(data, "power")), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getTankTooltip(data, "dnaTank")), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getTankTooltip(data, "proteinTank")), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getItemsTooltip(data)), List$.MODULE$.canBuildFrom());
        }
        else {
            empty = List$.MODULE$.empty();
        }
        return (List<String>)empty;
    }
    
    private BlockReplicator$() {
        super("replicator");
        HasTE$class.$init$((HasTE)(MODULE$ = this));
        BlockCoverable$class.$init$((BlockCoverable)this);
        BlockGuiWrenchable$class.$init$(this);
        BlockTooltip$class.$init$((BlockTooltip)this);
        BlockKeepData$class.$init$((BlockKeepData)this);
        this.TEClass = TileReplicator.class;
    }
}
