// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.mesh;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
{
    public final Fluid fluid;
    public final ModelResourceLocation location;
    
    public FluidStateMapper(final Fluid fluid) {
        this.fluid = fluid;
        this.location = new ModelResourceLocation(new ResourceLocation("bloodarsenal", "FluidBlock"), fluid.getName());
    }
    
    @Nonnull
    protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
        return this.location;
    }
    
    @Nonnull
    public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
        return this.location;
    }
}
