// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import forestry.lepidopterology.genetics.alleles.AlleleButterflyCocoon;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ForestryStateMapper;

@SideOnly(Side.CLIENT)
public class CocoonStateMapper extends ForestryStateMapper
{
    public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
        if (block instanceof BlockCocoon || block instanceof BlockSolidCocoon) {
            for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
                if (allele instanceof IAlleleButterflyCocoon) {
                    for (int age = 0; age < 3; ++age) {
                        final IAlleleButterflyCocoon cocoon = (IAlleleButterflyCocoon)allele;
                        final String resourcePath = "forestry:cocoons/cocoon_" + cocoon.getCocoonName();
                        final IBlockState state = block.func_176223_P().func_177226_a((IProperty)AlleleButterflyCocoon.COCOON, (Comparable)cocoon).func_177226_a((IProperty)AlleleButterflyCocoon.AGE, (Comparable)age);
                        final String propertyString = "age=" + age;
                        this.mapStateModelLocations.put(state, new ModelResourceLocation(resourcePath, propertyString));
                    }
                }
            }
        }
        return this.mapStateModelLocations;
    }
}
