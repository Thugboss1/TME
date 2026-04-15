// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import buildcraft.api.statements.ITriggerExternal;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerInternalSided;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.ITriggerInternal;
import java.util.Collection;
import buildcraft.api.statements.StatementManager;
import forestry.core.utils.ModUtil;
import net.minecraftforge.fml.common.Optional;
import forestry.api.modules.ForestryModule;
import buildcraft.api.statements.ITriggerProvider;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "buildcraft.statements", name = "BuildCraft 6 Statements", author = "mezz", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.buildcraft6.description")
@Optional.Interface(iface = "buildcraft.api.statements.ITriggerProvider", modid = "buildcraftlib")
public class PluginBuildCraftStatements extends BlankForestryModule implements ITriggerProvider
{
    public boolean isAvailable() {
        return ModUtil.isModLoaded("buildcraftlib", "[7.99.17,8.0)");
    }
    
    public String getFailMessage() {
        return "Compatible BuildCraftAPI|statements version not found";
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void doInit() {
        StatementManager.registerTriggerProvider((ITriggerProvider)this);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
        final TileEntity tile = container.getTile();
        if (tile instanceof ITriggerProvider) {
            ((ITriggerProvider)tile).addInternalTriggers((Collection)triggers, container);
        }
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
        final TileEntity tile = container.getTile();
        if (tile instanceof ITriggerProvider) {
            ((ITriggerProvider)tile).addInternalSidedTriggers((Collection)triggers, container, side);
        }
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        if (tile instanceof ITriggerProvider) {
            ((ITriggerProvider)tile).addExternalTriggers((Collection)triggers, side, tile);
        }
    }
}
