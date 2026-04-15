// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.exceptions;

public class MissingSeparatorException extends VersionCheckerException
{
    private static final long serialVersionUID = 8366370192017020750L;
    
    public MissingSeparatorException() {
        super("Invalid Revision: Needs to match 'rv' followed by a natural number.");
    }
}
