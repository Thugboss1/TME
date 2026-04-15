// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.triggers;

import java.util.ArrayList;
import java.util.Iterator;
import binnie.core.machines.component.IBuildcraft;
import java.util.LinkedList;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.statements.ITriggerExternal;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerInternalSided;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.ITriggerInternal;
import java.util.Collection;
import java.util.List;
import buildcraft.api.statements.ITriggerProvider;

class TriggerProvider implements ITriggerProvider
{
    static TriggerProvider instance;
    public static List<BinnieTrigger> triggers;
    
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
    }
    
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        final LinkedList<TriggerData> list = new LinkedList<TriggerData>();
        if (tile instanceof IBuildcraft.TriggerProvider) {
            ((IBuildcraft.TriggerProvider)tile).getTriggers(list);
        }
        for (final TriggerData data : list) {
            if (data.getKey() != null && data.getKey().getUniqueTag() != null) {
                triggers.add(data.getKey());
            }
        }
    }
    
    public static boolean isTriggerActive(final ITriggerExternal trigger, final TileEntity tile) {
        final LinkedList<TriggerData> list = new LinkedList<TriggerData>();
        final LinkedList<ITriggerExternal> triggerData = new LinkedList<ITriggerExternal>();
        if (tile instanceof IBuildcraft.TriggerProvider) {
            ((IBuildcraft.TriggerProvider)tile).getTriggers(list);
        }
        for (final TriggerData data : list) {
            if (data.getKey() == trigger) {
                return data.getValue();
            }
        }
        return false;
    }
    
    static {
        TriggerProvider.instance = new TriggerProvider();
        TriggerProvider.triggers = new ArrayList<BinnieTrigger>();
    }
}
