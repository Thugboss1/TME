// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.client;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class IgnoreAllStateMapper extends StateMapperBase
{
    public static final IgnoreAllStateMapper INSTANCE;
    private final ResourceLocation location;
    
    public IgnoreAllStateMapper() {
        this(null);
    }
    
    public IgnoreAllStateMapper(final ResourceLocation location) {
        this.location = location;
    }
    
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        if (this.location != null) {
            return new ModelResourceLocation(this.location, "normal");
        }
        return new ModelResourceLocation(state.func_177230_c().getRegistryName(), "normal");
    }
    
    static {
        INSTANCE = new IgnoreAllStateMapper();
    }
}
