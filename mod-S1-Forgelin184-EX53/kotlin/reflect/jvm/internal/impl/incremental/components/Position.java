// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.incremental.components;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.io.Serializable;

public final class Position implements Serializable
{
    private final int line;
    private final int column;
    @NotNull
    private static final Position NO_POSITION;
    public static final Companion Companion;
    
    public Position(final int line, final int column) {
        this.line = line;
        this.column = column;
    }
    
    static {
        Companion = new Companion(null);
        NO_POSITION = new Position(-1, -1);
    }
    
    public static final /* synthetic */ Position access$getNO_POSITION$cp() {
        return Position.NO_POSITION;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Position(line=" + this.line + ", column=" + this.column + ")";
    }
    
    @Override
    public int hashCode() {
        return this.line * 31 + this.column;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof Position) {
                final Position position = (Position)o;
                if (this.line == position.line && this.column == position.column) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public static final class Companion
    {
        @NotNull
        public final Position getNO_POSITION() {
            return Position.access$getNO_POSITION$cp();
        }
        
        private Companion() {
        }
    }
}
