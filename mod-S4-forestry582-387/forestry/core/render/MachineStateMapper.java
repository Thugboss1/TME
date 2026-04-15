// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import java.util.LinkedHashMap;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Maps;
import net.minecraft.block.properties.IProperty;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.IMachinePropertiesTesr;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.IStringSerializable;
import forestry.core.blocks.IBlockType;

@SideOnly(Side.CLIENT)
public class MachineStateMapper<T extends Enum<T> & IBlockType & IStringSerializable> extends ForestryStateMapper
{
    private final T type;
    @Nullable
    private final String directory;
    
    public MachineStateMapper(final T type) {
        this(type, null);
    }
    
    public MachineStateMapper(final T type, @Nullable final String directory) {
        this.type = type;
        this.directory = directory;
    }
    
    public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
        if (!(this.type.getMachineProperties() instanceof IMachinePropertiesTesr)) {
            for (final EnumFacing facing : EnumFacing.values()) {
                if (facing != EnumFacing.DOWN) {
                    if (facing != EnumFacing.UP) {
                        final IBlockState state = block.func_176223_P().func_177226_a((IProperty)BlockBase.FACING, (Comparable)facing);
                        final LinkedHashMap<IProperty<?>, Comparable<?>> linkedhashmap = Maps.newLinkedHashMap((Map)state.func_177228_b());
                        final ResourceLocation blockLocation = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
                        final String s = String.format("%s:%s", blockLocation.func_110624_b(), ((this.directory != null) ? this.directory : "") + blockLocation.func_110623_a());
                        this.mapStateModelLocations.put(state, new ModelResourceLocation(s, this.getPropertyString(linkedhashmap)));
                    }
                }
            }
        }
        return this.mapStateModelLocations;
    }
}
