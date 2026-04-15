// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidCore;

public class BlockFluidRedstone extends BlockFluidCore
{
    public static final int LEVELS = 8;
    public static final Material materialFluidRedstone;
    private static boolean effect;
    
    public BlockFluidRedstone(final Fluid fluid) {
        super(fluid, BlockFluidRedstone.materialFluidRedstone, "thermalfoundation", "redstone");
        this.setQuantaPerBlock(8);
        this.setTickRate(5);
        this.func_149711_c(100.0f);
        this.func_149713_g(2);
        this.setParticleColor(0.4f, 0.0f, 0.0f);
    }
    
    public static void config() {
        final String category = "Fluid.Redstone";
        final String comment = "If TRUE, Fluid Redstone will emit a signal proportional to its fluid level.";
        BlockFluidRedstone.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, BlockFluidRedstone.effect, comment);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return BlockFluidRedstone.effect;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockFluidRedstone.effect ? (this.func_176201_c(blockState) * 2 + 1) : 0;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return TFFluids.fluidRedstone.getLuminosity();
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_redstone");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        return true;
    }
    
    static {
        materialFluidRedstone = (Material)new MaterialLiquid(MapColor.field_151645_D);
        BlockFluidRedstone.effect = true;
    }
}
