// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions;

import javax.annotation.Nonnull;
import org.apache.commons.lang3.Validate;
import net.minecraft.world.DimensionType;
import com.rwtema.extrautils2.compatibility.WorldProviderCompat;

public abstract class XUWorldProvider extends WorldProviderCompat
{
    final DimensionEntry entry;
    
    public XUWorldProvider(final DimensionEntry entry) {
        this.entry = entry;
    }
    
    @Nonnull
    public DimensionType func_186058_p() {
        return (DimensionType)Validate.notNull((Object)this.entry.value);
    }
}
