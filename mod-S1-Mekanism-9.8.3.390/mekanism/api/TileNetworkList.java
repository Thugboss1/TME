// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import java.util.Arrays;
import org.apache.commons.lang3.Validate;
import javax.annotation.Nonnull;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.NonNullList;

public class TileNetworkList extends NonNullList<Object>
{
    public TileNetworkList() {
        super((List)new ArrayList(), (Object)null);
    }
    
    public TileNetworkList(@Nonnull final List<Object> contents) {
        super((List)contents, (Object)null);
        Validate.noNullElements((Iterable)contents);
    }
    
    public static TileNetworkList withContents(@Nonnull final Object... contents) {
        return new TileNetworkList(Arrays.asList(contents));
    }
}
