// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.chat;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.chat.IChatMessage")
@ZenRegister
public interface IChatMessage
{
    @ZenOperator(OperatorType.ADD)
    IChatMessage add(final IChatMessage p0);
    
    Object getInternal();
}
