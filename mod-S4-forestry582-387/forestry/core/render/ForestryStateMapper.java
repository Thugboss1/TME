// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;

@SideOnly(Side.CLIENT)
public abstract class ForestryStateMapper implements IStateMapper
{
    protected final Map<IBlockState, ModelResourceLocation> mapStateModelLocations;
    
    public ForestryStateMapper() {
        this.mapStateModelLocations = Maps.newLinkedHashMap();
    }
    
    public String getPropertyString(final Map<IProperty<?>, Comparable<?>> map) {
        final StringBuilder stringbuilder = new StringBuilder();
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : map.entrySet()) {
            if (stringbuilder.length() != 0) {
                stringbuilder.append(",");
            }
            final IProperty iproperty = entry.getKey();
            final Comparable comparable = entry.getValue();
            stringbuilder.append(iproperty.func_177701_a());
            stringbuilder.append("=");
            stringbuilder.append(iproperty.func_177702_a(comparable));
        }
        if (stringbuilder.length() == 0) {
            stringbuilder.append("normal");
        }
        return stringbuilder.toString();
    }
}
