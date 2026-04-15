// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.NoteBlockChangeEvent")
@ZenRegister
public interface NoteBlockChangeEvent extends INoteBlockEvent, IEventCancelable
{
    @ZenGetter("oldNote")
    @ZenMethod
    String getOldNote();
    
    @ZenGetter("oldOctave")
    @ZenMethod
    String getOldOctave();
}
