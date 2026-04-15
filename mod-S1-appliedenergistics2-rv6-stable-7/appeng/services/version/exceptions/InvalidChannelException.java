// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

public class InvalidChannelException extends VersionCheckerException
{
    private static final long serialVersionUID = -1306378515002341620L;
    
    public InvalidChannelException() {
        super("Invalid Channel: Needs to be one of the following values; alpha, beta, or stable.");
    }
}
