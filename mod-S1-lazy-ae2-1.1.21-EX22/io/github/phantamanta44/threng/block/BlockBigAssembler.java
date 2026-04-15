// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.block;

import io.github.phantamanta44.threng.tile.TileBigAssemblerIoPort;
import io.github.phantamanta44.threng.tile.TileBigAssemblerPatternStore;
import io.github.phantamanta44.threng.tile.TileBigAssemblerPart;
import net.minecraft.block.Block;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;
import io.github.phantamanta44.libnine.util.world.WorldUtils;
import java.util.Collection;
import java.util.ArrayList;
import io.github.phantamanta44.threng.tile.base.IDroppableInventory;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockCore;
import io.github.phantamanta44.threng.tile.TileBigAssemblerCore;
import io.github.phantamanta44.libnine.gui.GuiIdentity;
import io.github.phantamanta44.threng.inventory.ThrEngGuis;
import io.github.phantamanta44.threng.ThrEng;
import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.base.TileAENetworked;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.Objects;
import io.github.phantamanta44.threng.tile.base.IActivable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import io.github.phantamanta44.threng.item.block.ItemBlockBigAssembler;
import io.github.phantamanta44.libnine.item.L9ItemBlock;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import io.github.phantamanta44.libnine.block.L9BlockStated;

public class BlockBigAssembler extends L9BlockStated
{
    public static final IProperty<Type> TYPE;
    
    public BlockBigAssembler() {
        super("big_assembler", Material.field_151573_f);
        this.func_149711_c(6.0f);
        this.setTileFactory((w, m) -> Type.getForMeta(m).createTileEntity());
    }
    
    protected void accrueProperties(final Accrue<IProperty<?>> props) {
        props.accept((Object)BlockBigAssembler.TYPE);
    }
    
    protected void accrueVolatileProperties(final Accrue<IProperty<?>> props) {
        props.accept((Object)ThrEngProps.ACTIVE);
    }
    
    protected L9ItemBlock initItemBlock() {
        return (L9ItemBlock)new ItemBlockBigAssembler(this);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177226_a((IProperty)ThrEngProps.ACTIVE, (Comparable)Objects.requireNonNull((IActivable)this.getTileEntity(world, pos)).isActive());
    }
    
    public int func_149750_m(final IBlockState state) {
        switch ((Type)state.func_177229_b((IProperty)BlockBigAssembler.TYPE)) {
            case MODULE_CPU:
            case MODULE_PATTERN: {
                return 11;
            }
            default: {
                return 0;
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = Objects.requireNonNull(this.getTileEntity((IBlockAccess)world, pos));
        if (tile instanceof TileAENetworked && placer instanceof EntityPlayer) {
            ((TileAENetworked)tile).getProxy().setOwner((EntityPlayer)placer);
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack held = player.func_184586_b(hand);
        if (Platform.isWrench(player, held, pos) && player.func_70093_af()) {
            if (!world.field_72995_K) {
                this.func_176226_b(world, pos, state, 0);
                world.func_175698_g(pos);
            }
            return true;
        }
        final IBigAssemblerUnit tile = (IBigAssemblerUnit)this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null) {
            final MultiBlockCore<IBigAssemblerUnit> core = (MultiBlockCore<IBigAssemblerUnit>)tile.getMultiBlockConnection().getCore();
            if (core != null) {
                if (((IBigAssemblerUnit)core.getUnit()).isActive()) {
                    if (!world.field_72995_K) {
                        ThrEng.INSTANCE.getGuiHandler().openGui(player, (GuiIdentity)ThrEngGuis.BIG_ASSEMBLER, ((IBigAssemblerUnit)core.getUnit()).getWorldPos());
                    }
                    return true;
                }
                if (tile instanceof TileBigAssemblerCore) {
                    if (!world.field_72995_K) {
                        ((TileBigAssemblerCore)tile).tryAssemble(player);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null) {
            ((IBigAssemblerUnit)tile).getMultiBlockConnection().disconnect();
            if (tile instanceof IDroppableInventory) {
                final ArrayList<ItemStack> drops = new ArrayList<ItemStack>();
                ((IDroppableInventory)tile).collectDrops((Accrue<ItemStack>)new Accrue((Collection)drops));
                drops.forEach(stack -> WorldUtils.dropItem(world, pos, stack));
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    static {
        TYPE = (IProperty)PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        FRAME((Supplier<TileEntity>)TileBigAssemblerPart::new), 
        VENT((Supplier<TileEntity>)TileBigAssemblerPart::new), 
        CONTROLLER((Supplier<TileEntity>)TileBigAssemblerCore::new), 
        MODULE_PATTERN((Supplier<TileEntity>)TileBigAssemblerPatternStore::new), 
        MODULE_CPU((Supplier<TileEntity>)TileBigAssemblerPart::new), 
        IO_PORT((Supplier<TileEntity>)TileBigAssemblerIoPort::new);
        
        private static final Type[] VALUES;
        private final Supplier<TileEntity> tileFactory;
        
        public static Type getForMeta(final int meta) {
            return Type.VALUES[meta];
        }
        
        private Type(final Supplier<TileEntity> tileFactory) {
            this.tileFactory = tileFactory;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        public int getMeta() {
            return this.ordinal();
        }
        
        public ItemStack newStack(final int count) {
            return new ItemStack((Block)ThrEngBlocks.BIG_ASSEMBLER, count, this.getMeta());
        }
        
        TileEntity createTileEntity() {
            return this.tileFactory.get();
        }
        
        static {
            VALUES = values();
        }
    }
}
