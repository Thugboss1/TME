// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

public class InvalidRevisionException extends VersionCheckerException
{
    private static final long serialVersionUID = 4828906902143875942L;
    
    public InvalidRevisionException() {
        super("Invalid Revision: Needs to be 'rv' followd by a natural number.");
    }
}
