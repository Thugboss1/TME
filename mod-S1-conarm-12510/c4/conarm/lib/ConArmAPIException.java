// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib;

public class ConArmAPIException extends RuntimeException
{
    public ConArmAPIException(final String message) {
        super("[ConArm API] " + message);
    }
}
