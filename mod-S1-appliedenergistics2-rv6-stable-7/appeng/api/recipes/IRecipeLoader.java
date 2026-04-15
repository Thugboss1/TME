// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.recipes;

import java.io.BufferedReader;
import javax.annotation.Nonnull;

@Deprecated
public interface IRecipeLoader
{
    BufferedReader getFile(@Nonnull final String p0) throws Exception;
}
