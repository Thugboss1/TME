// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.blocks;

import java.util.LinkedHashMap;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Maps;
import net.minecraft.block.properties.IProperty;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ForestryStateMapper;

@SideOnly(Side.CLIENT)
public class PlanterStateMapper extends ForestryStateMapper
{
    public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
        for (final EnumFacing facing : EnumFacing.values()) {
            if (facing != EnumFacing.DOWN) {
                if (facing != EnumFacing.UP) {
                    for (final boolean manual : new boolean[] { false, true }) {
                        final IBlockState state = block.func_176223_P().func_177226_a((IProperty)BlockBase.FACING, (Comparable)facing).func_177226_a((IProperty)BlockPlanter.MANUAL, (Comparable)manual);
                        final LinkedHashMap<IProperty<?>, Comparable<?>> properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
                        properties.remove(BlockPlanter.MANUAL);
                        final ResourceLocation blockLocation = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
                        final String s = String.format("%s:%s", blockLocation.func_110624_b(), blockLocation.func_110623_a());
                        this.mapStateModelLocations.put(state, new ModelResourceLocation(s, this.getPropertyString(properties)));
                    }
                }
            }
        }
        return this.mapStateModelLocations;
    }
}
