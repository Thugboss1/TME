// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.alchemyArray;

import net.minecraft.util.ResourceLocation;

public class LowStaticAlchemyCircleRenderer extends LowAlchemyCircleRenderer
{
    public LowStaticAlchemyCircleRenderer() {
        this(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/SkeletonTurret1.png"));
    }
    
    public LowStaticAlchemyCircleRenderer(final ResourceLocation arrayResource) {
        super(arrayResource);
    }
    
    @Override
    public float getRotation(final float craftTime) {
        final float offset = 2.0f;
        final float duration = 180.0f;
        if (craftTime >= offset && craftTime < offset + duration) {
            final float modifier = (craftTime - offset) * 2.0f;
            return modifier * 1.0f;
        }
        return 0.0f;
    }
}
