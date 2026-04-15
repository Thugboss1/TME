// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.distribution.DistributionLargeVein;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.distribution.base.AbstractStoneDistParser;

public class DistParserFractal extends AbstractStoneDistParser
{
    private final String[] FIELDS;
    
    public DistParserFractal() {
        this.FIELDS = new String[] { "generator", "cluster-count", "min-height", "vein-height", "vein-diameter", "vertical-density", "horizontal-density" };
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genData, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        final INumberProvider minY = NumberData.parseNumberValue(genData.getValue("min-height"));
        final INumberProvider h = NumberData.parseNumberValue(genData.getValue("vein-height"));
        final INumberProvider d = NumberData.parseNumberValue(genData.getValue("vein-diameter"));
        final INumberProvider vD = NumberData.parseNumberValue(genData.getValue("vertical-density"), 0, 100);
        final INumberProvider hD = NumberData.parseNumberValue(genData.getValue("horizontal-density"), 0, 100);
        return new DistributionLargeVein(featureName, gen, numClusters, minY, retrogen, h, d, vD, hD);
    }
    
    @Override
    protected String getDefaultGenerator() {
        return "large-vein";
    }
}
