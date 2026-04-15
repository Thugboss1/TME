// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

import javax.annotation.Nonnull;

public class VersionCheckerException extends Exception
{
    private static final long serialVersionUID = 4582501864800542884L;
    
    public VersionCheckerException(@Nonnull final String string) {
        super(string);
    }
}
