// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.init.Blocks;
import forestry.core.ModuleCore;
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

public class BlockBogEarth extends Block implements IItemModelRegister, IBlockWithMeta
{
    private static final int maturityDelimiter = 3;
    public static final PropertyInteger MATURITY;
    
    public BlockBogEarth() {
        super(Material.field_151578_c);
        this.func_149675_a(true);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBogEarth.MATURITY, (Comparable)0));
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockBogEarth.MATURITY);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBogEarth.MATURITY, (Comparable)meta);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBogEarth.MATURITY });
    }
    
    public int func_149738_a(final World world) {
        return 500;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Integer maturity = (Integer)state.func_177229_b((IProperty)BlockBogEarth.MATURITY);
        final SoilType type = SoilType.fromMaturity(maturity);
        if (type == SoilType.PEAT) {
            drops.add((Object)ModuleCore.getItems().peat.getItemStack(2));
            drops.add((Object)new ItemStack(Blocks.field_150346_d));
        }
        else {
            drops.add((Object)new ItemStack((Block)this, 1, SoilType.BOG_EARTH.ordinal()));
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (world.field_72995_K || world.field_73012_v.nextInt(13) != 0) {
            return;
        }
        final Integer maturity = (Integer)state.func_177229_b((IProperty)BlockBogEarth.MATURITY);
        final SoilType type = SoilType.fromMaturity(maturity);
        if (type == SoilType.BOG_EARTH && isMoistened(world, pos)) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BlockBogEarth.MATURITY, (Comparable)(maturity + 1)), 2);
        }
    }
    
    private static boolean isMoistened(final World world, final BlockPos pos) {
        for (final BlockPos.MutableBlockPos waterPos : BlockPos.func_177975_b(pos.func_177982_a(-2, -2, -2), pos.func_177982_a(2, 2, 2))) {
            final IBlockState blockState = world.func_180495_p((BlockPos)waterPos);
            final Block block = blockState.func_177230_c();
            if (block == Blocks.field_150355_j || block == Blocks.field_150358_i) {
                return true;
            }
        }
        return false;
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return false;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    public static SoilType getTypeFromState(final IBlockState state) {
        final Integer maturity = (Integer)state.func_177229_b((IProperty)BlockBogEarth.MATURITY);
        return SoilType.fromMaturity(maturity);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "soil/bog");
        manager.registerItemModel(item, 1, "soil/bog");
        manager.registerItemModel(item, 2, "soil/bog");
        manager.registerItemModel(item, 3, "soil/peat");
    }
    
    public String getNameFromMeta(final int meta) {
        final SoilType type = SoilType.fromMaturity(meta);
        return type.func_176610_l();
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public ItemStack get(final SoilType soilType, final int amount) {
        return new ItemStack((Block)this, amount, soilType.ordinal());
    }
    
    static {
        MATURITY = PropertyInteger.func_177719_a("maturity", 0, 3);
    }
    
    public enum SoilType implements IStringSerializable
    {
        BOG_EARTH("bog_earth"), 
        PEAT("peat");
        
        private final String name;
        
        private SoilType(final String name) {
            this.name = name;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public static SoilType fromMaturity(final int maturity) {
            if (maturity >= 3) {
                return SoilType.PEAT;
            }
            return SoilType.BOG_EARTH;
        }
    }
}
