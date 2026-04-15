// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser;

import cofh.cofhworld.world.IConfigurableFeatureGenerator;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.CoFHWorld;
import cofh.cofhworld.init.FeatureParser;
import cofh.cofhworld.world.IFeatureGenerator;
import cofh.shade.com.typesafe.config.Config;

public class DistributionData
{
    public static IFeatureGenerator parseFeature(final String featureName, final Config distObject) throws IDistributionParser.InvalidDistributionException {
        final String featureType = parseFeatureType(distObject);
        final IDistributionParser parser = FeatureParser.getDistribution(featureType);
        if (parser == null) {
            CoFHWorld.log.warn("Unknown distribution '{}' on line {}.", (Object)featureType, (Object)distObject.origin().lineNumber());
            throw new IDistributionParser.InvalidDistributionException("Unknown distribution type", distObject.origin());
        }
        boolean missedFields = false;
        for (final String field : parser.getRequiredFields()) {
            if (!distObject.hasPath(field)) {
                CoFHWorld.log.error("Missing required setting `{}` for distribution type '{}' on feature '{}' at line {}.", (Object)field, (Object)featureType, (Object)featureName, (Object)distObject.origin().lineNumber());
                missedFields = true;
            }
        }
        if (missedFields) {
            throw new IDistributionParser.InvalidDistributionException("Missing required fields", distObject.origin());
        }
        return parser.parseFeature(featureName, distObject, CoFHWorld.log);
    }
    
    public static IConfigurableFeatureGenerator getFeature(final String featureName, final Config distObject, final boolean retrogen, final Logger log) throws IDistributionParser.InvalidDistributionException {
        final String featureType = parseFeatureType(distObject);
        final IDistributionParser parser = FeatureParser.getDistribution(featureType);
        if (parser == null) {
            log.warn("Unknown distribution '{}' on line {}.", (Object)featureType, (Object)distObject.origin().lineNumber());
            throw new IDistributionParser.InvalidDistributionException("Unknown distribution type", distObject.origin());
        }
        boolean missedFields = false;
        for (final String field : parser.getRequiredFields()) {
            if (!distObject.hasPath(field)) {
                log.error("Missing required setting `{}` for distribution type '{}' on feature '{}' at line {}.", (Object)field, (Object)featureType, (Object)featureName, (Object)distObject.origin().lineNumber());
                missedFields = true;
            }
        }
        if (missedFields) {
            throw new IDistributionParser.InvalidDistributionException("Missing required fields", distObject.origin());
        }
        return parser.getFeature(featureName, distObject, retrogen, log);
    }
    
    public static String parseFeatureType(final Config genObject) {
        return genObject.getString("distribution");
    }
}
