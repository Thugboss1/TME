// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import net.minecraft.util.Rotation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import hellfirepvp.modularmachinery.common.util.IOInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;

public class BlockController extends BlockMachineComponent
{
    public static PropertyEnum<EnumFacing> FACING;
    
    public BlockController() {
        super(Material.field_151573_f);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149647_a(CommonProxy.creativeTabModularMachinery);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockController.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te != null && te instanceof TileMachineController) {
            final IOInventory inv = ((TileMachineController)te).getInventory();
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack stack = inv.getStackInSlot(i);
                if (!stack.func_190926_b()) {
                    func_180635_a(worldIn, pos, stack);
                    inv.setStackInSlot(i, ItemStack.field_190927_a);
                }
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te != null && te instanceof TileMachineController) {
                playerIn.openGui((Object)"modularmachinery", CommonProxy.GuiType.CONTROLLER.ordinal(), worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        return true;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockController.FACING)).func_176736_b();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockController.FACING });
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TileMachineController) {
            final TileMachineController ctrl = (TileMachineController)te;
            return ctrl.getCraftingStatus().isCrafting() ? 15 : ((ctrl.getFoundMachine() != null) ? 1 : 0);
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockController.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockController.FACING)));
    }
    
    @Override
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean func_149716_u() {
        return true;
    }
    
    @Nullable
    @Override
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileMachineController();
    }
    
    @Nullable
    @Override
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileMachineController();
    }
    
    static {
        BlockController.FACING = (PropertyEnum<EnumFacing>)PropertyEnum.func_177706_a("facing", (Class)EnumFacing.class, (Enum[])EnumFacing.field_176754_o);
    }
}
