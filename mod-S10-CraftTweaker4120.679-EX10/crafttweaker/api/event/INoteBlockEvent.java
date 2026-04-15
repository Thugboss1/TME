// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.INoteBlockEvent")
@ZenRegister
public interface INoteBlockEvent extends IBlockEvent
{
    @ZenGetter("note")
    @ZenMethod
    String getNote();
    
    @ZenSetter("note")
    @ZenMethod
    void setNote(final String p0);
    
    @ZenGetter("octave")
    @ZenMethod
    String getOctave();
    
    @ZenSetter("octave")
    @ZenMethod
    void setOctave(final String p0);
    
    @ZenMethod
    void setBoth(final String p0, final String p1);
    
    @ZenGetter("noteId")
    @ZenMethod
    int getNoteId();
}
