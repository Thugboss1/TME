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
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidCore;

public class BlockFluidCrudeOil extends BlockFluidCore
{
    public static final int LEVELS = 6;
    public static final Material materialFluidCrudeOil;
    private static boolean effect;
    
    public BlockFluidCrudeOil(final Fluid fluid) {
        super(fluid, BlockFluidCrudeOil.materialFluidCrudeOil, "thermalfoundation", "crude_oil");
        this.setQuantaPerBlock(6);
        this.setTickRate(10);
        this.func_149711_c(100.0f);
        this.func_149713_g(7);
        this.setParticleColor(0.2f, 0.2f, 0.2f);
    }
    
    public static void config() {
        final String category = "Fluid.CrudeOil";
        final String comment = "If TRUE, Crude Oil will be flammable.";
        BlockFluidCrudeOil.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Flammable", category, BlockFluidCrudeOil.effect, comment);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return BlockFluidCrudeOil.effect ? 300 : 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 25;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return BlockFluidCrudeOil.effect;
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing face) {
        return BlockFluidCrudeOil.effect;
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_crude_oil");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        return true;
    }
    
    static {
        materialFluidCrudeOil = (Material)new MaterialLiquid(MapColor.field_151646_E);
        BlockFluidCrudeOil.effect = true;
    }
}
