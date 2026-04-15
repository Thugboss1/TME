// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import javax.annotation.Nullable;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.tiles.TileUtil;
import forestry.lepidopterology.tiles.TileCocoon;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import forestry.lepidopterology.genetics.alleles.AlleleButterflyCocoon;
import net.minecraft.block.properties.IProperty;
import forestry.lepidopterology.genetics.alleles.ButterflyAlleles;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockCocoon extends Block implements ITileEntityProvider, IStateMapperRegister, IItemModelRegister
{
    public static final AxisAlignedBB BOUNDING_BOX;
    private static final PropertyCocoon COCOON;
    
    public BlockCocoon() {
        super(MaterialCocoon.INSTANCE);
        this.func_149675_a(true);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149647_a((CreativeTabs)null);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCocoon.COCOON, (Comparable)ButterflyAlleles.cocoonDefault).func_177226_a((IProperty)AlleleButterflyCocoon.AGE, (Comparable)0));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCocoon.COCOON, (IProperty)AlleleButterflyCocoon.AGE });
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileCocoon cocoon = TileUtil.getTile(world, pos, TileCocoon.class);
        if (cocoon != null) {
            state = state.func_177226_a((IProperty)BlockCocoon.COCOON, (Comparable)cocoon.getCaterpillar().getGenome().getCocoon()).func_177226_a((IProperty)AlleleButterflyCocoon.AGE, (Comparable)cocoon.getAge());
        }
        return super.func_176221_a(state, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new CocoonStateMapper());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "cocoon_late");
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        final TileCocoon tileCocoon = TileUtil.getTile((IBlockAccess)world, pos, TileCocoon.class);
        if (tileCocoon == null) {
            return;
        }
        if (tileCocoon.func_145837_r()) {
            return;
        }
        tileCocoon.onBlockTick();
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileCocoon(false);
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (worldIn.func_175623_d(pos.func_177984_a())) {
            worldIn.func_175698_g(pos);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileCocoon tile = TileUtil.getTile((IBlockAccess)world, pos, TileCocoon.class);
        if (tile == null) {
            return ItemStack.field_190927_a;
        }
        final IButterfly caterpillar = tile.getCaterpillar();
        final int age = tile.getAge();
        final ItemStack stack = ButterflyManager.butterflyRoot.getMemberStack(caterpillar, EnumFlutterType.COCOON);
        if (!stack.func_190926_b() && stack.func_77978_p() != null) {
            stack.func_77978_p().func_74768_a("Age", age);
        }
        return stack;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return BlockCocoon.BOUNDING_BOX.func_186670_a(pos);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockCocoon.BOUNDING_BOX;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockCocoon.BOUNDING_BOX;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.3125, 0.3125, 0.3125, 0.6875, 1.0, 0.6875);
        COCOON = AlleleButterflyCocoon.COCOON;
    }
}
