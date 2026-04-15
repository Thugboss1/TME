// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.distribution.DistributionCustom;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.distribution.base.AbstractStoneDistParser;

public class DistParserCustom extends AbstractStoneDistParser
{
    private final String[] FIELDS;
    
    public DistParserCustom() {
        this.FIELDS = new String[] { "generator", "cluster-count", "x-offset", "y-offset", "z-offset" };
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genObject, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        final INumberProvider xOffset = NumberData.parseNumberValue(genObject.getValue("x-offset"));
        final INumberProvider yOffset = NumberData.parseNumberValue(genObject.getValue("y-offset"), 0, 255);
        final INumberProvider zOffset = NumberData.parseNumberValue(genObject.getValue("z-offset"));
        return new DistributionCustom(featureName, gen, numClusters, retrogen, xOffset, yOffset, zOffset);
    }
}
