// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.render;

import com.google.common.collect.UnmodifiableIterator;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraft.block.properties.IProperty;
import forestry.arboriculture.blocks.BlockFruitPod;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ForestryStateMapper;

@SideOnly(Side.CLIENT)
public class FruitPodStateMapper extends ForestryStateMapper
{
    public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
        if (block instanceof BlockFruitPod) {
            final BlockFruitPod blockFruitPod = (BlockFruitPod)block;
            final IAlleleFruit fruit = blockFruitPod.getFruit();
            String modID = fruit.getModID();
            if (modID == null) {
                modID = "forestry";
            }
            final String modelName = fruit.getModelName();
            final String resourcePath = modID + ":pods/" + modelName;
            for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                final String propertyString = this.getPropertyString((Map<IProperty<?>, Comparable<?>>)state.func_177228_b());
                this.mapStateModelLocations.put(state, new ModelResourceLocation(resourcePath, propertyString));
            }
        }
        return this.mapStateModelLocations;
    }
}
