// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser;

import cofh.shade.com.typesafe.config.ConfigOrigin;
import javax.annotation.Nonnull;
import net.minecraft.util.math.MathHelper;
import cofh.cofhworld.world.IFeatureGenerator;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.cofhworld.parser.variables.BiomeData;
import java.util.Locale;
import cofh.shade.com.typesafe.config.ConfigValueType;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.world.IConfigurableFeatureGenerator;

public interface IDistributionParser
{
    default void addFeatureRestrictions(final IConfigurableFeatureGenerator feature, final Config genObject, final Logger log) throws InvalidDistributionException {
        IConfigurableFeatureGenerator.GenRestriction biomeRes = IConfigurableFeatureGenerator.GenRestriction.NONE;
        if (genObject.hasPath("biome")) {
            final ConfigValue data = genObject.getValue("biome");
            if (data.valueType() == ConfigValueType.STRING) {
                biomeRes = IConfigurableFeatureGenerator.GenRestriction.get(genObject.getString("biome"));
                if (biomeRes != IConfigurableFeatureGenerator.GenRestriction.NONE) {
                    log.error("Invalid biome restriction {2} on '{1}'. Must be an object to meaningfully function", (Object)feature.getFeatureName(), (Object)biomeRes.name().toLowerCase(Locale.US));
                    throw new InvalidDistributionException("Invalid value for string", data.origin());
                }
            }
            else if (data.valueType() == ConfigValueType.OBJECT) {
                biomeRes = IConfigurableFeatureGenerator.GenRestriction.get(genObject.getString("biome.restriction"));
                feature.addBiomes(BiomeData.parseBiomeRestrictions(genObject.getConfig("biome")));
            }
        }
        feature.setBiomeRestriction(biomeRes);
        IConfigurableFeatureGenerator.GenRestriction dimRes = IConfigurableFeatureGenerator.GenRestriction.NONE;
        if (genObject.hasPath("dimension")) {
            String field = "dimension";
            final ConfigValue data2 = genObject.getValue("dimension");
            ConfigList restrictionList = null;
            switch (data2.valueType()) {
                case STRING: {
                    dimRes = IConfigurableFeatureGenerator.GenRestriction.get(genObject.getString("dimension"));
                    if (dimRes != IConfigurableFeatureGenerator.GenRestriction.NONE) {
                        log.error("Invalid dimension restriction {2} on '{1}'. Must be an object to meaningfully function", (Object)feature.getFeatureName(), (Object)dimRes.name().toLowerCase(Locale.US));
                        throw new InvalidDistributionException("Invalid value for string", data2.origin());
                    }
                    break;
                }
                case OBJECT: {
                    dimRes = IConfigurableFeatureGenerator.GenRestriction.get(genObject.getString(field + ".restriction"));
                    field += ".value";
                }
                case LIST: {
                    restrictionList = genObject.getList(field);
                    break;
                }
                case NUMBER: {
                    dimRes = IConfigurableFeatureGenerator.GenRestriction.WHITELIST;
                    feature.addDimension(genObject.getNumber(field).intValue());
                    break;
                }
            }
            if (restrictionList != null) {
                for (int i = 0; i < restrictionList.size(); ++i) {
                    final ConfigValue val = restrictionList.get(i);
                    if (val.valueType() == ConfigValueType.NUMBER) {
                        feature.addDimension(((Number)val.unwrapped()).intValue());
                    }
                    else if (val.valueType() != ConfigValueType.NULL) {
                        log.error("Invalid dimension entry type `{1}` on line {2}. Number required.", (Object)val.valueType().name(), (Object)data2.origin().lineNumber());
                        throw new InvalidDistributionException("Invalid value for dimension id, expected number got " + val.valueType().name(), data2.origin());
                    }
                }
            }
        }
        feature.setDimensionRestriction(dimRes);
    }
    
    String[] getRequiredFields();
    
    @Nonnull
    default IFeatureGenerator parseFeature(final String featureName, final Config genObject, final Logger log) throws InvalidDistributionException {
        boolean retrogen = false;
        if (genObject.hasPath("retrogen")) {
            retrogen = genObject.getBoolean("retrogen");
        }
        final IConfigurableFeatureGenerator feature = this.getFeature(featureName, genObject, retrogen, log);
        if (genObject.hasPath("chunk-chance")) {
            final int rarity = MathHelper.func_76125_a(genObject.getInt("chunk-chance"), 1, 1000000000);
            feature.setRarity(rarity);
        }
        addFeatureRestrictions(feature, genObject, log);
        if (genObject.hasPath("in-village")) {
            feature.setWithVillage(genObject.getBoolean("in-village"));
        }
        return feature;
    }
    
    @Nonnull
    IConfigurableFeatureGenerator getFeature(final String p0, final Config p1, final boolean p2, final Logger p3) throws InvalidDistributionException;
    
    public static class InvalidDistributionException extends Exception
    {
        private final ConfigOrigin origin;
        
        public InvalidDistributionException(final String cause, final ConfigOrigin origin) {
            super(cause);
            this.origin = origin;
        }
        
        public ConfigOrigin origin() {
            return this.origin;
        }
        
        public InvalidDistributionException causedBy(final Throwable cause) {
            this.initCause(cause);
            return this;
        }
    }
}
