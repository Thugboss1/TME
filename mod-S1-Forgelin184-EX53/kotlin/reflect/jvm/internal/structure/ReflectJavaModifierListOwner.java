// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.JavaVisibilities;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaModifierListOwner;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaModifierListOwner;", "isAbstract", "", "()Z", "isFinal", "isStatic", "modifiers", "", "getModifiers", "()I", "visibility", "Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;", "getVisibility", "()Lorg/jetbrains/kotlin/descriptors/Visibility;", "descriptors.runtime" })
public interface ReflectJavaModifierListOwner extends JavaModifierListOwner
{
    int getModifiers();
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isAbstract(final ReflectJavaModifierListOwner $this) {
            return Modifier.isAbstract($this.getModifiers());
        }
        
        public static boolean isStatic(final ReflectJavaModifierListOwner $this) {
            return Modifier.isStatic($this.getModifiers());
        }
        
        public static boolean isFinal(final ReflectJavaModifierListOwner $this) {
            return Modifier.isFinal($this.getModifiers());
        }
        
        @NotNull
        public static Visibility getVisibility(final ReflectJavaModifierListOwner $this) {
            final int modifiers = $this.getModifiers();
            final int n = 0;
            Visibility value;
            if (Modifier.isPublic(modifiers)) {
                Intrinsics.checkExpressionValueIsNotNull(value = Visibilities.PUBLIC, "Visibilities.PUBLIC");
            }
            else if (Modifier.isPrivate(modifiers)) {
                Intrinsics.checkExpressionValueIsNotNull(value = Visibilities.PRIVATE, "Visibilities.PRIVATE");
            }
            else if (Modifier.isProtected(modifiers)) {
                value = (Modifier.isStatic(modifiers) ? JavaVisibilities.PROTECTED_STATIC_VISIBILITY : JavaVisibilities.PROTECTED_AND_PACKAGE);
                Intrinsics.checkExpressionValueIsNotNull(value, "if (Modifier.isStatic(mo\u2026ies.PROTECTED_AND_PACKAGE");
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(value = JavaVisibilities.PACKAGE_VISIBILITY, "JavaVisibilities.PACKAGE_VISIBILITY");
            }
            return value;
        }
    }
}
