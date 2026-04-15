// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import net.minecraftforge.fluids.Fluid;
import java.util.Iterator;
import java.util.Set;
import cofh.cofhworld.world.distribution.DistributionUnderfluid;
import cofh.cofhworld.parser.variables.BlockData;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.cofhworld.parser.variables.StringData;
import cofh.cofhworld.util.random.WeightedString;
import java.util.ArrayList;
import java.util.HashSet;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.cofhworld.parser.distribution.base.AbstractDistParser;

public class DistParserUnderfluid extends AbstractDistParser
{
    private boolean isUnderwater;
    
    public DistParserUnderfluid(final boolean water) {
        this.isUnderwater = water;
    }
    
    @Override
    protected List<WeightedBlock> generateDefaultMaterial() {
        return Arrays.asList(new WeightedBlock(Blocks.field_150346_d, -1), new WeightedBlock((Block)Blocks.field_150349_c, -1));
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genObject, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        boolean water = true;
        final Set<String> fluidList = new HashSet<String>();
        if (genObject.hasPath("fluid")) {
            final ArrayList<WeightedString> list = new ArrayList<WeightedString>();
            if (StringData.parseStringList(genObject.getValue("fluid"), list)) {
                water = false;
                for (final WeightedString str : list) {
                    final Fluid fluid = FluidRegistry.getFluid(str.value);
                    if (fluid != null) {
                        fluidList.add(fluid.getName());
                    }
                }
            }
        }
        List<WeightedBlock> matList = this.defaultMaterial;
        if (genObject.hasPath("material")) {
            matList = new ArrayList<WeightedBlock>();
            if (!BlockData.parseBlockList(genObject.getValue("material"), matList, false)) {
                log.warn("Invalid material list! Using default list.");
                matList = this.defaultMaterial;
            }
        }
        if (water) {
            return new DistributionUnderfluid(featureName, gen, matList, numClusters, retrogen);
        }
        return new DistributionUnderfluid(featureName, gen, matList, fluidList.toArray(new String[0]), numClusters, retrogen);
    }
    
    @Override
    protected String getDefaultGenerator() {
        return this.isUnderwater ? "plate" : super.getDefaultGenerator();
    }
}
