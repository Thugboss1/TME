// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

public class InvalidVersionException extends VersionCheckerException
{
    private static final long serialVersionUID = 4828906902143875942L;
    
    public InvalidVersionException() {
        super("Invalid Version Format: Need to consist of exactly 3 parts separated by a dash.");
    }
}
