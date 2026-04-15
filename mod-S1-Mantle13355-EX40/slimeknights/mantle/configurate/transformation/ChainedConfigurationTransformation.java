// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.Arrays;

public class ChainedConfigurationTransformation extends ConfigurationTransformation
{
    private final ConfigurationTransformation[] transformations;
    
    public ChainedConfigurationTransformation(final ConfigurationTransformation[] transformations) {
        this.transformations = Arrays.copyOf(transformations, transformations.length);
    }
    
    @Override
    public void apply(final ConfigurationNode node) {
        for (final ConfigurationTransformation transformation : this.transformations) {
            transformation.apply(node);
        }
    }
}
