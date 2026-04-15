// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

public class InvalidBuildException extends VersionCheckerException
{
    private static final long serialVersionUID = 3015432444672364991L;
    
    public InvalidBuildException() {
        super("Invalid Build: Needs to be a natural number.");
    }
}
