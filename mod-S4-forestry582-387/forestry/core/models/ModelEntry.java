// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelEntry
{
    public final ModelResourceLocation modelLocation;
    public final IBakedModel model;
    
    public ModelEntry(final ModelResourceLocation modelLocation, final IBakedModel model) {
        this.modelLocation = modelLocation;
        this.model = model;
    }
}
