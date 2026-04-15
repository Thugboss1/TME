// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface SourceElement
{
    public static final SourceElement NO_SOURCE = new SourceElement() {
        @Override
        public String toString() {
            return "NO_SOURCE";
        }
        
        @NotNull
        @Override
        public SourceFile getContainingFile() {
            final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
            if (no_SOURCE_FILE == null) {
                $$$reportNull$$$0(0);
            }
            return no_SOURCE_FILE;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }
    };
    
    @NotNull
    SourceFile getContainingFile();
}
