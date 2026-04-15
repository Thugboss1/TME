// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;

public class InvalidSourceException extends InvalidExpressionException
{
    public InvalidSourceException(final String message) {
        super(message);
    }
    
    public InvalidSourceException(final String message, final Throwable cause) {
        super(message);
        this.initCause(cause);
    }
    
    public InvalidSourceException(final ResourceLocation loc, final String src, final Throwable cause) {
        this(loc + ":\n" + src, cause);
    }
}
