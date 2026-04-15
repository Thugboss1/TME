// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class Visibilities
{
    @NotNull
    public static final Visibility PRIVATE;
    @NotNull
    public static final Visibility PRIVATE_TO_THIS;
    @NotNull
    public static final Visibility PROTECTED;
    @NotNull
    public static final Visibility INTERNAL;
    @NotNull
    public static final Visibility PUBLIC;
    @NotNull
    public static final Visibility LOCAL;
    @NotNull
    public static final Visibility INHERITED;
    @NotNull
    public static final Visibility INVISIBLE_FAKE;
    @NotNull
    public static final Visibility UNKNOWN;
    public static final Set<Visibility> INVISIBLE_FROM_OTHER_MODULES;
    private static final Map<Visibility, Integer> ORDERED_VISIBILITIES;
    public static final Visibility DEFAULT_VISIBILITY;
    private static final ReceiverValue IRRELEVANT_RECEIVER;
    public static final ReceiverValue ALWAYS_SUITABLE_RECEIVER;
    @Deprecated
    public static final ReceiverValue FALSE_IF_PROTECTED;
    @NotNull
    private static final ModuleVisibilityHelper MODULE_VISIBILITY_HELPER;
    
    public static boolean isVisibleIgnoringReceiver(@NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(2);
        }
        if (from == null) {
            $$$reportNull$$$0(3);
        }
        return findInvisibleMember(Visibilities.ALWAYS_SUITABLE_RECEIVER, what, from) == null;
    }
    
    public static boolean inSameFile(@NotNull final DeclarationDescriptor what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(6);
        }
        if (from == null) {
            $$$reportNull$$$0(7);
        }
        final SourceFile fromContainingFile = DescriptorUtils.getContainingSourceFile(from);
        return fromContainingFile != SourceFile.NO_SOURCE_FILE && fromContainingFile.equals(DescriptorUtils.getContainingSourceFile(what));
    }
    
    @Nullable
    public static DeclarationDescriptorWithVisibility findInvisibleMember(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(8);
        }
        if (from == null) {
            $$$reportNull$$$0(9);
        }
        for (DeclarationDescriptorWithVisibility parent = (DeclarationDescriptorWithVisibility)what.getOriginal(); parent != null && parent.getVisibility() != Visibilities.LOCAL; parent = DescriptorUtils.getParentOfType(parent, DeclarationDescriptorWithVisibility.class)) {
            if (!parent.getVisibility().isVisible(receiver, parent, from)) {
                return parent;
            }
        }
        if (what instanceof TypeAliasConstructorDescriptor) {
            final DeclarationDescriptorWithVisibility invisibleUnderlying = findInvisibleMember(receiver, ((TypeAliasConstructorDescriptor)what).getUnderlyingConstructorDescriptor(), from);
            if (invisibleUnderlying != null) {
                return invisibleUnderlying;
            }
        }
        return null;
    }
    
    @Nullable
    static Integer compareLocal(@NotNull final Visibility first, @NotNull final Visibility second) {
        if (first == null) {
            $$$reportNull$$$0(10);
        }
        if (second == null) {
            $$$reportNull$$$0(11);
        }
        if (first == second) {
            return 0;
        }
        final Integer firstIndex = Visibilities.ORDERED_VISIBILITIES.get(first);
        final Integer secondIndex = Visibilities.ORDERED_VISIBILITIES.get(second);
        if (firstIndex == null || secondIndex == null || firstIndex.equals(secondIndex)) {
            return null;
        }
        return firstIndex - secondIndex;
    }
    
    @Nullable
    public static Integer compare(@NotNull final Visibility first, @NotNull final Visibility second) {
        if (first == null) {
            $$$reportNull$$$0(12);
        }
        if (second == null) {
            $$$reportNull$$$0(13);
        }
        final Integer result = first.compareTo(second);
        if (result != null) {
            return result;
        }
        final Integer oppositeResult = second.compareTo(first);
        if (oppositeResult != null) {
            return -oppositeResult;
        }
        return null;
    }
    
    public static boolean isPrivate(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(14);
        }
        return visibility == Visibilities.PRIVATE || visibility == Visibilities.PRIVATE_TO_THIS;
    }
    
    static {
        PRIVATE = new Visibility("private", false) {
            private boolean hasContainingSourceFile(@NotNull final DeclarationDescriptor descriptor) {
                if (descriptor == null) {
                    $$$reportNull$$$0(0);
                }
                return DescriptorUtils.getContainingSourceFile(descriptor) != SourceFile.NO_SOURCE_FILE;
            }
            
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(1);
                }
                if (from == null) {
                    $$$reportNull$$$0(2);
                }
                if (DescriptorUtils.isTopLevelDeclaration(what) && this.hasContainingSourceFile(from)) {
                    return Visibilities.inSameFile(what, from);
                }
                if (what instanceof ConstructorDescriptor) {
                    final ClassifierDescriptorWithTypeParameters classDescriptor = ((ConstructorDescriptor)what).getContainingDeclaration();
                    if (DescriptorUtils.isSealedClass(classDescriptor) && DescriptorUtils.isTopLevelDeclaration(classDescriptor) && from instanceof ConstructorDescriptor && DescriptorUtils.isTopLevelDeclaration(from.getContainingDeclaration()) && Visibilities.inSameFile(what, from)) {
                        return true;
                    }
                }
                DeclarationDescriptor parent = what;
                while (parent != null) {
                    parent = parent.getContainingDeclaration();
                    if ((parent instanceof ClassDescriptor && !DescriptorUtils.isCompanionObject(parent)) || parent instanceof PackageFragmentDescriptor) {
                        break;
                    }
                }
                if (parent == null) {
                    return false;
                }
                for (DeclarationDescriptor fromParent = from; fromParent != null; fromParent = fromParent.getContainingDeclaration()) {
                    if (parent == fromParent) {
                        return true;
                    }
                    if (fromParent instanceof PackageFragmentDescriptor) {
                        return parent instanceof PackageFragmentDescriptor && ((PackageFragmentDescriptor)parent).getFqName().equals(((PackageFragmentDescriptor)fromParent).getFqName()) && DescriptorUtils.areInSameModule(fromParent, parent);
                    }
                }
                return false;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] array = new Object[3];
                switch (n) {
                    default: {
                        array[0] = "descriptor";
                        break;
                    }
                    case 1: {
                        array[0] = "what";
                        break;
                    }
                    case 2: {
                        array[0] = "from";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$1";
                switch (n) {
                    default: {
                        array[2] = "hasContainingSourceFile";
                        break;
                    }
                    case 1:
                    case 2: {
                        array[2] = "isVisible";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        PRIVATE_TO_THIS = new Visibility("private_to_this", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue thisObject, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                if (Visibilities.PRIVATE.isVisible(thisObject, what, from)) {
                    if (thisObject == Visibilities.ALWAYS_SUITABLE_RECEIVER) {
                        return true;
                    }
                    if (thisObject == Visibilities.IRRELEVANT_RECEIVER) {
                        return false;
                    }
                    final DeclarationDescriptor classDescriptor = DescriptorUtils.getParentOfType(what, ClassDescriptor.class);
                    if (classDescriptor != null && thisObject instanceof ThisClassReceiver) {
                        return ((ThisClassReceiver)thisObject).getClassDescriptor().getOriginal().equals(classDescriptor.getOriginal());
                    }
                }
                return false;
            }
            
            @NotNull
            @Override
            public String getDisplayName() {
                return "private/*private to this*/";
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$2";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        PROTECTED = new Visibility("protected", true) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                final ClassDescriptor givenDescriptorContainingClass = DescriptorUtils.getParentOfType(what, ClassDescriptor.class);
                final ClassDescriptor fromClass = DescriptorUtils.getParentOfType(from, ClassDescriptor.class, false);
                if (fromClass == null) {
                    return false;
                }
                if (givenDescriptorContainingClass != null && DescriptorUtils.isCompanionObject(givenDescriptorContainingClass)) {
                    final ClassDescriptor companionOwner = DescriptorUtils.getParentOfType(givenDescriptorContainingClass, ClassDescriptor.class);
                    if (companionOwner != null && DescriptorUtils.isSubclass(fromClass, companionOwner)) {
                        return true;
                    }
                }
                final DeclarationDescriptorWithVisibility whatDeclaration = DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(what);
                final ClassDescriptor classDescriptor = DescriptorUtils.getParentOfType(whatDeclaration, ClassDescriptor.class);
                return classDescriptor != null && ((DescriptorUtils.isSubclass(fromClass, classDescriptor) && this.doesReceiverFitForProtectedVisibility(receiver, whatDeclaration, fromClass)) || this.isVisible(receiver, what, fromClass.getContainingDeclaration()));
            }
            
            private boolean doesReceiverFitForProtectedVisibility(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility whatDeclaration, @NotNull final ClassDescriptor fromClass) {
                if (whatDeclaration == null) {
                    $$$reportNull$$$0(2);
                }
                if (fromClass == null) {
                    $$$reportNull$$$0(3);
                }
                if (receiver == Visibilities.FALSE_IF_PROTECTED) {
                    return false;
                }
                if (!(whatDeclaration instanceof CallableMemberDescriptor)) {
                    return true;
                }
                if (whatDeclaration instanceof ConstructorDescriptor) {
                    return true;
                }
                if (receiver == Visibilities.ALWAYS_SUITABLE_RECEIVER) {
                    return true;
                }
                if (receiver == Visibilities.IRRELEVANT_RECEIVER || receiver == null) {
                    return false;
                }
                final KotlinType actualReceiverType = (receiver instanceof SuperCallReceiverValue) ? ((SuperCallReceiverValue)receiver).getThisType() : receiver.getType();
                return DescriptorUtils.isSubtypeOfClass(actualReceiverType, fromClass) || DynamicTypesKt.isDynamic(actualReceiverType);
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
                        array[0] = "whatDeclaration";
                        break;
                    }
                    case 3: {
                        array[0] = "fromClass";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$3";
                switch (n) {
                    default: {
                        array[2] = "isVisible";
                        break;
                    }
                    case 2:
                    case 3: {
                        array[2] = "doesReceiverFitForProtectedVisibility";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        INTERNAL = new Visibility("internal", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                final ModuleDescriptor whatModule = DescriptorUtils.getContainingModule(what);
                final ModuleDescriptor fromModule = DescriptorUtils.getContainingModule(from);
                return fromModule.shouldSeeInternalsOf(whatModule) && Visibilities.MODULE_VISIBILITY_HELPER.isInFriendModule(what, from);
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$4";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        PUBLIC = new Visibility("public", true) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return true;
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$5";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        LOCAL = new Visibility("local", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$6";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        INHERITED = new Visibility("inherited", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                throw new IllegalStateException("Visibility is unknown yet");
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$7";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        INVISIBLE_FAKE = new Visibility("invisible_fake", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return false;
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$8";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        UNKNOWN = new Visibility("unknown", false) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return false;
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
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$9";
                array[2] = "isVisible";
                throw new IllegalArgumentException(String.format(s, array));
            }
        };
        INVISIBLE_FROM_OTHER_MODULES = Collections.unmodifiableSet((Set<? extends Visibility>)SetsKt__SetsKt.setOf((T[])new Visibility[] { Visibilities.PRIVATE, Visibilities.PRIVATE_TO_THIS, Visibilities.INTERNAL, Visibilities.LOCAL }));
        final Map<Visibility, Integer> visibilities = (Map<Visibility, Integer>)CollectionsKt.newHashMapWithExpectedSize(4);
        visibilities.put(Visibilities.PRIVATE_TO_THIS, 0);
        visibilities.put(Visibilities.PRIVATE, 0);
        visibilities.put(Visibilities.INTERNAL, 1);
        visibilities.put(Visibilities.PROTECTED, 1);
        visibilities.put(Visibilities.PUBLIC, 2);
        ORDERED_VISIBILITIES = Collections.unmodifiableMap((Map<? extends Visibility, ? extends Integer>)visibilities);
        DEFAULT_VISIBILITY = Visibilities.PUBLIC;
        IRRELEVANT_RECEIVER = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        ALWAYS_SUITABLE_RECEIVER = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        FALSE_IF_PROTECTED = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        final Iterator<ModuleVisibilityHelper> iterator = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        MODULE_VISIBILITY_HELPER = (iterator.hasNext() ? iterator.next() : ModuleVisibilityHelper.EMPTY.INSTANCE);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "what";
                break;
            }
            case 1:
            case 3:
            case 5:
            case 7:
            case 9: {
                array[0] = "from";
                break;
            }
            case 10:
            case 12: {
                array[0] = "first";
                break;
            }
            case 11:
            case 13: {
                array[0] = "second";
                break;
            }
            case 14: {
                array[0] = "visibility";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities";
        switch (n) {
            default: {
                array[2] = "isVisible";
                break;
            }
            case 2:
            case 3: {
                array[2] = "isVisibleIgnoringReceiver";
                break;
            }
            case 4:
            case 5: {
                array[2] = "isVisibleWithAnyReceiver";
                break;
            }
            case 6:
            case 7: {
                array[2] = "inSameFile";
                break;
            }
            case 8:
            case 9: {
                array[2] = "findInvisibleMember";
                break;
            }
            case 10:
            case 11: {
                array[2] = "compareLocal";
                break;
            }
            case 12:
            case 13: {
                array[2] = "compare";
                break;
            }
            case 14: {
                array[2] = "isPrivate";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
