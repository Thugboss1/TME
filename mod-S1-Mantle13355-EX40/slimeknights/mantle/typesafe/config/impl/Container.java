// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config.impl;

import slimeknights.mantle.typesafe.config.ConfigValue;

interface Container extends ConfigValue
{
    AbstractConfigValue replaceChild(final AbstractConfigValue p0, final AbstractConfigValue p1);
    
    boolean hasDescendant(final AbstractConfigValue p0);
}
