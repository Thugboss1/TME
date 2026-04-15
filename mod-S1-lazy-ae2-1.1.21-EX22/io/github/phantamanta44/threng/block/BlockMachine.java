// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.block;

import io.github.phantamanta44.threng.tile.TileEnergizer;
import io.github.phantamanta44.threng.tile.TileLevelMaintainer;
import io.github.phantamanta44.threng.tile.TileFastCraftingBus;
import io.github.phantamanta44.threng.tile.TileEtcher;
import io.github.phantamanta44.threng.tile.TileCentrifuge;
import io.github.phantamanta44.threng.inventory.ThrEngGuis;
import io.github.phantamanta44.threng.tile.TileAggregator;
import net.minecraft.block.Block;
import io.github.phantamanta44.libnine.tile.L9TileEntity;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import io.github.phantamanta44.libnine.util.world.WorldUtils;
import java.util.Collection;
import java.util.ArrayList;
import io.github.phantamanta44.threng.tile.base.IDroppableInventory;
import javax.annotation.Nullable;
import io.github.phantamanta44.threng.tile.base.TileMachine;
import io.github.phantamanta44.libnine.gui.GuiIdentity;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import io.github.phantamanta44.threng.ThrEng;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.base.TileAENetworked;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import io.github.phantamanta44.threng.tile.base.IDirectionable;
import io.github.phantamanta44.threng.tile.base.IActivable;
import java.util.Objects;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import io.github.phantamanta44.threng.item.block.ItemBlockMachine;
import io.github.phantamanta44.libnine.item.L9ItemBlock;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import io.github.phantamanta44.libnine.block.L9BlockStated;

public class BlockMachine extends L9BlockStated
{
    public static final PropertyEnum<Type> TYPE;
    
    public BlockMachine() {
        super("machine", Material.field_151573_f);
        this.func_149711_c(6.0f);
        this.setTileFactory((w, m) -> Type.fromMeta(m).createTile());
    }
    
    protected L9ItemBlock initItemBlock() {
        return (L9ItemBlock)new ItemBlockMachine(this);
    }
    
    protected void accrueProperties(final Accrue<IProperty<?>> props) {
        props.accept((Object)BlockMachine.TYPE);
    }
    
    protected void accrueVolatileProperties(final Accrue<IProperty<?>> props) {
        props.acceptAll((Object[])new IProperty[] { (IProperty)ThrEngProps.ACTIVE, ThrEngProps.ROTATION });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = Objects.requireNonNull(world.func_175625_s(pos));
        return state.func_177226_a((IProperty)ThrEngProps.ACTIVE, (Comparable)((IActivable)tile).isActive()).func_177226_a((IProperty)ThrEngProps.ROTATION, (Comparable)((IDirectionable)tile).getFrontFace());
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = Objects.requireNonNull(this.getTileEntity((IBlockAccess)world, pos));
        if (tile instanceof IDirectionable) {
            ((IDirectionable)tile).setFrontFace(placer.func_174811_aO().func_176734_d());
        }
        if (tile instanceof TileAENetworked && placer instanceof EntityPlayer) {
            ((TileAENetworked)tile).getProxy().setOwner((EntityPlayer)placer);
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            if (player.func_70093_af()) {
                final ItemStack held = player.func_184586_b(hand);
                if (Platform.isWrench(player, held, pos)) {
                    this.func_176226_b(world, pos, state, 0);
                    world.func_175698_g(pos);
                    return true;
                }
            }
            ThrEng.INSTANCE.getGuiHandler().openGui(player, (GuiIdentity)((Type)state.func_177229_b((IProperty)BlockMachine.TYPE)).gui, new WorldBlockPos(world, pos));
        }
        return true;
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final TileEntity tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile instanceof TileMachine) {
            final TileMachine machine = (TileMachine)tile;
            if (axis == EnumFacing.UP) {
                machine.setFrontFace(machine.getFrontFace().func_176746_e());
            }
            else if (axis == EnumFacing.DOWN) {
                machine.setFrontFace(machine.getFrontFace().func_176735_f());
            }
            else {
                final EnumFacing current = machine.getFrontFace();
                machine.setFrontFace((axis == current) ? current.func_176734_d() : axis);
            }
            return true;
        }
        return false;
    }
    
    @Nullable
    public EnumFacing[] getValidRotations(final World world, final BlockPos pos) {
        return EnumFacing.field_176754_o;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile instanceof IDroppableInventory) {
            final ArrayList<ItemStack> drops = new ArrayList<ItemStack>();
            ((IDroppableInventory)tile).collectDrops((Accrue<ItemStack>)new Accrue((Collection)drops));
            drops.forEach(stack -> WorldUtils.dropItem(world, pos, stack));
        }
        super.func_180663_b(world, pos, state);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        AGGREGATOR((Supplier<? extends L9TileEntity>)TileAggregator::new, (GuiIdentity<?, ?>)ThrEngGuis.AGGREGATOR), 
        CENTRIFUGE((Supplier<? extends L9TileEntity>)TileCentrifuge::new, (GuiIdentity<?, ?>)ThrEngGuis.CENTRIFUGE), 
        ETCHER((Supplier<? extends L9TileEntity>)TileEtcher::new, (GuiIdentity<?, ?>)ThrEngGuis.ETCHER), 
        FAST_CRAFTER((Supplier<? extends L9TileEntity>)TileFastCraftingBus::new, (GuiIdentity<?, ?>)ThrEngGuis.FAST_CRAFTER), 
        LEVEL_MAINTAINER((Supplier<? extends L9TileEntity>)TileLevelMaintainer::new, (GuiIdentity<?, ?>)ThrEngGuis.LEVEL_MAINTAINER), 
        ENERGIZER((Supplier<? extends L9TileEntity>)TileEnergizer::new, (GuiIdentity<?, ?>)ThrEngGuis.ENERGIZER);
        
        public final GuiIdentity<?, ?> gui;
        private final Supplier<? extends L9TileEntity> factory;
        
        private Type(final Supplier<? extends L9TileEntity> factory, final GuiIdentity<?, ?> gui) {
            this.factory = factory;
            this.gui = gui;
        }
        
        public TileEntity createTile() {
            return (TileEntity)this.factory.get();
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        public static Type fromMeta(final int meta) {
            return values()[meta];
        }
        
        public ItemStack newStack(final int count) {
            return new ItemStack((Block)ThrEngBlocks.MACHINE, count, this.ordinal());
        }
    }
}
