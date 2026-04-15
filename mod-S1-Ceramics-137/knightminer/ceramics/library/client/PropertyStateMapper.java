// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.client;

import java.util.LinkedHashMap;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IStringSerializable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class PropertyStateMapper extends StateMapperBase
{
    private final PropertyEnum<?> prop;
    private final IProperty<?>[] ignore;
    private boolean ignoreAll;
    private String name;
    
    public PropertyStateMapper(final String name, final PropertyEnum<?> prop, final IProperty<?>... ignore) {
        this.name = name + "_";
        this.prop = prop;
        this.ignoreAll = false;
        this.ignore = ignore;
    }
    
    public PropertyStateMapper(final String name, final PropertyEnum<?> prop, final boolean ignoreAll) {
        this.name = name + "_";
        this.prop = prop;
        this.ignoreAll = ignoreAll;
        this.ignore = (IProperty<?>[])new IProperty[0];
    }
    
    @Nonnull
    protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
        final ResourceLocation res = new ResourceLocation(state.func_177230_c().getRegistryName().func_110624_b(), this.name + ((IStringSerializable)state.func_177229_b((IProperty)this.prop)).func_176610_l());
        if (this.ignoreAll) {
            return new ModelResourceLocation(res, "normal");
        }
        final LinkedHashMap<IProperty<?>, Comparable<?>> map = Maps.newLinkedHashMap((Map)state.func_177228_b());
        map.remove(this.prop);
        for (final IProperty<?> ignored : this.ignore) {
            map.remove(ignored);
        }
        return new ModelResourceLocation(res, this.func_178131_a((Map)map));
    }
}
