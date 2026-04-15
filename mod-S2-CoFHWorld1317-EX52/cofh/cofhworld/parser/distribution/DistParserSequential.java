// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import cofh.cofhworld.world.distribution.DistributionSequential;
import cofh.cofhworld.parser.DistributionData;
import cofh.cofhworld.world.IConfigurableFeatureGenerator;
import java.util.ArrayList;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IDistributionParser;

public class DistParserSequential implements IDistributionParser
{
    private final String[] FIELDS;
    
    public DistParserSequential() {
        this.FIELDS = new String[] { "features" };
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    @Nonnull
    @Override
    public Distribution getFeature(final String featureName, final Config genObject, final boolean retrogen, final Logger log) throws InvalidDistributionException {
        final ArrayList<IConfigurableFeatureGenerator> features = new ArrayList<IConfigurableFeatureGenerator>();
        int i = 0;
        for (final Config featureConf : genObject.getConfigList("features")) {
            features.add(DistributionData.getFeature(featureName + '$' + ++i, featureConf, retrogen, log));
        }
        return new DistributionSequential(featureName, features, retrogen);
    }
}
