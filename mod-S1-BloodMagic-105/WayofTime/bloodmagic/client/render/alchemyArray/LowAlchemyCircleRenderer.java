// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.alchemyArray;

import net.minecraft.util.ResourceLocation;

public class LowAlchemyCircleRenderer extends SingleAlchemyCircleRenderer
{
    public LowAlchemyCircleRenderer() {
        this(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/SkeletonTurret1.png"));
    }
    
    public LowAlchemyCircleRenderer(final ResourceLocation arrayResource) {
        super(arrayResource);
    }
    
    @Override
    public float getVerticalOffset(final float craftTime) {
        return 0.0f;
    }
}
