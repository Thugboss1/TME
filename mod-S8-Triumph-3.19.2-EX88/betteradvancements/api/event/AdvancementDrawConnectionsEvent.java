// 
// Decompiled by Procyon v0.6.0
// 

package betteradvancements.api.event;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.advancements.Advancement;
import net.minecraftforge.fml.common.eventhandler.Event;

public class AdvancementDrawConnectionsEvent extends Event
{
    private final Advancement advancement;
    private final List<Advancement> extraConnections;
    
    public AdvancementDrawConnectionsEvent(final Advancement advancement) {
        this.advancement = advancement;
        this.extraConnections = new ArrayList<Advancement>();
    }
    
    public Advancement getAdvancement() {
        return this.advancement;
    }
    
    public List<Advancement> getExtraConnections() {
        return this.extraConnections;
    }
}
