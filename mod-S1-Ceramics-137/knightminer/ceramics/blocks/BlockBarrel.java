// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import knightminer.ceramics.library.Util;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import knightminer.ceramics.tileentity.TileBarrelBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import knightminer.ceramics.tileentity.TileBarrel;
import knightminer.ceramics.library.Config;
import knightminer.ceramics.tileentity.TileBarrelExtension;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.common.Optional;
import knightminer.ceramics.library.IFaucetDepthFallback;
import slimeknights.tconstruct.library.smeltery.IFaucetDepth;
import net.minecraft.block.ITileEntityProvider;

@Optional.Interface(iface = "slimeknights.tconstruct.library.smeltery.IFaucetDepth", modid = "tconstruct")
public class BlockBarrel extends BlockBarrelBase implements ITileEntityProvider, IFaucetDepth, IFaucetDepthFallback
{
    public BlockBarrel(final Material material) {
        super(material);
        this.field_149758_A = true;
        this.func_149711_c(1.25f);
        this.func_149752_b(7.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
    }
    
    public BlockBarrel() {
        this(Material.field_151576_e);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockBarrel.EXTENSION, (Comparable)Boolean.FALSE));
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        if (this.isExtension(this.func_176203_a(meta))) {
            return new TileBarrelExtension();
        }
        return new TileBarrel(1000 * Config.barrelClayCapacity);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (!this.isExtension(state)) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileBarrel) {
                ((TileBarrel)te).checkBarrelStructure();
            }
        }
        else {
            final TileEntity te = world.func_175625_s(pos.func_177977_b());
            if (te instanceof TileBarrelBase) {
                ((TileBarrelBase)te).checkBarrelStructure();
            }
        }
    }
    
    public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        TileEntity te = worldIn.func_175625_s(pos.func_177984_a());
        if (te instanceof TileBarrelExtension) {
            ((TileBarrelExtension)te).clearMaster();
        }
        te = worldIn.func_175625_s(pos);
        if (te instanceof TileBarrelExtension) {
            ((TileBarrelExtension)te).checkBarrelStructure();
        }
        worldIn.func_175713_t(pos);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = world.func_175625_s(pos);
        if (te == null || !te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side)) {
            return false;
        }
        final IFluidHandler fluidHandler = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side);
        final boolean success = FluidUtil.interactWithFluidHandler(player, hand, world, pos, side);
        if (!world.field_72995_K) {
            final FluidStack fluid = fluidHandler.getTankProperties()[0].getContents();
            if (fluid == null) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation(Util.prefix("barrel.fluid.empty"), new Object[0]), true);
            }
            else {
                player.func_146105_b((ITextComponent)new TextComponentTranslation(Util.prefix("barrel.fluid.amount"), new Object[] { fluid.amount, fluid.getLocalizedName() }), true);
            }
        }
        return success || FluidUtil.getFluidHandler(player.func_184586_b(hand)) != null;
    }
    
    public void func_176224_k(final World world, final BlockPos pos) {
        final float f = world.func_180494_b(pos).func_180626_a(pos);
        if (world.func_72959_q().func_76939_a(f, pos.func_177956_o()) >= 0.15f) {
            final TileEntity te = world.func_175625_s(pos);
            if (te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP)) {
                final IFluidHandler fluidHandler = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP);
                fluidHandler.fill(new FluidStack(FluidRegistry.WATER, 100), true);
            }
        }
    }
    
    public boolean isValidExtension(final IBlockState state) {
        return (state.func_177230_c() == Ceramics.clayBarrel && (boolean)state.func_177229_b((IProperty)BlockBarrel.EXTENSION)) || state.func_177230_c() == Ceramics.clayBarrelStainedExtension;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBarrel.EXTENSION });
    }
    
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176223_P();
        if (meta == 1) {
            state = state.func_177226_a((IProperty)BlockBarrel.EXTENSION, (Comparable)Boolean.TRUE);
        }
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        if (state.func_177229_b((IProperty)BlockBarrel.EXTENSION)) {
            return 1;
        }
        return 0;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.barrelEnabled) {
            list.add((Object)new ItemStack((Block)this, 1, 0));
            list.add((Object)new ItemStack((Block)this, 1, 1));
        }
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return !this.isExtension(state);
    }
    
    public int func_180641_l(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileBarrel) {
            return ((TileBarrel)te).comparatorStrength();
        }
        return 0;
    }
    
    public float getFlowDepth(final World world, final BlockPos pos, final IBlockState state) {
        if (this.isExtension(state)) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileBarrelExtension) {
                final BlockPos master = ((TileBarrelExtension)te).getMasterPos();
                if (master != null) {
                    return 0.9375f + pos.func_177956_o() - master.func_177956_o();
                }
            }
            return 1.0f;
        }
        return 0.9375f;
    }
}
