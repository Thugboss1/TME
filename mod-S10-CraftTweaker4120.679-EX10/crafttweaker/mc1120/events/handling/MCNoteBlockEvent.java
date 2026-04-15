// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.NoteBlockEvent;
import crafttweaker.api.event.INoteBlockEvent;

public class MCNoteBlockEvent extends MCBlockEvent implements INoteBlockEvent
{
    private NoteBlockEvent event;
    
    public MCNoteBlockEvent(final NoteBlockEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public String getNote() {
        return this.event.getNote().toString();
    }
    
    @Override
    public void setNote(final String note) {
        this.event.setNote(NoteBlockEvent.Note.valueOf(note.toUpperCase()), this.event.getOctave());
    }
    
    @Override
    public String getOctave() {
        return this.event.getOctave().toString();
    }
    
    @Override
    public void setOctave(final String octave) {
        this.event.setNote(this.event.getNote(), NoteBlockEvent.Octave.valueOf(octave.toUpperCase()));
    }
    
    @Override
    public void setBoth(final String note, final String octave) {
        this.event.setNote(NoteBlockEvent.Note.valueOf(note.toUpperCase()), NoteBlockEvent.Octave.valueOf(octave.toUpperCase()));
    }
    
    @Override
    public int getNoteId() {
        return this.event.getVanillaNoteId();
    }
}
