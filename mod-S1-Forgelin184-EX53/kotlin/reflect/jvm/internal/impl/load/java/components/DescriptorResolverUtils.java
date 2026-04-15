// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DescriptorResolverUtils
{
    @NotNull
    public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForNonStaticMembers(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter) {
        if (name == null) {
            $$$reportNull$$$0(0);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(1);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(2);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(4);
        }
        return resolveOverrides(name, membersFromSupertypes, membersFromCurrent, classDescriptor, errorReporter, false);
    }
    
    @NotNull
    public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForStaticMembers(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter) {
        if (name == null) {
            $$$reportNull$$$0(5);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(6);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(7);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(8);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(9);
        }
        return resolveOverrides(name, membersFromSupertypes, membersFromCurrent, classDescriptor, errorReporter, true);
    }
    
    @NotNull
    private static <D extends CallableMemberDescriptor> Collection<D> resolveOverrides(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter, final boolean isStaticContext) {
        if (name == null) {
            $$$reportNull$$$0(10);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(11);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(12);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(14);
        }
        final Set<D> result = new LinkedHashSet<D>();
        OverridingUtil.generateOverridesInFunctionGroup(name, membersFromSupertypes, membersFromCurrent, classDescriptor, new NonReportingOverrideStrategy() {
            @Override
            public void addFakeOverride(@NotNull final CallableMemberDescriptor fakeOverride) {
                if (fakeOverride == null) {
                    $$$reportNull$$$0(0);
                }
                OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, new Function1<CallableMemberDescriptor, Unit>() {
                    @Override
                    public Unit invoke(@NotNull final CallableMemberDescriptor descriptor) {
                        if (descriptor == null) {
                            $$$reportNull$$$0(0);
                        }
                        errorReporter.reportCannotInferVisibility(descriptor);
                        return Unit.INSTANCE;
                    }
                    
                    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
                    }
                });
                result.add(fakeOverride);
            }
            
            public void conflict(@NotNull final CallableMemberDescriptor fromSuper, @NotNull final CallableMemberDescriptor fromCurrent) {
                if (fromSuper == null) {
                    $$$reportNull$$$0(1);
                }
                if (fromCurrent == null) {
                    $$$reportNull$$$0(2);
                }
            }
            
            @Override
            public void setOverriddenDescriptors(@NotNull final CallableMemberDescriptor member, @NotNull final Collection<? extends CallableMemberDescriptor> overridden) {
                if (member == null) {
                    $$$reportNull$$$0(3);
                }
                if (overridden == null) {
                    $$$reportNull$$$0(4);
                }
                if (isStaticContext && member.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    return;
                }
                super.setOverriddenDescriptors(member, overridden);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] array = new Object[3];
                switch (n) {
                    default: {
                        array[0] = "fakeOverride";
                        break;
                    }
                    case 1: {
                        array[0] = "fromSuper";
                        break;
                    }
                    case 2: {
                        array[0] = "fromCurrent";
                        break;
                    }
                    case 3: {
                        array[0] = "member";
                        break;
                    }
                    case 4: {
                        array[0] = "overridden";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
                switch (n) {
                    default: {
                        array[2] = "addFakeOverride";
                        break;
                    }
                    case 1:
                    case 2: {
                        array[2] = "conflict";
                        break;
                    }
                    case 3:
                    case 4: {
                        array[2] = "setOverriddenDescriptors";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(s, array));
            }
        });
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(15);
        }
        return set;
    }
    
    @Nullable
    public static ValueParameterDescriptor getAnnotationParameterByName(@NotNull final Name name, @NotNull final ClassDescriptor annotationClass) {
        if (name == null) {
            $$$reportNull$$$0(16);
        }
        if (annotationClass == null) {
            $$$reportNull$$$0(17);
        }
        final Collection<ClassConstructorDescriptor> constructors = annotationClass.getConstructors();
        if (constructors.size() != 1) {
            return null;
        }
        for (final ValueParameterDescriptor parameter : constructors.iterator().next().getValueParameters()) {
            if (parameter.getName().equals(name)) {
                return parameter;
            }
        }
        return null;
    }
    
    public static boolean isObjectMethodInInterface(@NotNull final JavaMember member) {
        if (member == null) {
            $$$reportNull$$$0(18);
        }
        return member.getContainingClass().isInterface() && member instanceof JavaMethod && isObjectMethod((JavaMethod)member);
    }
    
    private static boolean isObjectMethod(@NotNull final JavaMethod method) {
        if (method == null) {
            $$$reportNull$$$0(19);
        }
        final String name = method.getName().asString();
        if (name.equals("toString") || name.equals("hashCode")) {
            return method.getValueParameters().isEmpty();
        }
        return name.equals("equals") && isMethodWithOneObjectParameter(method);
    }
    
    private static boolean isMethodWithOneObjectParameter(@NotNull final JavaMethod method) {
        if (method == null) {
            $$$reportNull$$$0(20);
        }
        final List<JavaValueParameter> parameters = method.getValueParameters();
        if (parameters.size() == 1) {
            final JavaType type = parameters.get(0).getType();
            if (type instanceof JavaClassifierType) {
                final JavaClassifier classifier = ((JavaClassifierType)type).getClassifier();
                if (classifier instanceof JavaClass) {
                    final FqName classFqName = ((JavaClass)classifier).getFqName();
                    return classFqName != null && classFqName.asString().equals("java.lang.Object");
                }
            }
        }
        return false;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 15 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "name";
                break;
            }
            case 1:
            case 6:
            case 11: {
                array[0] = "membersFromSupertypes";
                break;
            }
            case 2:
            case 7:
            case 12: {
                array[0] = "membersFromCurrent";
                break;
            }
            case 3:
            case 8:
            case 13: {
                array[0] = "classDescriptor";
                break;
            }
            case 4:
            case 9:
            case 14: {
                array[0] = "errorReporter";
                break;
            }
            case 15: {
                array[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 17: {
                array[0] = "annotationClass";
                break;
            }
            case 18: {
                array[0] = "member";
                break;
            }
            case 19:
            case 20: {
                array[0] = "method";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 15: {
                array[1] = "resolveOverrides";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "resolveOverridesForNonStaticMembers";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9: {
                array[2] = "resolveOverridesForStaticMembers";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14: {
                array[2] = "resolveOverrides";
                break;
            }
            case 15: {
                break;
            }
            case 16:
            case 17: {
                array[2] = "getAnnotationParameterByName";
                break;
            }
            case 18: {
                array[2] = "isObjectMethodInInterface";
                break;
            }
            case 19: {
                array[2] = "isObjectMethod";
                break;
            }
            case 20: {
                array[2] = "isMethodWithOneObjectParameter";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 15 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 15 -> new IllegalStateException(format);
        };
    }
}
