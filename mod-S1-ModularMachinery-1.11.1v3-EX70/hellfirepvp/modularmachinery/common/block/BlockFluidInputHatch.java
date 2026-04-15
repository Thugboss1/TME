// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import hellfirepvp.modularmachinery.common.tiles.TileFluidInputHatch;
import hellfirepvp.modularmachinery.common.util.RedstoneHelper;
import java.util.LinkedList;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import hellfirepvp.modularmachinery.common.base.Mods;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import hellfirepvp.modularmachinery.common.block.prop.FluidHatchSize;
import net.minecraft.block.properties.PropertyEnum;

public class BlockFluidInputHatch extends BlockMachineComponent implements BlockCustomName, BlockVariants
{
    private static final PropertyEnum<FluidHatchSize> BUS_TYPE;
    
    public BlockFluidInputHatch() {
        super(Material.field_151573_f);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149647_a(CommonProxy.creativeTabModularMachinery);
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (final FluidHatchSize size : FluidHatchSize.values()) {
            items.add((Object)new ItemStack((Block)this, 1, size.ordinal()));
        }
    }
    
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        final FluidHatchSize size = FluidHatchSize.values()[MathHelper.func_76125_a(stack.func_77960_j(), 0, FluidHatchSize.values().length - 1)];
        tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("tooltip.fluidhatch.tank.info", new Object[] { size.getSize() }));
        if (Mods.MEKANISM.isPresent()) {
            tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("tooltip.fluidhatch.tank.mek", new Object[0]));
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te != null && te instanceof TileFluidTank) {
                final ItemStack activeHand = playerIn.func_184586_b(hand);
                if (!activeHand.func_190926_b() && FluidUtil.getFluidHandler(activeHand) != null) {
                    final FluidTank ft = ((TileFluidTank)te).getTank();
                    final boolean canFillPrev = ft.canFill();
                    final boolean canDrainPrev = ft.canDrain();
                    ft.setCanFill(true);
                    ft.setCanDrain(true);
                    try {
                        FluidUtil.interactWithFluidHandler(playerIn, hand, (IFluidHandler)ft);
                    }
                    finally {
                        ft.setCanFill(canFillPrev);
                        ft.setCanDrain(canDrainPrev);
                    }
                    return true;
                }
                playerIn.openGui((Object)"modularmachinery", CommonProxy.GuiType.TANK_INVENTORY.ordinal(), worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockFluidInputHatch.BUS_TYPE, (Comparable)FluidHatchSize.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((FluidHatchSize)state.func_177229_b((IProperty)BlockFluidInputHatch.BUS_TYPE)).ordinal();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFluidInputHatch.BUS_TYPE });
    }
    
    @Override
    public Iterable<IBlockState> getValidStates() {
        final List<IBlockState> ret = new LinkedList<IBlockState>();
        for (final FluidHatchSize type : FluidHatchSize.values()) {
            ret.add(this.func_176223_P().func_177226_a((IProperty)BlockFluidInputHatch.BUS_TYPE, (Comparable)type));
        }
        return ret;
    }
    
    @Override
    public String getBlockStateName(final IBlockState state) {
        return ((FluidHatchSize)state.func_177229_b((IProperty)BlockFluidInputHatch.BUS_TYPE)).func_176610_l();
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return RedstoneHelper.getRedstoneLevel(worldIn.func_175625_s(pos));
    }
    
    @Override
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    @Override
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileFluidInputHatch((FluidHatchSize)state.func_177229_b((IProperty)BlockFluidInputHatch.BUS_TYPE));
    }
    
    @Nullable
    @Override
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return null;
    }
    
    @Override
    public String getIdentifierForMeta(final int meta) {
        return ((FluidHatchSize)this.func_176203_a(meta).func_177229_b((IProperty)BlockFluidInputHatch.BUS_TYPE)).func_176610_l();
    }
    
    static {
        BUS_TYPE = PropertyEnum.func_177709_a("size", (Class)FluidHatchSize.class);
    }
}
