// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;

public interface IMeshProvider
{
    @SideOnly(Side.CLIENT)
    ItemMeshDefinition getMeshDefinition();
    
    void gatherVariants(final Consumer<String> p0);
    
    @Nullable
    default ResourceLocation getCustomLocation() {
        return null;
    }
}
