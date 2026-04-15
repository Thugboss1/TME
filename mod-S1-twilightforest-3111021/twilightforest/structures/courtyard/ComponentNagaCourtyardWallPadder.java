// 
// Decompiled by Procyon v0.6.0
// 

package twilightforest.structures.courtyard;

import net.minecraft.util.Rotation;
import twilightforest.TFFeature;
import net.minecraft.util.ResourceLocation;

public class ComponentNagaCourtyardWallPadder extends ComponentNagaCourtyardWallAbstract
{
    public ComponentNagaCourtyardWallPadder() {
        super(new ResourceLocation("twilightforest", "courtyard/courtyard_wall_padding"), new ResourceLocation("twilightforest", "courtyard/courtyard_wall_padding_decayed"));
    }
    
    public ComponentNagaCourtyardWallPadder(final TFFeature feature, final int i, final int x, final int y, final int z, final Rotation rotation) {
        super(feature, i, x, y, z, rotation, new ResourceLocation("twilightforest", "courtyard/courtyard_wall_padding"), new ResourceLocation("twilightforest", "courtyard/courtyard_wall_padding_decayed"));
    }
}
