// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.apiculture.trigger.ApicultureTriggers;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.statements.ITriggerExternal;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerInternalSided;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.ITriggerInternal;
import java.util.Collection;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.statements.ITriggerProvider;

@Optional.Interface(iface = "buildcraft.api.statements.ITriggerProvider", modid = "buildcraftlib")
public class TileAlvearyPlain extends TileAlveary implements ITriggerProvider
{
    public boolean allowsAutomation() {
        return true;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        triggers.add((ITriggerExternal)ApicultureTriggers.missingQueen);
        triggers.add((ITriggerExternal)ApicultureTriggers.missingDrone);
    }
}
