// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import java.util.Collections;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import forestry.api.arboriculture.ITreekeepingMode;
import java.util.ArrayList;
import forestry.api.arboriculture.TreeManager;
import forestry.core.commands.ICommandModeHelper;

public class TreeModeHelper implements ICommandModeHelper
{
    @Override
    public String[] getModeNames() {
        final List<ITreekeepingMode> treekeepingModes = TreeManager.treeRoot.getTreekeepingModes();
        final int modeStringCount = treekeepingModes.size();
        final List<String> modeStrings = new ArrayList<String>(modeStringCount);
        for (final ITreekeepingMode mode : treekeepingModes) {
            modeStrings.add(mode.getName());
        }
        return modeStrings.toArray(new String[modeStringCount]);
    }
    
    @Override
    public String getModeName(final World world) {
        return TreeManager.treeRoot.getTreekeepingMode(world).getName();
    }
    
    @Override
    public boolean setMode(final World world, final String modeName) {
        final ITreekeepingMode mode = TreeManager.treeRoot.getTreekeepingMode(modeName);
        if (mode != null) {
            TreeManager.treeRoot.setTreekeepingMode(world, mode);
            return true;
        }
        return false;
    }
    
    @Override
    public Iterable<String> getDescription(final String modeName) {
        final ITreekeepingMode mode = TreeManager.treeRoot.getTreekeepingMode(modeName);
        if (mode == null) {
            return (Iterable<String>)Collections.emptyList();
        }
        return mode.getDescription();
    }
}
