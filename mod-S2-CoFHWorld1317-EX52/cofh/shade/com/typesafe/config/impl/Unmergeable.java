// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.util.Collection;

interface Unmergeable
{
    Collection<? extends AbstractConfigValue> unmergedValues();
}
