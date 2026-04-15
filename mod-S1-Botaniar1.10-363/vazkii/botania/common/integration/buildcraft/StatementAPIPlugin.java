// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import vazkii.botania.common.block.tile.TileRuneAltar;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.api.mana.IManaBlock;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerInternalSided;
import buildcraft.api.statements.IStatementContainer;
import java.util.Collection;
import buildcraft.api.statements.IStatement;
import buildcraft.api.statements.StatementManager;
import buildcraft.api.statements.ITriggerInternal;
import buildcraft.api.statements.ITriggerExternal;
import buildcraft.api.statements.ITriggerProvider;

public class StatementAPIPlugin implements ITriggerProvider
{
    static final ITriggerExternal triggerManaEmpty;
    static final ITriggerExternal triggerManaContains;
    static final ITriggerExternal triggerManaSpace;
    static final ITriggerExternal triggerManaFull;
    private static final ITriggerInternal triggerManaDetector;
    private static final ITriggerExternal triggerRuneAltarCanCraft;
    
    public StatementAPIPlugin() {
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerManaEmpty);
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerManaContains);
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerManaSpace);
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerManaFull);
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerManaDetector);
        StatementManager.registerStatement((IStatement)StatementAPIPlugin.triggerRuneAltarCanCraft);
        StatementManager.registerTriggerProvider((ITriggerProvider)this);
    }
    
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
        triggers.add(StatementAPIPlugin.triggerManaDetector);
    }
    
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        if (tile instanceof IManaBlock) {
            triggers.add(StatementAPIPlugin.triggerManaEmpty);
            triggers.add(StatementAPIPlugin.triggerManaContains);
            if (tile instanceof IManaReceiver) {
                triggers.add(StatementAPIPlugin.triggerManaSpace);
                triggers.add(StatementAPIPlugin.triggerManaFull);
            }
        }
        if (tile instanceof TileRuneAltar) {
            triggers.add(StatementAPIPlugin.triggerRuneAltarCanCraft);
        }
    }
    
    static {
        triggerManaEmpty = (ITriggerExternal)new TriggerManaLevel(TriggerManaLevel.State.EMPTY);
        triggerManaContains = (ITriggerExternal)new TriggerManaLevel(TriggerManaLevel.State.CONTAINS);
        triggerManaSpace = (ITriggerExternal)new TriggerManaLevel(TriggerManaLevel.State.SPACE);
        triggerManaFull = (ITriggerExternal)new TriggerManaLevel(TriggerManaLevel.State.FULL);
        triggerManaDetector = (ITriggerInternal)new TriggerManaDetector();
        triggerRuneAltarCanCraft = (ITriggerExternal)new TriggerRuneAltarCanCraft();
    }
}
