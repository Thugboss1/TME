// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.world.NoteBlockEvent;
import crafttweaker.api.event.NoteBlockPlayEvent;

public class MCNoteBlockPlayEvent extends MCNoteBlockEvent implements NoteBlockPlayEvent
{
    private NoteBlockEvent.Play event;
    
    public MCNoteBlockPlayEvent(final NoteBlockEvent.Play event) {
        super((NoteBlockEvent)event);
        this.event = event;
    }
    
    @Override
    public String getInstrument() {
        return this.event.getInstrument().toString();
    }
    
    @Override
    public void setInstrument(final String instrument) {
        this.event.setInstrument(NoteBlockEvent.Instrument.valueOf(instrument.toUpperCase()));
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
