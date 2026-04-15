// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.world.client;

import net.minecraft.block.properties.IProperty;
import java.util.LinkedHashMap;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

@SideOnly(Side.CLIENT)
public class CustomStateMap extends StateMapperBase
{
    private final String customName;
    
    public CustomStateMap(final String customName) {
        this.customName = customName;
    }
    
    @Nonnull
    protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
        final LinkedHashMap<IProperty<?>, Comparable<?>> linkedhashmap = Maps.newLinkedHashMap((Map)state.func_177228_b());
        final ResourceLocation res = new ResourceLocation(((ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c())).func_110624_b(), this.customName);
        return new ModelResourceLocation(res, this.func_178131_a((Map)linkedhashmap));
    }
}
