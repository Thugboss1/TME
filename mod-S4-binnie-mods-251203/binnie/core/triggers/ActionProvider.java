// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.triggers;

import java.util.Iterator;
import java.util.List;
import binnie.core.machines.component.IBuildcraft;
import java.util.LinkedList;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.statements.IActionExternal;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.IActionInternalSided;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.IActionInternal;
import java.util.Collection;
import buildcraft.api.statements.IActionProvider;

class ActionProvider implements IActionProvider
{
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalActions(final Collection<IActionInternal> actions, final IStatementContainer container) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalSidedActions(final Collection<IActionInternalSided> actions, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalActions(final Collection<IActionExternal> actions, @Nonnull final EnumFacing side, final TileEntity tile) {
        final List<IActionExternal> tileActions = new LinkedList<IActionExternal>();
        if (tile instanceof IBuildcraft.ActionProvider) {
            ((IBuildcraft.ActionProvider)tile).getActions(tileActions);
        }
        for (final IActionExternal action : tileActions) {
            if (action != null && action.getUniqueTag() != null) {
                actions.add(action);
            }
        }
    }
}
