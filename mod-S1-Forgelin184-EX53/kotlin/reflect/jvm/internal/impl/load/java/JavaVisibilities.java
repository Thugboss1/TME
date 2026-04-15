// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

public class JavaVisibilities
{
    @NotNull
    public static final Visibility PACKAGE_VISIBILITY;
    @NotNull
    public static final Visibility PROTECTED_STATIC_VISIBILITY;
    @NotNull
    public static final Visibility PROTECTED_AND_PACKAGE;
    
    private static boolean isVisibleForProtectedAndPackage(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(0);
        }
        if (from == null) {
            $$$reportNull$$$0(1);
        }
        return areInSamePackage(DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(what), from) || Visibilities.PROTECTED.isVisible(receiver, what, from);
    }
    
    private static boolean areInSamePackage(@NotNull final DeclarationDescriptor first, @NotNull final DeclarationDescriptor second) {
        if (first == null) {
            $$$reportNull$$$0(2);
        }
        if (second == null) {
            $$$reportNull$$$0(3);
        }
        final PackageFragmentDescriptor whatPackage = DescriptorUtils.getParentOfType(first, PackageFragmentDescriptor.class, false);
        final PackageFragmentDescriptor fromPackage = DescriptorUtils.getParentOfType(second, PackageFragmentDescriptor.class, false);
        return fromPackage != null && whatPackage != null && whatPackage.getFqName().equals(fromPackage.getFqName());
    }
    
    static {
        PACKAGE_VISIBILITY = new Visibility("package", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return areInSamePackage(what, from);
            }
            
            @Override
            protected Integer compareTo(@NotNull final Visibility visibility) {
                if (visibility == null) {
                    $$$reportNull$$$0(2);
                }
                if (this == visibility) {
                    return 0;
                }
                if (Visibilities.isPrivate(visibility)) {
                    return 1;
                }
                return -1;
            }
            
            @NotNull
            @Override
            public String getDisplayName() {
                return "public/*package*/";
            }
            
            @NotNull
            @Override
            public Visibility normalize() {
                final Visibility protected1 = Visibilities.PROTECTED;
                if (protected1 == null) {
                    $$$reportNull$$$0(3);
                }
                return protected1;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 3;
                    case 3,  5 -> 2;
                }];
                switch (n) {
                    default: {
                        array[0] = "what";
                        break;
                    }
                    case 1: {
                        array[0] = "from";
                        break;
                    }
                    case 2: {
                        array[0] = "visibility";
                        break;
                    }
                    case 3:
                    case 5: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$1";
                        break;
                    }
                    case 4: {
                        array[0] = "classDescriptor";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$1";
                        break;
                    }
                    case 3: {
                        array[1] = "normalize";
                        break;
                    }
                    case 5: {
                        array[1] = "effectiveVisibility";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[2] = "isVisible";
                        break;
                    }
                    case 2: {
                        array[2] = "compareTo";
                        break;
                    }
                    case 3:
                    case 5: {
                        break;
                    }
                    case 4: {
                        array[2] = "effectiveVisibility";
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 3,  5 -> "@NotNull method %s.%s must not return null";
                }, array);
                throw switch (n) {
                    default -> new IllegalArgumentException(format);
                    case 3,  5 -> new IllegalStateException(format);
                };
            }
        };
        PROTECTED_STATIC_VISIBILITY = new Visibility("protected_static", true) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return isVisibleForProtectedAndPackage(receiver, what, from);
            }
            
            @NotNull
            @Override
            public String getDisplayName() {
                return "protected/*protected static*/";
            }
            
            @NotNull
            @Override
            public Visibility normalize() {
                final Visibility protected1 = Visibilities.PROTECTED;
                if (protected1 == null) {
                    $$$reportNull$$$0(2);
                }
                return protected1;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 3;
                    case 2 -> 2;
                }];
                switch (n) {
                    default: {
                        array[0] = "what";
                        break;
                    }
                    case 1: {
                        array[0] = "from";
                        break;
                    }
                    case 2: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$2";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$2";
                        break;
                    }
                    case 2: {
                        array[1] = "normalize";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[2] = "isVisible";
                        break;
                    }
                    case 2: {
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 2 -> "@NotNull method %s.%s must not return null";
                }, array);
                throw switch (n) {
                    default -> new IllegalArgumentException(format);
                    case 2 -> new IllegalStateException(format);
                };
            }
        };
        PROTECTED_AND_PACKAGE = new Visibility("protected_and_package", true) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return isVisibleForProtectedAndPackage(receiver, what, from);
            }
            
            @Override
            protected Integer compareTo(@NotNull final Visibility visibility) {
                if (visibility == null) {
                    $$$reportNull$$$0(2);
                }
                if (this == visibility) {
                    return 0;
                }
                if (visibility == Visibilities.INTERNAL) {
                    return null;
                }
                if (Visibilities.isPrivate(visibility)) {
                    return 1;
                }
                return -1;
            }
            
            @NotNull
            @Override
            public String getDisplayName() {
                return "protected/*protected and package*/";
            }
            
            @NotNull
            @Override
            public Visibility normalize() {
                final Visibility protected1 = Visibilities.PROTECTED;
                if (protected1 == null) {
                    $$$reportNull$$$0(3);
                }
                return protected1;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] array = new Object[switch (n) {
                    default -> 3;
                    case 3 -> 2;
                }];
                switch (n) {
                    default: {
                        array[0] = "what";
                        break;
                    }
                    case 1: {
                        array[0] = "from";
                        break;
                    }
                    case 2: {
                        array[0] = "visibility";
                        break;
                    }
                    case 3: {
                        array[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$3";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$3";
                        break;
                    }
                    case 3: {
                        array[1] = "normalize";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        array[2] = "isVisible";
                        break;
                    }
                    case 2: {
                        array[2] = "compareTo";
                        break;
                    }
                    case 3: {
                        break;
                    }
                }
                final String format = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 3 -> "@NotNull method %s.%s must not return null";
                }, array);
                throw switch (n) {
                    default -> new IllegalArgumentException(format);
                    case 3 -> new IllegalStateException(format);
                };
            }
        };
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "what";
                break;
            }
            case 1: {
                array[0] = "from";
                break;
            }
            case 2: {
                array[0] = "first";
                break;
            }
            case 3: {
                array[0] = "second";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities";
        switch (n) {
            default: {
                array[2] = "isVisibleForProtectedAndPackage";
                break;
            }
            case 2:
            case 3: {
                array[2] = "areInSamePackage";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
