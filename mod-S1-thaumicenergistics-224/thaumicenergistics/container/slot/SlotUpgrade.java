// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.items.IItemHandler;

public class SlotUpgrade extends ThESlot
{
    public SlotUpgrade(final IItemHandler handler, final int index, final int xPosition, final int yPosition) {
        super(handler, index, xPosition, yPosition);
    }
    
    @Override
    public int getBackgroundIconIndex() {
        return 223;
    }
    
    @Override
    public ResourceLocation getBackgroundIcon() {
        return new ResourceLocation("appliedenergistics2", "textures/guis/states.png");
    }
}
