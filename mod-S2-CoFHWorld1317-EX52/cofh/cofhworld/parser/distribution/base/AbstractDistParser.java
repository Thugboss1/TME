// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution.base;

import cofh.cofhworld.world.IConfigurableFeatureGenerator;
import javax.annotation.Nonnull;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.parser.IGeneratorParser;
import cofh.cofhworld.parser.GeneratorData;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.cofhworld.parser.IDistributionParser;

public abstract class AbstractDistParser implements IDistributionParser
{
    private final String[] FIELDS;
    protected final List<WeightedBlock> defaultMaterial;
    
    protected AbstractDistParser() {
        this.FIELDS = new String[] { "generator", "cluster-count" };
        this.defaultMaterial = this.generateDefaultMaterial();
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    protected abstract List<WeightedBlock> generateDefaultMaterial();
    
    @Nonnull
    @Override
    public final Distribution getFeature(final String featureName, final Config genObject, final boolean retrogen, final Logger log) throws InvalidDistributionException {
        final INumberProvider numClusters = NumberData.parseNumberValue(genObject.getValue("cluster-count"), 0, Long.MAX_VALUE);
        WorldGenerator generator;
        try {
            generator = GeneratorData.parseGenerator(this.getDefaultGenerator(), genObject, this.defaultMaterial);
        }
        catch (final IGeneratorParser.InvalidGeneratorException e) {
            log.warn("Invalid generator for '{}' on line {}!", (Object)featureName, (Object)e.origin().lineNumber());
            throw new InvalidDistributionException("Invalid generator", e.origin()).causedBy(e);
        }
        return this.getFeature(featureName, genObject, generator, numClusters, retrogen, log);
    }
    
    @Nonnull
    protected abstract Distribution getFeature(final String p0, final Config p1, final WorldGenerator p2, final INumberProvider p3, final boolean p4, final Logger p5);
    
    protected String getDefaultGenerator() {
        return "cluster";
    }
}
