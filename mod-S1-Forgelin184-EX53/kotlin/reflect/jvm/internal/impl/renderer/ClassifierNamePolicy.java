// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;

public interface ClassifierNamePolicy
{
    @NotNull
    String renderClassifier(@NotNull final ClassifierDescriptor p0, @NotNull final DescriptorRenderer p1);
    
    public static final class SHORT implements ClassifierNamePolicy
    {
        public static final SHORT INSTANCE;
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkParameterIsNotNull(classifier, "classifier");
            Intrinsics.checkParameterIsNotNull(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                final Name name = classifier.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "classifier.name");
                return renderer.renderName(name, false);
            }
            final ArrayList qualifiedNameElements = new ArrayList();
            DeclarationDescriptor current = classifier;
            do {
                qualifiedNameElements.add(current.getName());
                current = current.getContainingDeclaration();
            } while (current instanceof ClassDescriptor);
            return RenderingUtilsKt.renderFqName(CollectionsKt__ReversedViewsKt.asReversedMutable((List<Name>)qualifiedNameElements));
        }
        
        private SHORT() {
        }
        
        static {
            INSTANCE = new SHORT();
        }
    }
    
    public static final class FULLY_QUALIFIED implements ClassifierNamePolicy
    {
        public static final FULLY_QUALIFIED INSTANCE;
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkParameterIsNotNull(classifier, "classifier");
            Intrinsics.checkParameterIsNotNull(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                final Name name = classifier.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "classifier.name");
                return renderer.renderName(name, false);
            }
            final FqNameUnsafe fqName = DescriptorUtils.getFqName(classifier);
            Intrinsics.checkExpressionValueIsNotNull(fqName, "DescriptorUtils.getFqName(classifier)");
            return renderer.renderFqName(fqName);
        }
        
        private FULLY_QUALIFIED() {
        }
        
        static {
            INSTANCE = new FULLY_QUALIFIED();
        }
    }
    
    public static final class SOURCE_CODE_QUALIFIED implements ClassifierNamePolicy
    {
        public static final SOURCE_CODE_QUALIFIED INSTANCE;
        
        @NotNull
        @Override
        public String renderClassifier(@NotNull final ClassifierDescriptor classifier, @NotNull final DescriptorRenderer renderer) {
            Intrinsics.checkParameterIsNotNull(classifier, "classifier");
            Intrinsics.checkParameterIsNotNull(renderer, "renderer");
            return this.qualifiedNameForSourceCode(classifier);
        }
        
        private final String qualifiedNameForSourceCode(final ClassifierDescriptor descriptor) {
            final Name name = descriptor.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.name");
            final String nameString = RenderingUtilsKt.render(name);
            if (descriptor instanceof TypeParameterDescriptor) {
                return nameString;
            }
            final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
            Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "descriptor.containingDeclaration");
            final String qualifier = this.qualifierName(containingDeclaration);
            return (qualifier != null && (Intrinsics.areEqual(qualifier, "") ^ true)) ? (qualifier + "." + nameString) : nameString;
        }
        
        private final String qualifierName(final DeclarationDescriptor descriptor) {
            String s;
            if (descriptor instanceof ClassDescriptor) {
                s = this.qualifiedNameForSourceCode((ClassifierDescriptor)descriptor);
            }
            else if (descriptor instanceof PackageFragmentDescriptor) {
                final FqNameUnsafe unsafe = ((PackageFragmentDescriptor)descriptor).getFqName().toUnsafe();
                Intrinsics.checkExpressionValueIsNotNull(unsafe, "descriptor.fqName.toUnsafe()");
                s = RenderingUtilsKt.render(unsafe);
            }
            else {
                s = null;
            }
            return s;
        }
        
        private SOURCE_CODE_QUALIFIED() {
        }
        
        static {
            INSTANCE = new SOURCE_CODE_QUALIFIED();
        }
    }
}
