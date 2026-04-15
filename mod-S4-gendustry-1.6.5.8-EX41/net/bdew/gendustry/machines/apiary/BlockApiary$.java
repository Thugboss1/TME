// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import net.bdew.lib.block.BlockTooltip$class;
import net.minecraft.block.material.Material;
import net.bdew.gendustry.machines.MachineMaterial$;
import net.minecraft.entity.player.EntityPlayerMP;
import scala.collection.immutable.Map;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.GenTraversableOnce;
import scala.runtime.BoxesRunTime;
import scala.Option$;
import scala.collection.immutable.List$;
import net.bdew.gendustry.misc.BlockTooltipHelper$;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.block.Block;
import scala.Function1;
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
import net.bdew.lib.block.BaseBlock;

public final class BlockApiary$ extends BaseBlock implements HasTE<TileApiary>, BlockCoverable, BlockGuiWrenchable, BlockTooltip, BlockKeepData
{
    public static final BlockApiary$ MODULE$;
    private final Class<TileApiary> TEClass;
    private int guiId;
    private final ItemBlock itemBlockInstance;
    private volatile boolean bitmap$0;
    
    static {
        new BlockApiary$();
    }
    
    private int guiId$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.guiId = MachineApiary$.MODULE$.guiId();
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
    
    public Option<TileApiary> getTE(final IBlockAccess w, final BlockPos pos) {
        return (Option<TileApiary>)HasTE$class.getTE((HasTE)this, w, pos);
    }
    
    public IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return HasTE$class.getExtendedStateFromTE((HasTE)this, state, world, pos, te);
    }
    
    public Class<TileApiary> TEClass() {
        return this.TEClass;
    }
    
    public int guiId() {
        return this.bitmap$0 ? this.guiId : this.guiId$lzycompute();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final Block func_177230_c = state.func_177230_c();
        if (func_177230_c == null) {
            if (this != null) {
                return state.func_177230_c().func_149750_m(state);
            }
        }
        else if (!func_177230_c.equals(this)) {
            return state.func_177230_c().func_149750_m(state);
        }
        final Block func_177230_c2 = world.func_180495_p(pos).func_177230_c();
        if (func_177230_c2 == null) {
            if (this != null) {
                return 0;
            }
        }
        else if (!func_177230_c2.equals(this)) {
            return 0;
        }
        if (world.func_175625_s(pos) != null && this.getTE(world, pos).exists((Function1)new BlockApiary$$anonfun$getLightValue.BlockApiary$$anonfun$getLightValue$1())) {
            return 15;
        }
        return 0;
    }
    
    public List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        List empty;
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("data")) {
            final NBTTagCompound data = stack.func_77978_p().func_74775_l("data");
            final Map inv = BlockTooltipHelper$.MODULE$.getInventory(data);
            empty = (List)((List)((List)((List)List$.MODULE$.empty().$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(inv.get((Object)BoxesRunTime.boxToInteger(0)).map((Function1)new BlockApiary$$anonfun$getTooltip.BlockApiary$$anonfun$getTooltip$1())), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(inv.get((Object)BoxesRunTime.boxToInteger(1)).map((Function1)new BlockApiary$$anonfun$getTooltip.BlockApiary$$anonfun$getTooltip$2())), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getPowerTooltip(data, "power")), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable((Option)BlockTooltipHelper$.MODULE$.getItemsTooltip(data)), List$.MODULE$.canBuildFrom());
        }
        else {
            empty = List$.MODULE$.empty();
        }
        return (List<String>)empty;
    }
    
    public void restoreTileEntity(final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        BlockKeepData$class.restoreTileEntity((BlockKeepData)this, world, pos, is, player);
        if (player instanceof EntityPlayerMP) {
            ((TileApiary)this.getTE(world, pos)).owner().$colon$eq((Object)((EntityPlayerMP)player).func_146103_bH());
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    private BlockApiary$() {
        super("industrial_apiary", (Material)MachineMaterial$.MODULE$);
        HasTE$class.$init$((HasTE)(MODULE$ = this));
        BlockCoverable$class.$init$((BlockCoverable)this);
        BlockGuiWrenchable$class.$init$(this);
        BlockTooltip$class.$init$((BlockTooltip)this);
        BlockKeepData$class.$init$((BlockKeepData)this);
        this.TEClass = TileApiary.class;
        this.func_149711_c(2.0f);
    }
}
