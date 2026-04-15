// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.util.ResourceLocation;

public class ItemSuperTravelBelt extends ItemTravelBelt
{
    private static final ResourceLocation texture;
    
    public ItemSuperTravelBelt() {
        super("superTravelBelt", 0.085f, 0.3f, 4.0f);
    }
    
    public ResourceLocation getRenderTexture() {
        return ItemSuperTravelBelt.texture;
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/belt_travel_super.png");
    }
}
