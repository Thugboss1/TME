// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import forestry.api.arboriculture.TreeManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import java.util.Iterator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IBreedingTracker;
import java.util.Collection;
import forestry.core.commands.IStatsSaveHelper;

public class TreeStatsSaveHelper implements IStatsSaveHelper
{
    @Override
    public String getUnlocalizedSaveStatsString() {
        return "for.chat.command.forestry.tree.save.stats";
    }
    
    @Override
    public void addExtraInfo(final Collection<String> statistics, final IBreedingTracker breedingTracker) {
    }
    
    @Override
    public Collection<IAlleleSpecies> getSpecies() {
        final Collection<IAlleleSpecies> species = new ArrayList<IAlleleSpecies>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleTreeSpecies) {
                species.add((IAlleleTreeSpecies)allele);
            }
        }
        return species;
    }
    
    @Override
    public String getFileSuffix() {
        return "trees";
    }
    
    @Override
    public IBreedingTracker getBreedingTracker(final World world, final GameProfile gameProfile) {
        return TreeManager.treeRoot.getBreedingTracker(world, gameProfile);
    }
}
