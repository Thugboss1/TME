// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.render;

import java.util.LinkedHashMap;
import java.util.Iterator;
import com.google.common.collect.Maps;
import net.minecraft.block.properties.IProperty;
import forestry.arboriculture.blocks.BlockSapling;
import forestry.api.arboriculture.IAlleleTreeSpecies;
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
public class SaplingStateMapper extends ForestryStateMapper
{
    public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleTreeSpecies) {
                final IAlleleTreeSpecies tree = (IAlleleTreeSpecies)allele;
                final IBlockState state = block.func_176223_P().func_177226_a((IProperty)BlockSapling.TREE, (Comparable)tree);
                final LinkedHashMap<IProperty<?>, Comparable<?>> linkedhashmap = Maps.newLinkedHashMap((Map)state.func_177228_b());
                final String modID = tree.getModID();
                final String s = String.format("%s:%s", modID, "germlings");
                this.mapStateModelLocations.put(state, new ModelResourceLocation(s, this.getPropertyString(linkedhashmap)));
            }
        }
        return this.mapStateModelLocations;
    }
}
