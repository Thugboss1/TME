// 
// Decompiled by Procyon v0.6.0
// 

package betteradvancements.api.event;

import betteradvancements.gui.GuiBetterAdvancement;
import net.minecraft.advancements.Advancement;
import net.minecraftforge.fml.common.eventhandler.Event;

public class AdvancementMovedEvent extends Event
{
    private final Advancement advancement;
    private final int x;
    private final int y;
    
    public AdvancementMovedEvent(final GuiBetterAdvancement gui) {
        this.advancement = gui.getAdvancement();
        this.x = gui.getX();
        this.y = gui.getY();
    }
    
    public Advancement getAdvancement() {
        return this.advancement;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
}
