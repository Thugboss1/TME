// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import slimeknights.mantle.configurate.ConfigurationNode;

public enum MoveStrategy
{
    MERGE {
        @Override
        public void move(final ConfigurationNode source, final ConfigurationNode target) {
            target.mergeValuesFrom(source);
        }
    }, 
    OVERWRITE {
        @Override
        public void move(final ConfigurationNode source, final ConfigurationNode target) {
            target.setValue(source);
        }
    };
    
    public abstract void move(final ConfigurationNode p0, final ConfigurationNode p1);
}
