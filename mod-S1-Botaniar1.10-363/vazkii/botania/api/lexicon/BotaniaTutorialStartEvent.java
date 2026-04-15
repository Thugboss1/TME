// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import java.util.Queue;
import net.minecraftforge.fml.common.eventhandler.Event;

public class BotaniaTutorialStartEvent extends Event
{
    public final Queue<LexiconEntry> tutorial;
    
    public BotaniaTutorialStartEvent(final Queue<LexiconEntry> tutorial) {
        this.tutorial = tutorial;
    }
}
