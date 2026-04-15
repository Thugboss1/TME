// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Comparator;

public class MemberComparator implements Comparator<DeclarationDescriptor>
{
    public static final MemberComparator INSTANCE;
    private static final DescriptorRenderer RENDERER;
    
    private MemberComparator() {
    }
    
    @Override
    public int compare(final DeclarationDescriptor o1, final DeclarationDescriptor o2) {
        final Integer typeAndNameCompareResult = compareInternal(o1, o2);
        if (typeAndNameCompareResult != null) {
            return typeAndNameCompareResult;
        }
        if (o1 instanceof TypeAliasDescriptor && o2 instanceof TypeAliasDescriptor) {
            final TypeAliasDescriptor ta1 = (TypeAliasDescriptor)o1;
            final TypeAliasDescriptor ta2 = (TypeAliasDescriptor)o2;
            final String r1 = MemberComparator.RENDERER.renderType(ta1.getUnderlyingType());
            final String r2 = MemberComparator.RENDERER.renderType(ta2.getUnderlyingType());
            final int underlyingTypesCompareTo = r1.compareTo(r2);
            if (underlyingTypesCompareTo != 0) {
                return underlyingTypesCompareTo;
            }
        }
        else if (o1 instanceof CallableDescriptor && o2 instanceof CallableDescriptor) {
            final CallableDescriptor c1 = (CallableDescriptor)o1;
            final CallableDescriptor c2 = (CallableDescriptor)o2;
            final ReceiverParameterDescriptor c1ReceiverParameter = c1.getExtensionReceiverParameter();
            final ReceiverParameterDescriptor c2ReceiverParameter = c2.getExtensionReceiverParameter();
            assert c1ReceiverParameter != null == (c2ReceiverParameter != null);
            if (c1ReceiverParameter != null) {
                final String r3 = MemberComparator.RENDERER.renderType(c1ReceiverParameter.getType());
                final String r4 = MemberComparator.RENDERER.renderType(c2ReceiverParameter.getType());
                final int receiversCompareTo = r3.compareTo(r4);
                if (receiversCompareTo != 0) {
                    return receiversCompareTo;
                }
            }
            final List<ValueParameterDescriptor> c1ValueParameters = c1.getValueParameters();
            final List<ValueParameterDescriptor> c2ValueParameters = c2.getValueParameters();
            for (int i = 0; i < Math.min(c1ValueParameters.size(), c2ValueParameters.size()); ++i) {
                final String p1 = MemberComparator.RENDERER.renderType(c1ValueParameters.get(i).getType());
                final String p2 = MemberComparator.RENDERER.renderType(c2ValueParameters.get(i).getType());
                final int parametersCompareTo = p1.compareTo(p2);
                if (parametersCompareTo != 0) {
                    return parametersCompareTo;
                }
            }
            final int valueParametersNumberCompareTo = c1ValueParameters.size() - c2ValueParameters.size();
            if (valueParametersNumberCompareTo != 0) {
                return valueParametersNumberCompareTo;
            }
            final List<TypeParameterDescriptor> c1TypeParameters = c1.getTypeParameters();
            final List<TypeParameterDescriptor> c2TypeParameters = c2.getTypeParameters();
            for (int j = 0; j < Math.min(c1TypeParameters.size(), c2TypeParameters.size()); ++j) {
                final List<KotlinType> c1Bounds = c1TypeParameters.get(j).getUpperBounds();
                final List<KotlinType> c2Bounds = c2TypeParameters.get(j).getUpperBounds();
                final int boundsCountCompareTo = c1Bounds.size() - c2Bounds.size();
                if (boundsCountCompareTo != 0) {
                    return boundsCountCompareTo;
                }
                for (int k = 0; k < c1Bounds.size(); ++k) {
                    final String b1 = MemberComparator.RENDERER.renderType(c1Bounds.get(k));
                    final String b2 = MemberComparator.RENDERER.renderType(c2Bounds.get(k));
                    final int boundCompareTo = b1.compareTo(b2);
                    if (boundCompareTo != 0) {
                        return boundCompareTo;
                    }
                }
            }
            final int typeParametersCompareTo = c1TypeParameters.size() - c2TypeParameters.size();
            if (typeParametersCompareTo != 0) {
                return typeParametersCompareTo;
            }
            if (c1 instanceof CallableMemberDescriptor && c2 instanceof CallableMemberDescriptor) {
                final CallableMemberDescriptor.Kind c1Kind = ((CallableMemberDescriptor)c1).getKind();
                final CallableMemberDescriptor.Kind c2Kind = ((CallableMemberDescriptor)c2).getKind();
                final int kindsCompareTo = c1Kind.ordinal() - c2Kind.ordinal();
                if (kindsCompareTo != 0) {
                    return kindsCompareTo;
                }
            }
        }
        else {
            if (!(o1 instanceof ClassDescriptor) || !(o2 instanceof ClassDescriptor)) {
                throw new AssertionError((Object)String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", o1, o1.getClass(), o2, o2.getClass()));
            }
            final ClassDescriptor class1 = (ClassDescriptor)o1;
            final ClassDescriptor class2 = (ClassDescriptor)o2;
            if (class1.getKind().ordinal() != class2.getKind().ordinal()) {
                return class1.getKind().ordinal() - class2.getKind().ordinal();
            }
            if (class1.isCompanionObject() != class2.isCompanionObject()) {
                return class1.isCompanionObject() ? 1 : -1;
            }
        }
        final int renderDiff = MemberComparator.RENDERER.render(o1).compareTo(MemberComparator.RENDERER.render(o2));
        if (renderDiff != 0) {
            return renderDiff;
        }
        final Name firstModuleName = DescriptorUtils.getContainingModule(o1).getName();
        final Name secondModuleName = DescriptorUtils.getContainingModule(o2).getName();
        return firstModuleName.compareTo(secondModuleName);
    }
    
    static {
        INSTANCE = new MemberComparator();
        RENDERER = DescriptorRenderer.Companion.withOptions(new Function1<DescriptorRendererOptions, Unit>() {
            @Override
            public Unit invoke(final DescriptorRendererOptions options) {
                options.setWithDefinedIn(false);
                options.setVerbose(true);
                options.setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
                options.setModifiers(DescriptorRendererModifier.ALL);
                return Unit.INSTANCE;
            }
        });
    }
    
    public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor>
    {
        public static final NameAndTypeMemberComparator INSTANCE;
        
        private NameAndTypeMemberComparator() {
        }
        
        private static int getDeclarationPriority(final DeclarationDescriptor descriptor) {
            if (DescriptorUtils.isEnumEntry(descriptor)) {
                return 8;
            }
            if (descriptor instanceof ConstructorDescriptor) {
                return 7;
            }
            if (descriptor instanceof PropertyDescriptor) {
                if (((PropertyDescriptor)descriptor).getExtensionReceiverParameter() == null) {
                    return 6;
                }
                return 5;
            }
            else if (descriptor instanceof FunctionDescriptor) {
                if (((FunctionDescriptor)descriptor).getExtensionReceiverParameter() == null) {
                    return 4;
                }
                return 3;
            }
            else {
                if (descriptor instanceof ClassDescriptor) {
                    return 2;
                }
                if (descriptor instanceof TypeAliasDescriptor) {
                    return 1;
                }
                return 0;
            }
        }
        
        @Override
        public int compare(final DeclarationDescriptor o1, final DeclarationDescriptor o2) {
            final Integer compareInternal = compareInternal(o1, o2);
            return (compareInternal != null) ? compareInternal : 0;
        }
        
        @Nullable
        private static Integer compareInternal(final DeclarationDescriptor o1, final DeclarationDescriptor o2) {
            final int prioritiesCompareTo = getDeclarationPriority(o2) - getDeclarationPriority(o1);
            if (prioritiesCompareTo != 0) {
                return prioritiesCompareTo;
            }
            if (DescriptorUtils.isEnumEntry(o1) && DescriptorUtils.isEnumEntry(o2)) {
                return 0;
            }
            final int namesCompareTo = o1.getName().compareTo(o2.getName());
            if (namesCompareTo != 0) {
                return namesCompareTo;
            }
            return null;
        }
        
        static {
            INSTANCE = new NameAndTypeMemberComparator();
        }
    }
}
