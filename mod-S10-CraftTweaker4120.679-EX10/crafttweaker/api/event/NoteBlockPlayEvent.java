// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.NoteBlockPlayEvent")
@ZenRegister
public interface NoteBlockPlayEvent extends INoteBlockEvent, IEventCancelable
{
    @ZenGetter("instrument")
    @ZenMethod
    String getInstrument();
    
    @ZenSetter("instrument")
    @ZenMethod
    void setInstrument(final String p0);
}
