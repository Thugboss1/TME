// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraftforge.fluids.FluidStack;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.util.Constants;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockLifeEssence extends BlockFluidClassic
{
    private static final Fluid LIFE_ESSENCE;
    
    public BlockLifeEssence() {
        super(BlockLifeEssence.LIFE_ESSENCE, Material.field_151586_h);
        this.func_149663_c("bloodmagic.fluid.lifeEssence");
        getLifeEssence().setBlock((Block)this);
    }
    
    public boolean canDisplace(final IBlockAccess world, final BlockPos blockPos) {
        return !world.func_180495_p(blockPos).func_177230_c().func_149688_o(world.func_180495_p(blockPos)).func_76224_d() && super.canDisplace(world, blockPos);
    }
    
    public boolean displaceIfPossible(final World world, final BlockPos blockPos) {
        return !world.func_180495_p(blockPos).func_177230_c().func_149688_o(world.func_180495_p(blockPos)).func_76224_d() && super.displaceIfPossible(world, blockPos);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public static Fluid getLifeEssence() {
        return BlockLifeEssence.LIFE_ESSENCE;
    }
    
    static {
        LIFE_ESSENCE = new FluidLifeEssence();
    }
    
    public static class FluidLifeEssence extends Fluid
    {
        public FluidLifeEssence() {
            super("lifeEssence", new ResourceLocation(Constants.Mod.DOMAIN + "blocks/lifeEssenceStill"), new ResourceLocation(Constants.Mod.DOMAIN + "blocks/lifeEssenceFlowing"));
            this.setDensity(2000);
            this.setViscosity(2000);
        }
        
        public int getColor() {
            return Color.RED.getRGB();
        }
        
        public String getLocalizedName(final FluidStack fluidStack) {
            return TextHelper.localize("tile.bloodmagic.fluid.lifeEssence.name", new Object[0]);
        }
    }
}
