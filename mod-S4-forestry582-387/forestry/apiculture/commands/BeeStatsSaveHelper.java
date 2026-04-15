// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.commands;

import forestry.api.apiculture.BeeManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import java.util.Iterator;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.utils.StringUtil;
import forestry.core.utils.Translator;
import forestry.api.apiculture.IApiaristTracker;
import forestry.api.genetics.IBreedingTracker;
import java.util.Collection;
import forestry.core.commands.IStatsSaveHelper;

public class BeeStatsSaveHelper implements IStatsSaveHelper
{
    @Override
    public String getUnlocalizedSaveStatsString() {
        return "for.chat.command.forestry.bee.save.stats";
    }
    
    @Override
    public void addExtraInfo(final Collection<String> statistics, final IBreedingTracker breedingTracker) {
        final IApiaristTracker tracker = (IApiaristTracker)breedingTracker;
        final String discoveredLine = Translator.translateToLocal("for.chat.command.forestry.stats.save.key.discovered") + ":";
        statistics.add(discoveredLine);
        statistics.add(StringUtil.line(discoveredLine.length()));
        final String queen = Translator.translateToLocal("for.bees.grammar.queen.type");
        final String princess = Translator.translateToLocal("for.bees.grammar.princess.type");
        final String drone = Translator.translateToLocal("for.bees.grammar.drone.type");
        statistics.add(queen + ":\t\t" + tracker.getQueenCount());
        statistics.add(princess + ":\t" + tracker.getPrincessCount());
        statistics.add(drone + ":\t\t" + tracker.getDroneCount());
        statistics.add("");
    }
    
    @Override
    public Collection<IAlleleSpecies> getSpecies() {
        final Collection<IAlleleSpecies> species = new ArrayList<IAlleleSpecies>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleBeeSpecies) {
                species.add((IAlleleBeeSpecies)allele);
            }
        }
        return species;
    }
    
    @Override
    public String getFileSuffix() {
        return "bees";
    }
    
    @Override
    public IBreedingTracker getBreedingTracker(final World world, final GameProfile gameProfile) {
        return BeeManager.beeRoot.getBreedingTracker(world, gameProfile);
    }
}
