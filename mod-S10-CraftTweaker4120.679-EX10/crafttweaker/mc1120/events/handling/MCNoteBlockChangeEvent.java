// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.world.NoteBlockEvent;
import crafttweaker.api.event.NoteBlockChangeEvent;

public class MCNoteBlockChangeEvent extends MCNoteBlockEvent implements NoteBlockChangeEvent
{
    private NoteBlockEvent.Change event;
    
    public MCNoteBlockChangeEvent(final NoteBlockEvent.Change event) {
        super((NoteBlockEvent)event);
        this.event = event;
    }
    
    @Override
    public String getOldNote() {
        return this.event.getOldNote().toString();
    }
    
    @Override
    public String getOldOctave() {
        return this.event.getOldOctave().toString();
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
