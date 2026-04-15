// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.component;

import binnie.core.triggers.TriggerData;
import buildcraft.api.statements.IActionExternal;
import java.util.List;
import buildcraft.api.statements.IActionReceptor;

public interface IBuildcraft
{
    public interface ActionProvider extends IActionReceptor
    {
        void getActions(final List<IActionExternal> p0);
    }
    
    public interface TriggerProvider
    {
        void getTriggers(final List<TriggerData> p0);
    }
}
