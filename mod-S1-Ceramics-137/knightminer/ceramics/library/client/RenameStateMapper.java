// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.client;

import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

@SideOnly(Side.CLIENT)
public class RenameStateMapper extends StateMapperBase
{
    private final ResourceLocation location;
    
    public RenameStateMapper(final ResourceLocation location) {
        this.location = location;
    }
    
    @Nonnull
    protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
        return new ModelResourceLocation(this.location, this.func_178131_a((Map)state.func_177228_b()));
    }
}
