// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.commands;

import java.util.Collections;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.IBeekeepingMode;
import java.util.ArrayList;
import forestry.api.apiculture.BeeManager;
import forestry.core.commands.ICommandModeHelper;

public class BeeModeHelper implements ICommandModeHelper
{
    @Override
    public String[] getModeNames() {
        final List<IBeekeepingMode> beekeepingModes = BeeManager.beeRoot.getBeekeepingModes();
        final int modeStringCount = beekeepingModes.size();
        final List<String> modeStrings = new ArrayList<String>(modeStringCount);
        for (final IBeekeepingMode mode : beekeepingModes) {
            modeStrings.add(mode.getName());
        }
        return modeStrings.toArray(new String[modeStringCount]);
    }
    
    @Override
    public String getModeName(final World world) {
        return BeeManager.beeRoot.getBeekeepingMode(world).getName();
    }
    
    @Override
    public boolean setMode(final World world, final String modeName) {
        final IBeekeepingMode mode = BeeManager.beeRoot.getBeekeepingMode(modeName);
        if (mode != null) {
            BeeManager.beeRoot.setBeekeepingMode(world, mode);
            return true;
        }
        return false;
    }
    
    @Override
    public Iterable<String> getDescription(final String modeName) {
        final IBeekeepingMode mode = BeeManager.beeRoot.getBeekeepingMode(modeName);
        if (mode == null) {
            return (Iterable<String>)Collections.emptyList();
        }
        return mode.getDescription();
    }
}
