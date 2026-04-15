// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import forestry.core.config.Config;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.IGrowable;
import net.minecraft.block.BlockLog;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockHumus extends Block implements IItemModelRegister
{
    private static final int degradeDelimiter;
    public static final PropertyInteger DEGRADE;
    
    public BlockHumus() {
        super(Material.field_151578_c);
        this.func_149675_a(true);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockHumus.DEGRADE, (Comparable)0));
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockHumus.DEGRADE);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockHumus.DEGRADE, (Comparable)meta);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockHumus.DEGRADE });
    }
    
    public int func_180651_a(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockHumus.DEGRADE);
    }
    
    public int func_149738_a(final World world) {
        return 500;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)new ItemStack(Blocks.field_150346_d));
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (world.field_72995_K || world.field_73012_v.nextInt(140) != 0) {
            return;
        }
        if (isEnrooted(world, pos)) {
            degradeSoil(world, pos);
        }
    }
    
    private static boolean isEnrooted(final World world, final BlockPos pos) {
        for (int i = -1; i < 2; ++i) {
            for (int j = -1; j < 2; ++j) {
                if (i != 0 || j != 0) {
                    final BlockPos blockPos = pos.func_177982_a(i, 1, j);
                    final IBlockState state = world.func_180495_p(blockPos);
                    final Block block = state.func_177230_c();
                    if (block instanceof BlockLog || block instanceof IGrowable) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    private static void degradeSoil(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        int degrade = (int)blockState.func_177229_b((IProperty)BlockHumus.DEGRADE);
        if (++degrade >= BlockHumus.degradeDelimiter) {
            world.func_180501_a(pos, Blocks.field_150354_m.func_176223_P(), 2);
        }
        else {
            world.func_180501_a(pos, blockState.func_177226_a((IProperty)BlockHumus.DEGRADE, (Comparable)degrade), 2);
        }
        world.func_175704_b(pos, pos);
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        final EnumPlantType plantType = plantable.getPlantType(world, pos);
        return plantType == EnumPlantType.Crop || plantType == EnumPlantType.Plains;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < BlockHumus.degradeDelimiter; ++i) {
            manager.registerItemModel(item, i, "soil/humus");
        }
    }
    
    static {
        degradeDelimiter = Config.humusDegradeDelimiter;
        DEGRADE = PropertyInteger.func_177719_a("degrade", 0, BlockHumus.degradeDelimiter);
    }
}
