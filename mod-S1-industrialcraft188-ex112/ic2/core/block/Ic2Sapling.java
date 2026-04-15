// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraftforge.common.EnumPlantType;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import ic2.core.item.block.ItemBlockIC2;
import ic2.core.init.BlocksItems;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import ic2.core.ref.BlockName;
import net.minecraft.block.SoundType;
import net.minecraft.block.IGrowable;
import ic2.core.ref.IBlockModelProvider;
import net.minecraft.block.BlockBush;

public class Ic2Sapling extends BlockBush implements IBlockModelProvider, IGrowable
{
    public Ic2Sapling() {
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149663_c(BlockName.sapling.name());
        this.func_149647_a((CreativeTabs)IC2.tabIC2);
        final ResourceLocation name = IC2.getIdentifier(BlockName.sapling.name());
        BlocksItems.registerBlock(this, name);
        BlocksItems.registerItem(new ItemBlockIC2((Block)this), name);
        BlockName.sapling.setInstance(this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final BlockName name) {
        BlockBase.registerDefaultItemModel((Block)this);
    }
    
    public String func_149739_a() {
        return "ic2." + super.func_149739_a().substring(5) + ".rubber";
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        if (world.field_72995_K) {
            return;
        }
        if (!this.func_180671_f(world, pos, state)) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
            return;
        }
        if (world.func_175671_l(pos.func_177984_a()) >= 9 && random.nextInt(30) == 0) {
            this.func_176474_b(world, random, pos, state);
        }
    }
    
    public void func_176474_b(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        new WorldGenRubTree(true).grow(world, pos, rand);
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public boolean func_176473_a(final World worldIn, final BlockPos pos, final IBlockState state, final boolean isClient) {
        return true;
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return true;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Plains;
    }
}
