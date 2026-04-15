// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.shade.com.typesafe.config.ConfigMergeable;

interface MergeableValue extends ConfigMergeable
{
    ConfigValue toFallbackValue();
}
