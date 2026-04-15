// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.Intrinsics;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;

public enum AnnotationUseSiteTarget
{
    FIELD((String)null, 1, (DefaultConstructorMarker)null), 
    FILE((String)null, 1, (DefaultConstructorMarker)null), 
    PROPERTY((String)null, 1, (DefaultConstructorMarker)null), 
    PROPERTY_GETTER("get"), 
    PROPERTY_SETTER("set"), 
    RECEIVER((String)null, 1, (DefaultConstructorMarker)null), 
    CONSTRUCTOR_PARAMETER("param"), 
    SETTER_PARAMETER("setparam"), 
    PROPERTY_DELEGATE_FIELD("delegate");
    
    @NotNull
    private final String renderName;
    
    @NotNull
    public final String getRenderName() {
        return this.renderName;
    }
    
    private AnnotationUseSiteTarget(final String renderName) {
        AnnotationUseSiteTarget annotationUseSiteTarget = this;
        String renderName2 = renderName;
        if (renderName == null) {
            final String name = this.name();
            if (name == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String lowerCase = name.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            final String s = lowerCase;
            annotationUseSiteTarget = this;
            renderName2 = s;
        }
        annotationUseSiteTarget.renderName = renderName2;
    }
}
