// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayDeque;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;

public final class AbstractTypeChecker
{
    @JvmField
    public static boolean RUN_SLOW_ASSERTIONS;
    public static final AbstractTypeChecker INSTANCE;
    
    public final boolean isSubtypeOf(@NotNull final AbstractTypeCheckerContext context, @NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return subType == superType || this.completeIsSubTypeOf(context, context.prepareType(subType), context.prepareType(superType));
    }
    
    public final boolean equalTypes(@NotNull final AbstractTypeCheckerContext context, @NotNull final KotlinTypeMarker a, @NotNull final KotlinTypeMarker b) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        final AbstractTypeCheckerContext $this$with = context;
        final int n = 0;
        if (a == b) {
            return true;
        }
        if (AbstractTypeChecker.INSTANCE.isCommonDenotableType($this$with, a) && AbstractTypeChecker.INSTANCE.isCommonDenotableType($this$with, b)) {
            final SimpleTypeMarker simpleA = $this$with.lowerBoundIfFlexible(a);
            if (!$this$with.areEqualTypeConstructors($this$with.typeConstructor(a), $this$with.typeConstructor(b))) {
                return false;
            }
            if ($this$with.argumentsCount(simpleA) == 0) {
                return $this$with.hasFlexibleNullability(a) || $this$with.hasFlexibleNullability(b) || $this$with.isMarkedNullable(simpleA) == $this$with.isMarkedNullable($this$with.lowerBoundIfFlexible(b));
            }
        }
        return AbstractTypeChecker.INSTANCE.isSubtypeOf(context, a, b) && AbstractTypeChecker.INSTANCE.isSubtypeOf(context, b, a);
    }
    
    private final boolean completeIsSubTypeOf(@NotNull final AbstractTypeCheckerContext $this$completeIsSubTypeOf, final KotlinTypeMarker subType, final KotlinTypeMarker superType) {
        final Boolean checkSubtypeForSpecialCases = this.checkSubtypeForSpecialCases($this$completeIsSubTypeOf, $this$completeIsSubTypeOf.lowerBoundIfFlexible(subType), $this$completeIsSubTypeOf.upperBoundIfFlexible(superType));
        if (checkSubtypeForSpecialCases != null) {
            final boolean it = checkSubtypeForSpecialCases;
            final int n = 0;
            $this$completeIsSubTypeOf.addSubtypeConstraint(subType, superType);
            return it;
        }
        final Boolean addSubtypeConstraint = $this$completeIsSubTypeOf.addSubtypeConstraint(subType, superType);
        if (addSubtypeConstraint != null) {
            final boolean it = addSubtypeConstraint;
            final int n2 = 0;
            return it;
        }
        return this.isSubtypeOfForSingleClassifierType($this$completeIsSubTypeOf, $this$completeIsSubTypeOf.lowerBoundIfFlexible(subType), $this$completeIsSubTypeOf.upperBoundIfFlexible(superType));
    }
    
    private final Boolean checkSubtypeForIntegerLiteralType(@NotNull final AbstractTypeCheckerContext $this$checkSubtypeForIntegerLiteralType, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        if (!$this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(subType) && !$this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(superType)) {
            return null;
        }
        final AbstractTypeChecker$checkSubtypeForIntegerLiteralType.AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1 $fun$typeInIntegerLiteralType$1 = new AbstractTypeChecker$checkSubtypeForIntegerLiteralType.AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1($this$checkSubtypeForIntegerLiteralType);
        if ($this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(subType) && $this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(superType)) {
            return true;
        }
        if ($this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(subType)) {
            if ($fun$typeInIntegerLiteralType$1.invoke(subType, superType)) {
                return true;
            }
        }
        else if ($this$checkSubtypeForIntegerLiteralType.isIntegerLiteralType(superType) && $fun$typeInIntegerLiteralType$1.invoke(superType, subType)) {
            return true;
        }
        return null;
    }
    
    private final boolean hasNothingSupertype(@NotNull final AbstractTypeCheckerContext $this$hasNothingSupertype, final SimpleTypeMarker type) {
        final TypeConstructorMarker typeConstructor = $this$hasNothingSupertype.typeConstructor(type);
        if ($this$hasNothingSupertype.isClassTypeConstructor(typeConstructor)) {
            return $this$hasNothingSupertype.isNothingConstructor(typeConstructor);
        }
        final AbstractTypeCheckerContext this_$iv = $this$hasNothingSupertype;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = type;
        int n = 0;
        boolean b;
        if ($this$hasNothingSupertype.isNothingConstructor($this$hasNothingSupertype.typeConstructor(it))) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            if (supertypesDeque == null) {
                Intrinsics.throwNpe();
            }
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            if (supertypesSet == null) {
                Intrinsics.throwNpe();
            }
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(type);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                final SimpleTypeMarker value = current$iv;
                Intrinsics.checkExpressionValueIsNotNull(value, "current");
                if (!set.add(value)) {
                    continue;
                }
                it = current$iv;
                final int n2 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy it$iv = $this$hasNothingSupertype.isClassType(it) ? AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE : ((AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE);
                final int n3 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy = (Intrinsics.areEqual(it$iv, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true) ? it$iv : null;
                if (supertypesPolicy == null) {
                    continue;
                }
                final AbstractTypeCheckerContext.SupertypesPolicy policy$iv = supertypesPolicy;
                for (final KotlinTypeMarker supertype$iv : this_$iv.supertypes(this_$iv.typeConstructor(current$iv))) {
                    final SimpleTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                    n = 0;
                    if ($this$hasNothingSupertype.isNothingConstructor($this$hasNothingSupertype.typeConstructor(it))) {
                        this_$iv.clear();
                        b = true;
                        return b;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    private final boolean isSubtypeOfForSingleClassifierType(@NotNull final AbstractTypeCheckerContext $this$isSubtypeOfForSingleClassifierType, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ifeq            174
        //     6: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //     7: aload_2         /* subType */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isSingleClassifierType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    11: ifne            37
        //    14: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //    15: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //    16: aload_2         /* subType */
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isIntersection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    23: ifne            37
        //    26: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //    27: aload_2         /* subType */
        //    28: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isAllowedTypeVariable:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //    34: ifeq            41
        //    37: iconst_1       
        //    38: goto            42
        //    41: iconst_0       
        //    42: istore          4
        //    44: iconst_0       
        //    45: istore          5
        //    47: getstatic       kotlin/_Assertions.ENABLED:Z
        //    50: ifeq            96
        //    53: iload           4
        //    55: ifne            96
        //    58: iconst_0       
        //    59: istore          $i$a$-assert-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1
        //    61: new             Ljava/lang/StringBuilder;
        //    64: dup            
        //    65: invokespecial   java/lang/StringBuilder.<init>:()V
        //    68: ldc_w           "Not singleClassifierType and not intersection subType: "
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    74: aload_2         /* subType */
        //    75: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    78: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    81: astore          null
        //    83: new             Ljava/lang/AssertionError;
        //    86: dup            
        //    87: aload           6
        //    89: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    92: checkcast       Ljava/lang/Throwable;
        //    95: athrow         
        //    96: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //    97: aload_3         /* superType */
        //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isSingleClassifierType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   101: ifne            115
        //   104: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   105: aload_3         /* superType */
        //   106: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   109: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isAllowedTypeVariable:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   112: ifeq            119
        //   115: iconst_1       
        //   116: goto            120
        //   119: iconst_0       
        //   120: istore          4
        //   122: iconst_0       
        //   123: istore          5
        //   125: getstatic       kotlin/_Assertions.ENABLED:Z
        //   128: ifeq            174
        //   131: iload           4
        //   133: ifne            174
        //   136: iconst_0       
        //   137: istore          $i$a$-assert-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$2
        //   139: new             Ljava/lang/StringBuilder;
        //   142: dup            
        //   143: invokespecial   java/lang/StringBuilder.<init>:()V
        //   146: ldc_w           "Not singleClassifierType superType: "
        //   149: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   152: aload_3         /* superType */
        //   153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   156: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   159: astore          null
        //   161: new             Ljava/lang/AssertionError;
        //   164: dup            
        //   165: aload           6
        //   167: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   170: checkcast       Ljava/lang/Throwable;
        //   173: athrow         
        //   174: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker;
        //   177: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   178: aload_2         /* subType */
        //   179: aload_3         /* superType */
        //   180: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.isPossibleSubtype:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   183: ifne            188
        //   186: iconst_0       
        //   187: ireturn        
        //   188: aload_0         /* this */
        //   189: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   190: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   191: aload_2         /* subType */
        //   192: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   195: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.lowerBoundIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   198: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   199: aload_3         /* superType */
        //   200: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   203: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.upperBoundIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   206: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.checkSubtypeForIntegerLiteralType:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Ljava/lang/Boolean;
        //   209: dup            
        //   210: ifnull          247
        //   213: astore          4
        //   215: iconst_0       
        //   216: istore          5
        //   218: iconst_0       
        //   219: istore          6
        //   221: aload           4
        //   223: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   226: istore          it
        //   228: iconst_0       
        //   229: istore          $i$a$-let-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$3
        //   231: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   232: aload_2         /* subType */
        //   233: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   236: aload_3         /* superType */
        //   237: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   240: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.addSubtypeConstraint:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Ljava/lang/Boolean;
        //   243: pop            
        //   244: iload           it
        //   246: ireturn        
        //   247: pop            
        //   248: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   249: aload_3         /* superType */
        //   250: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   253: astore          superConstructor
        //   255: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   256: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   257: aload_2         /* subType */
        //   258: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   261: aload           superConstructor
        //   263: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isEqualTypeConstructors:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   266: ifeq            280
        //   269: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   270: aload           superConstructor
        //   272: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   275: ifne            280
        //   278: iconst_1       
        //   279: ireturn        
        //   280: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   281: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   282: aload_3         /* superType */
        //   283: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   286: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isAnyConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   289: ifeq            294
        //   292: iconst_1       
        //   293: ireturn        
        //   294: aload_0         /* this */
        //   295: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   296: aload_2         /* subType */
        //   297: aload           superConstructor
        //   299: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.findCorrespondingSupertypes:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   302: astore          supertypesWithSameConstructor
        //   304: aload           supertypesWithSameConstructor
        //   306: invokeinterface java/util/List.size:()I
        //   311: tableswitch {
        //                0: 332
        //                1: 339
        //          default: 358
        //        }
        //   332: aload_0         /* this */
        //   333: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   334: aload_2         /* subType */
        //   335: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.hasNothingSupertype:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   338: ireturn        
        //   339: aload_0         /* this */
        //   340: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   341: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   342: aload           supertypesWithSameConstructor
        //   344: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   347: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   350: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   353: aload_3         /* superType */
        //   354: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   357: ireturn        
        //   358: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   359: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getSameConstructorPolicy:()Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SeveralSupertypesWithSameConstructorPolicy;
        //   362: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$WhenMappings.$EnumSwitchMapping$0:[I
        //   365: swap           
        //   366: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SeveralSupertypesWithSameConstructorPolicy.ordinal:()I
        //   369: iaload         
        //   370: tableswitch {
        //                2: 400
        //                3: 402
        //                4: 421
        //                5: 421
        //          default: 521
        //        }
        //   400: iconst_0       
        //   401: ireturn        
        //   402: aload_0         /* this */
        //   403: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   404: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   405: aload           supertypesWithSameConstructor
        //   407: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   410: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   413: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   416: aload_3         /* superType */
        //   417: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   420: ireturn        
        //   421: aload           supertypesWithSameConstructor
        //   423: checkcast       Ljava/lang/Iterable;
        //   426: astore          $this$any$iv
        //   428: iconst_0       
        //   429: istore          $i$f$any
        //   431: aload           $this$any$iv
        //   433: instanceof      Ljava/util/Collection;
        //   436: ifeq            456
        //   439: aload           $this$any$iv
        //   441: checkcast       Ljava/util/Collection;
        //   444: invokeinterface java/util/Collection.isEmpty:()Z
        //   449: ifeq            456
        //   452: iconst_0       
        //   453: goto            516
        //   456: aload           $this$any$iv
        //   458: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   463: astore          8
        //   465: aload           8
        //   467: invokeinterface java/util/Iterator.hasNext:()Z
        //   472: ifeq            515
        //   475: aload           8
        //   477: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   482: astore          element$iv
        //   484: aload           element$iv
        //   486: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   489: astore          it
        //   491: iconst_0       
        //   492: istore          $i$a$-any-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$4
        //   494: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   497: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   498: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   499: aload           it
        //   501: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   504: aload_3         /* superType */
        //   505: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   508: ifeq            465
        //   511: iconst_1       
        //   512: goto            516
        //   515: iconst_0       
        //   516: ifeq            521
        //   519: iconst_1       
        //   520: ireturn        
        //   521: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   522: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getSameConstructorPolicy:()Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SeveralSupertypesWithSameConstructorPolicy;
        //   525: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SeveralSupertypesWithSameConstructorPolicy.INTERSECT_ARGUMENTS_AND_CHECK_AGAIN:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SeveralSupertypesWithSameConstructorPolicy;
        //   528: if_acmpeq       533
        //   531: iconst_0       
        //   532: ireturn        
        //   533: new             Lkotlin/reflect/jvm/internal/impl/types/model/ArgumentList;
        //   536: dup            
        //   537: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   538: aload           superConstructor
        //   540: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   543: invokespecial   kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.<init>:(I)V
        //   546: astore          newArguments
        //   548: iconst_0       
        //   549: istore          7
        //   551: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   552: aload           superConstructor
        //   554: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   557: istore          8
        //   559: iload           7
        //   561: iload           8
        //   563: if_icmpge       824
        //   566: aload           supertypesWithSameConstructor
        //   568: checkcast       Ljava/lang/Iterable;
        //   571: astore          $this$map$iv
        //   573: iconst_0       
        //   574: istore          $i$f$map
        //   576: aload           $this$map$iv
        //   578: astore          12
        //   580: new             Ljava/util/ArrayList;
        //   583: dup            
        //   584: aload           $this$map$iv
        //   586: bipush          10
        //   588: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   591: invokespecial   java/util/ArrayList.<init>:(I)V
        //   594: checkcast       Ljava/util/Collection;
        //   597: astore          destination$iv$iv
        //   599: iconst_0       
        //   600: istore          $i$f$mapTo
        //   602: aload           $this$mapTo$iv$iv
        //   604: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   609: astore          15
        //   611: aload           15
        //   613: invokeinterface java/util/Iterator.hasNext:()Z
        //   618: ifeq            791
        //   621: aload           15
        //   623: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   628: astore          item$iv$iv
        //   630: aload           destination$iv$iv
        //   632: aload           item$iv$iv
        //   634: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   637: astore          17
        //   639: astore          24
        //   641: iconst_0       
        //   642: istore          $i$a$-map-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$allProjections$1
        //   644: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   645: aload           it
        //   647: iload           index
        //   649: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getArgumentOrNull:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   652: dup            
        //   653: ifnull          713
        //   656: astore          19
        //   658: iconst_0       
        //   659: istore          20
        //   661: iconst_0       
        //   662: istore          21
        //   664: aload           19
        //   666: astore          it
        //   668: iconst_0       
        //   669: istore          $i$a$-takeIf-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$allProjections$1$1
        //   671: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   672: aload           it
        //   674: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   677: getstatic       kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.INV:Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   680: if_acmpne       687
        //   683: iconst_1       
        //   684: goto            688
        //   687: iconst_0       
        //   688: ifeq            696
        //   691: aload           19
        //   693: goto            697
        //   696: aconst_null    
        //   697: dup            
        //   698: ifnull          713
        //   701: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   702: swap           
        //   703: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   706: dup            
        //   707: ifnull          713
        //   710: goto            776
        //   713: pop            
        //   714: new             Ljava/lang/StringBuilder;
        //   717: dup            
        //   718: invokespecial   java/lang/StringBuilder.<init>:()V
        //   721: ldc_w           "Incorrect type: "
        //   724: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   727: aload           it
        //   729: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   732: ldc_w           ", subType: "
        //   735: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   738: aload_2         /* subType */
        //   739: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   742: ldc_w           ", superType: "
        //   745: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   748: aload_3         /* superType */
        //   749: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   752: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   755: astore          19
        //   757: iconst_0       
        //   758: istore          20
        //   760: new             Ljava/lang/IllegalStateException;
        //   763: dup            
        //   764: aload           19
        //   766: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   769: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   772: checkcast       Ljava/lang/Throwable;
        //   775: athrow         
        //   776: astore          25
        //   778: aload           24
        //   780: aload           25
        //   782: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   787: pop            
        //   788: goto            611
        //   791: aload           destination$iv$iv
        //   793: checkcast       Ljava/util/List;
        //   796: astore          allProjections
        //   798: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   799: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   800: aload           allProjections
        //   802: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.intersectTypes:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   805: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   808: astore          intersection
        //   810: aload           newArguments
        //   812: aload           intersection
        //   814: invokevirtual   kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.add:(Ljava/lang/Object;)Z
        //   817: pop            
        //   818: iinc            index, 1
        //   821: goto            559
        //   824: aload_0         /* this */
        //   825: aload_1         /* $this$isSubtypeOfForSingleClassifierType */
        //   826: aload           newArguments
        //   828: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   831: aload_3         /* superType */
        //   832: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   835: ireturn        
        //    StackMapTable: 00 22 25 03 40 01 35 12 03 40 01 35 0D 7A 07 00 5E FC 00 20 07 01 45 0D F9 00 25 FF 00 06 00 06 07 00 02 07 00 1D 00 07 00 42 00 07 01 4E 00 00 FF 00 12 00 06 07 00 02 07 00 1D 07 00 42 07 00 42 07 01 45 07 01 4E 00 00 FF 00 29 00 00 00 00 FF 00 01 00 06 07 00 02 07 00 1D 00 07 00 42 00 07 01 4E 00 00 FF 00 12 00 06 07 00 02 07 00 1D 07 00 42 07 00 42 07 01 45 07 01 4E 00 00 FC 00 22 07 00 BE FF 00 08 00 09 07 00 02 07 00 1D 07 00 42 07 00 42 07 01 45 07 01 4E 00 00 07 00 FA 00 00 F8 00 31 40 01 04 0B FF 00 19 00 09 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 FF 00 33 00 10 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 00 00 07 00 A6 00 07 00 FA 00 00 FF 00 4B 00 19 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 00 00 07 00 A6 00 07 00 FA 00 07 00 42 00 07 01 8D 00 00 00 00 07 00 A6 00 00 40 01 FF 00 07 00 19 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 00 00 07 00 A6 00 07 00 FA 00 07 00 42 00 00 00 00 00 00 07 00 A6 00 00 40 07 01 8D FF 00 0F 00 12 00 00 07 00 42 07 00 42 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 42 00 01 07 00 04 FF 00 3E 00 19 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 00 00 07 00 A6 00 07 00 FA 00 00 00 00 00 00 00 00 07 00 A6 00 01 07 00 2E FF 00 0E 00 0E 07 00 02 07 00 1D 07 00 42 07 00 42 00 07 01 4E 07 01 73 01 01 00 00 00 00 07 00 A6 00 00 FF 00 20 00 07 07 00 02 07 00 1D 00 07 00 42 00 00 07 01 73 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean isSubtypeForSameConstructor(@NotNull final AbstractTypeCheckerContext $this$isSubtypeForSameConstructor, @NotNull final TypeArgumentListMarker capturedSubArguments, @NotNull final SimpleTypeMarker superType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$isSubtypeForSameConstructor"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* capturedSubArguments */
        //     8: ldc_w           "capturedSubArguments"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* superType */
        //    15: ldc             "superType"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: aload_1         /* $this$isSubtypeForSameConstructor */
        //    21: aload_3         /* superType */
        //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    25: astore          superTypeConstructor
        //    27: iconst_0       
        //    28: istore          5
        //    30: aload_1         /* $this$isSubtypeForSameConstructor */
        //    31: aload           superTypeConstructor
        //    33: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //    36: istore          6
        //    38: iload           5
        //    40: iload           6
        //    42: if_icmpge       418
        //    45: aload_1         /* $this$isSubtypeForSameConstructor */
        //    46: aload_3         /* superType */
        //    47: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    50: iload           index
        //    52: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getArgument:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //    55: astore          superProjection
        //    57: aload_1         /* $this$isSubtypeForSameConstructor */
        //    58: aload           superProjection
        //    60: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isStarProjection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Z
        //    63: ifeq            69
        //    66: goto            412
        //    69: aload_1         /* $this$isSubtypeForSameConstructor */
        //    70: aload           superProjection
        //    72: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    75: astore          superArgumentType
        //    77: aload_1         /* $this$isSubtypeForSameConstructor */
        //    78: aload_2         /* capturedSubArguments */
        //    79: iload           index
        //    81: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.get:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //    84: astore          10
        //    86: iconst_0       
        //    87: istore          11
        //    89: iconst_0       
        //    90: istore          12
        //    92: aload           10
        //    94: astore          it
        //    96: iconst_0       
        //    97: istore          $i$a$-let-AbstractTypeChecker$isSubtypeForSameConstructor$subArgumentType$1
        //    99: aload_1         /* $this$isSubtypeForSameConstructor */
        //   100: aload           it
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   105: getstatic       kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.INV:Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   108: if_acmpne       115
        //   111: iconst_1       
        //   112: goto            116
        //   115: iconst_0       
        //   116: istore          15
        //   118: iconst_0       
        //   119: istore          16
        //   121: getstatic       kotlin/_Assertions.ENABLED:Z
        //   124: ifeq            171
        //   127: iload           15
        //   129: ifne            171
        //   132: iconst_0       
        //   133: istore          $i$a$-assert-AbstractTypeChecker$isSubtypeForSameConstructor$subArgumentType$1$1
        //   135: new             Ljava/lang/StringBuilder;
        //   138: dup            
        //   139: invokespecial   java/lang/StringBuilder.<init>:()V
        //   142: ldc_w           "Incorrect sub argument: "
        //   145: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   148: aload           it
        //   150: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   153: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   156: astore          null
        //   158: new             Ljava/lang/AssertionError;
        //   161: dup            
        //   162: aload           17
        //   164: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   167: checkcast       Ljava/lang/Throwable;
        //   170: athrow         
        //   171: aload_1         /* $this$isSubtypeForSameConstructor */
        //   172: aload           it
        //   174: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   177: astore          subArgumentType
        //   179: aload_0         /* this */
        //   180: aload_1         /* $this$isSubtypeForSameConstructor */
        //   181: aload_1         /* $this$isSubtypeForSameConstructor */
        //   182: aload           superTypeConstructor
        //   184: iload           index
        //   186: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getParameter:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   189: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   192: aload_1         /* $this$isSubtypeForSameConstructor */
        //   193: aload           superProjection
        //   195: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   198: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.effectiveVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   201: dup            
        //   202: ifnull          208
        //   205: goto            214
        //   208: pop            
        //   209: aload_1         /* $this$isSubtypeForSameConstructor */
        //   210: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isErrorTypeEqualsToAnything:()Z
        //   213: ireturn        
        //   214: astore          variance
        //   216: aload_1         /* $this$isSubtypeForSameConstructor */
        //   217: astore          this_$iv
        //   219: iconst_0       
        //   220: istore          $i$f$runWithArgumentsSettings$type_system
        //   222: aload           this_$iv
        //   224: invokestatic    kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.access$getArgumentsDepth$p:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;)I
        //   227: bipush          100
        //   229: if_icmple       274
        //   232: new             Ljava/lang/StringBuilder;
        //   235: dup            
        //   236: invokespecial   java/lang/StringBuilder.<init>:()V
        //   239: ldc_w           "Arguments depth is too high. Some related argument: "
        //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   245: aload           subArgumentType
        //   247: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   250: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   253: astore          14
        //   255: iconst_0       
        //   256: istore          15
        //   258: new             Ljava/lang/IllegalStateException;
        //   261: dup            
        //   262: aload           14
        //   264: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   267: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   270: checkcast       Ljava/lang/Throwable;
        //   273: athrow         
        //   274: aload           this_$iv
        //   276: dup            
        //   277: invokestatic    kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.access$getArgumentsDepth$p:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;)I
        //   280: dup            
        //   281: istore          14
        //   283: iconst_1       
        //   284: iadd           
        //   285: invokestatic    kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.access$setArgumentsDepth$p:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;I)V
        //   288: aload           this_$iv
        //   290: astore          $this$runWithArgumentsSettings
        //   292: iconst_0       
        //   293: istore          $i$a$-runWithArgumentsSettings-AbstractTypeChecker$isSubtypeForSameConstructor$correctArgument$1
        //   295: aload           variance
        //   297: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$WhenMappings.$EnumSwitchMapping$1:[I
        //   300: swap           
        //   301: invokevirtual   kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.ordinal:()I
        //   304: iaload         
        //   305: tableswitch {
        //                2: 332
        //                3: 347
        //                4: 362
        //          default: 377
        //        }
        //   332: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   335: aload           $this$runWithArgumentsSettings
        //   337: aload           subArgumentType
        //   339: aload           superArgumentType
        //   341: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.equalTypes:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   344: goto            385
        //   347: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   350: aload           $this$runWithArgumentsSettings
        //   352: aload           subArgumentType
        //   354: aload           superArgumentType
        //   356: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeOf:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   359: goto            385
        //   362: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   365: aload           $this$runWithArgumentsSettings
        //   367: aload           superArgumentType
        //   369: aload           subArgumentType
        //   371: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeOf:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   374: goto            385
        //   377: new             Lkotlin/NoWhenBranchMatchedException;
        //   380: dup            
        //   381: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   384: athrow         
        //   385: istore          result$iv
        //   387: aload           this_$iv
        //   389: dup            
        //   390: invokestatic    kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.access$getArgumentsDepth$p:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;)I
        //   393: dup            
        //   394: istore          15
        //   396: iconst_m1      
        //   397: iadd           
        //   398: invokestatic    kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.access$setArgumentsDepth$p:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;I)V
        //   401: iload           result$iv
        //   403: istore          correctArgument
        //   405: iload           correctArgument
        //   407: ifne            412
        //   410: iconst_0       
        //   411: ireturn        
        //   412: iinc            index, 1
        //   415: goto            38
        //   418: iconst_1       
        //   419: ireturn        
        //    StackMapTable: 00 0F FE 00 26 07 01 45 01 01 FC 00 1E 07 01 8D FF 00 2D 00 0E 07 00 02 07 00 1D 07 01 A3 07 00 42 07 01 45 01 01 07 01 8D 07 00 2E 00 00 00 00 07 01 8D 00 00 40 01 36 FF 00 24 00 02 00 07 00 1D 00 01 07 01 87 FF 00 05 00 0A 07 00 02 07 00 1D 07 01 A3 07 00 42 07 01 45 01 01 00 07 00 2E 07 00 2E 00 01 07 01 87 FE 00 3B 07 01 87 00 07 00 1D FF 00 39 00 11 07 00 02 07 00 1D 07 01 A3 07 00 42 07 01 45 01 01 00 07 00 2E 07 00 2E 00 00 07 00 1D 00 00 00 07 00 1D 00 00 0E 0E FF 00 0E 00 00 00 00 FF 00 07 00 0D 07 00 02 07 00 1D 07 01 A3 07 00 42 07 01 45 01 01 00 00 00 00 00 07 00 1D 00 01 01 FF 00 1A 00 07 07 00 02 07 00 1D 07 01 A3 07 00 42 07 01 45 01 01 00 00 FF 00 05 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isCommonDenotableType(@NotNull final AbstractTypeCheckerContext $this$isCommonDenotableType, final KotlinTypeMarker type) {
        return $this$isCommonDenotableType.isDenotable($this$isCommonDenotableType.typeConstructor(type)) && !$this$isCommonDenotableType.isDynamic(type) && !$this$isCommonDenotableType.isDefinitelyNotNullType(type) && Intrinsics.areEqual($this$isCommonDenotableType.typeConstructor($this$isCommonDenotableType.lowerBoundIfFlexible(type)), $this$isCommonDenotableType.typeConstructor($this$isCommonDenotableType.upperBoundIfFlexible(type)));
    }
    
    @Nullable
    public final TypeVariance effectiveVariance(@NotNull final TypeVariance declared, @NotNull final TypeVariance useSite) {
        Intrinsics.checkParameterIsNotNull(declared, "declared");
        Intrinsics.checkParameterIsNotNull(useSite, "useSite");
        if (declared == TypeVariance.INV) {
            return useSite;
        }
        if (useSite == TypeVariance.INV) {
            return declared;
        }
        if (declared == useSite) {
            return declared;
        }
        return null;
    }
    
    private final Boolean checkSubtypeForSpecialCases(@NotNull final AbstractTypeCheckerContext $this$checkSubtypeForSpecialCases, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        if ($this$checkSubtypeForSpecialCases.isError(subType) || $this$checkSubtypeForSpecialCases.isError(superType)) {
            if ($this$checkSubtypeForSpecialCases.isErrorTypeEqualsToAnything()) {
                return true;
            }
            if ($this$checkSubtypeForSpecialCases.isMarkedNullable(subType) && !$this$checkSubtypeForSpecialCases.isMarkedNullable(superType)) {
                return false;
            }
            return AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes($this$checkSubtypeForSpecialCases, $this$checkSubtypeForSpecialCases.withNullability(subType, false), $this$checkSubtypeForSpecialCases.withNullability(superType, false));
        }
        else {
            if ($this$checkSubtypeForSpecialCases.isStubType(subType) || $this$checkSubtypeForSpecialCases.isStubType(superType)) {
                return true;
            }
            final CapturedTypeMarker capturedType;
            final CapturedTypeMarker superTypeCaptured = capturedType = $this$checkSubtypeForSpecialCases.asCapturedType(superType);
            final KotlinTypeMarker lowerType = (capturedType != null) ? $this$checkSubtypeForSpecialCases.lowerType(capturedType) : null;
            if (superTypeCaptured != null && lowerType != null) {
                switch (AbstractTypeChecker$WhenMappings.$EnumSwitchMapping$2[$this$checkSubtypeForSpecialCases.getLowerCapturedTypePolicy(subType, superTypeCaptured).ordinal()]) {
                    case 1: {
                        return this.isSubtypeOf($this$checkSubtypeForSpecialCases, subType, lowerType);
                    }
                    case 2: {
                        if (this.isSubtypeOf($this$checkSubtypeForSpecialCases, subType, lowerType)) {
                            return true;
                        }
                        break;
                    }
                }
            }
            final TypeConstructorMarker superTypeConstructor = $this$checkSubtypeForSpecialCases.typeConstructor(superType);
            if (!$this$checkSubtypeForSpecialCases.isIntersection(superTypeConstructor)) {
                return null;
            }
            final boolean b = !$this$checkSubtypeForSpecialCases.isMarkedNullable(superType);
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)("Intersection type should not be marked nullable!: " + superType));
            }
            final Iterable $this$all$iv = $this$checkSubtypeForSpecialCases.supertypes(superTypeConstructor);
            final int $i$f$all = 0;
            boolean b2;
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                b2 = true;
            }
            else {
                for (final Object element$iv : $this$all$iv) {
                    final KotlinTypeMarker it = (KotlinTypeMarker)element$iv;
                    final int n2 = 0;
                    if (!AbstractTypeChecker.INSTANCE.isSubtypeOf($this$checkSubtypeForSpecialCases, subType, it)) {
                        b2 = false;
                        return b2;
                    }
                }
                b2 = true;
            }
            return b2;
        }
    }
    
    private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(@NotNull final AbstractTypeCheckerContext $this$collectAllSupertypesWithGivenTypeConstructor, final SimpleTypeMarker subType, final TypeConstructorMarker superConstructor) {
        final List<SimpleTypeMarker> fastCorrespondingSupertypes = $this$collectAllSupertypesWithGivenTypeConstructor.fastCorrespondingSupertypes(subType, superConstructor);
        if (fastCorrespondingSupertypes != null) {
            final List it = fastCorrespondingSupertypes;
            final int n = 0;
            return it;
        }
        if (!$this$collectAllSupertypesWithGivenTypeConstructor.isClassTypeConstructor(superConstructor) && $this$collectAllSupertypesWithGivenTypeConstructor.isClassType(subType)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if ($this$collectAllSupertypesWithGivenTypeConstructor.isCommonFinalClassConstructor(superConstructor)) {
            List<SimpleTypeMarker> list;
            if ($this$collectAllSupertypesWithGivenTypeConstructor.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor.typeConstructor(subType), superConstructor)) {
                SimpleTypeMarker captureFromArguments;
                if ((captureFromArguments = $this$collectAllSupertypesWithGivenTypeConstructor.captureFromArguments(subType, CaptureStatus.FOR_SUBTYPING)) == null) {
                    captureFromArguments = subType;
                }
                list = CollectionsKt__CollectionsJVMKt.listOf(captureFromArguments);
            }
            else {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        final List result = new SmartList();
        final AbstractTypeCheckerContext this_$iv = $this$collectAllSupertypesWithGivenTypeConstructor;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it2 = subType;
        int n2 = 0;
        if (!false) {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            if (supertypesDeque == null) {
                Intrinsics.throwNpe();
            }
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            if (supertypesSet == null) {
                Intrinsics.throwNpe();
            }
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(subType);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                final SimpleTypeMarker value = current$iv;
                Intrinsics.checkExpressionValueIsNotNull(value, "current");
                if (!set.add(value)) {
                    continue;
                }
                it2 = current$iv;
                final int n3 = 0;
                SimpleTypeMarker captureFromArguments2;
                if ((captureFromArguments2 = $this$collectAllSupertypesWithGivenTypeConstructor.captureFromArguments(it2, CaptureStatus.FOR_SUBTYPING)) == null) {
                    captureFromArguments2 = it2;
                }
                final SimpleTypeMarker current = captureFromArguments2;
                AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy;
                if ($this$collectAllSupertypesWithGivenTypeConstructor.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor.typeConstructor(current), superConstructor)) {
                    result.add(current);
                    supertypesPolicy = (AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
                }
                else {
                    supertypesPolicy = (AbstractTypeCheckerContext.SupertypesPolicy)(($this$collectAllSupertypesWithGivenTypeConstructor.argumentsCount(current) == 0) ? ((AbstractTypeCheckerContext.SupertypesPolicy)AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE) : $this$collectAllSupertypesWithGivenTypeConstructor.substitutionSupertypePolicy(current));
                }
                final AbstractTypeCheckerContext.SupertypesPolicy it$iv;
                final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy2 = it$iv = supertypesPolicy;
                final int n4 = 0;
                final AbstractTypeCheckerContext.SupertypesPolicy supertypesPolicy3 = (Intrinsics.areEqual(it$iv, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true) ? supertypesPolicy2 : null;
                if (supertypesPolicy3 == null) {
                    continue;
                }
                final AbstractTypeCheckerContext.SupertypesPolicy policy$iv = supertypesPolicy3;
                for (final KotlinTypeMarker supertype$iv : this_$iv.supertypes(this_$iv.typeConstructor(current$iv))) {
                    final SimpleTypeMarker newType$iv = it2 = policy$iv.transformType(this_$iv, supertype$iv);
                    n2 = 0;
                    if (false) {
                        this_$iv.clear();
                        return result;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
        }
        return result;
    }
    
    private final List<SimpleTypeMarker> collectAndFilter(@NotNull final AbstractTypeCheckerContext $this$collectAndFilter, final SimpleTypeMarker classType, final TypeConstructorMarker constructor) {
        return this.selectOnlyPureKotlinSupertypes($this$collectAndFilter, this.collectAllSupertypesWithGivenTypeConstructor($this$collectAndFilter, classType, constructor));
    }
    
    private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(@NotNull final AbstractTypeCheckerContext $this$selectOnlyPureKotlinSupertypes, final List<? extends SimpleTypeMarker> supertypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface java/util/List.size:()I
        //     6: iconst_2       
        //     7: if_icmpge       12
        //    10: aload_2         /* supertypes */
        //    11: areturn        
        //    12: aload_2         /* supertypes */
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore          $this$filter$iv
        //    18: iconst_0       
        //    19: istore          $i$f$filter
        //    21: aload           $this$filter$iv
        //    23: astore          6
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: invokespecial   java/util/ArrayList.<init>:()V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$filterTo
        //    40: aload           $this$filterTo$iv$iv
        //    42: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    47: astore          9
        //    49: aload           9
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            212
        //    59: aload           9
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          element$iv$iv
        //    68: aload           element$iv$iv
        //    70: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //    73: astore          it
        //    75: iconst_0       
        //    76: istore          $i$a$-filter-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$allPureSupertypes$1
        //    78: aload_1         /* $this$selectOnlyPureKotlinSupertypes */
        //    79: aload           it
        //    81: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //    84: astore          13
        //    86: aload_1         /* $this$selectOnlyPureKotlinSupertypes */
        //    87: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //    90: astore          context$iv
        //    92: iconst_0       
        //    93: istore          $i$f$all
        //    95: iconst_0       
        //    96: istore          16
        //    98: iconst_0       
        //    99: istore          17
        //   101: aload           context$iv
        //   103: astore          $this$with$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-with-TypeSystemContextKt$all$1$iv
        //   108: aload           $this$with$iv
        //   110: aload           $this$all$iv
        //   112: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.size:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;)I
        //   117: istore          20
        //   119: iconst_0       
        //   120: istore          21
        //   122: iconst_0       
        //   123: istore          22
        //   125: iconst_0       
        //   126: istore          22
        //   128: iload           20
        //   130: istore          23
        //   132: iload           22
        //   134: iload           23
        //   136: if_icmpge       194
        //   139: iload           22
        //   141: istore          index$iv
        //   143: iconst_0       
        //   144: istore          $i$a$-repeat-TypeSystemContextKt$all$1$1$iv
        //   146: aload           $this$with$iv
        //   148: aload           $this$all$iv
        //   150: iload           index$iv
        //   152: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.get:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   157: astore          it
        //   159: iconst_0       
        //   160: istore          $i$a$-all-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$allPureSupertypes$1$1
        //   162: aload_1         /* $this$selectOnlyPureKotlinSupertypes */
        //   163: aload_1         /* $this$selectOnlyPureKotlinSupertypes */
        //   164: aload           it
        //   166: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   169: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.asFlexibleType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/FlexibleTypeMarker;
        //   172: ifnonnull       179
        //   175: iconst_1       
        //   176: goto            180
        //   179: iconst_0       
        //   180: ifne            187
        //   183: iconst_0       
        //   184: goto            195
        //   187: nop            
        //   188: iinc            22, 1
        //   191: goto            132
        //   194: iconst_1       
        //   195: nop            
        //   196: ifeq            49
        //   199: aload           destination$iv$iv
        //   201: aload           element$iv$iv
        //   203: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   208: pop            
        //   209: goto            49
        //   212: aload           destination$iv$iv
        //   214: checkcast       Ljava/util/List;
        //   217: astore_3        /* allPureSupertypes */
        //   218: aload_3         /* allPureSupertypes */
        //   219: checkcast       Ljava/util/Collection;
        //   222: astore          4
        //   224: iconst_0       
        //   225: istore          5
        //   227: aload           4
        //   229: invokeinterface java/util/Collection.isEmpty:()Z
        //   234: ifne            241
        //   237: iconst_1       
        //   238: goto            242
        //   241: iconst_0       
        //   242: ifeq            249
        //   245: aload_3         /* allPureSupertypes */
        //   246: goto            250
        //   249: aload_2         /* supertypes */
        //   250: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;
        //    StackMapTable: 00 0D FF 00 0C 00 03 00 07 00 1D 07 01 4E 00 00 FF 00 24 00 0A 00 07 00 1D 07 01 4E 00 00 00 00 07 00 A6 00 07 00 FA 00 00 FF 00 52 00 18 00 07 00 1D 07 01 4E 00 00 00 00 07 00 A6 00 07 00 FA 07 00 04 00 00 07 01 A3 00 00 00 00 07 02 18 00 00 00 01 01 00 00 2E 40 01 06 FF 00 06 00 0B 00 07 00 1D 07 01 4E 00 00 00 00 07 00 A6 00 07 00 FA 07 00 04 00 00 40 01 FF 00 10 00 08 00 00 07 01 4E 00 00 00 00 07 00 A6 00 00 FF 00 1C 00 04 00 00 07 01 4E 07 01 4E 00 00 40 01 FA 00 06 FF 00 00 00 00 00 01 07 01 4E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<SimpleTypeMarker> findCorrespondingSupertypes(@NotNull final AbstractTypeCheckerContext $this$findCorrespondingSupertypes, @NotNull final SimpleTypeMarker subType, @NotNull final TypeConstructorMarker superConstructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$findCorrespondingSupertypes"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* subType */
        //     8: ldc             "subType"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_3         /* superConstructor */
        //    14: ldc_w           "superConstructor"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: aload_1         /* $this$findCorrespondingSupertypes */
        //    21: aload_2         /* subType */
        //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isClassType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    25: ifeq            36
        //    28: aload_0         /* this */
        //    29: aload_1         /* $this$findCorrespondingSupertypes */
        //    30: aload_2         /* subType */
        //    31: aload_3         /* superConstructor */
        //    32: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    35: areturn        
        //    36: aload_1         /* $this$findCorrespondingSupertypes */
        //    37: aload_3         /* superConstructor */
        //    38: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isClassTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    41: ifne            60
        //    44: aload_1         /* $this$findCorrespondingSupertypes */
        //    45: aload_3         /* superConstructor */
        //    46: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isIntegerLiteralTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    49: ifne            60
        //    52: aload_0         /* this */
        //    53: aload_1         /* $this$findCorrespondingSupertypes */
        //    54: aload_2         /* subType */
        //    55: aload_3         /* superConstructor */
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAllSupertypesWithGivenTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    59: areturn        
        //    60: new             Lkotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    63: dup            
        //    64: invokespecial   kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    67: astore          classTypeSupertypes
        //    69: aload_1         /* $this$findCorrespondingSupertypes */
        //    70: astore          this_$iv
        //    72: iconst_0       
        //    73: istore          $i$f$anySupertype
        //    75: aload_2         /* subType */
        //    76: astore          it
        //    78: iconst_0       
        //    79: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1
        //    81: iconst_0       
        //    82: ifeq            88
        //    85: goto            440
        //    88: aload           this_$iv
        //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.initialize:()V
        //    93: aload           this_$iv
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getSupertypesDeque:()Ljava/util/ArrayDeque;
        //    98: dup            
        //    99: ifnonnull       105
        //   102: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   105: astore          deque$iv
        //   107: aload           this_$iv
        //   109: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.getSupertypesSet:()Ljava/util/Set;
        //   112: dup            
        //   113: ifnonnull       119
        //   116: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   119: astore          visitedSupertypes$iv
        //   121: aload           deque$iv
        //   123: aload_2         /* subType */
        //   124: invokevirtual   java/util/ArrayDeque.push:(Ljava/lang/Object;)V
        //   127: aload           deque$iv
        //   129: checkcast       Ljava/util/Collection;
        //   132: astore          11
        //   134: iconst_0       
        //   135: istore          12
        //   137: aload           11
        //   139: invokeinterface java/util/Collection.isEmpty:()Z
        //   144: ifne            151
        //   147: iconst_1       
        //   148: goto            152
        //   151: iconst_0       
        //   152: ifeq            435
        //   155: aload           visitedSupertypes$iv
        //   157: invokeinterface java/util/Set.size:()I
        //   162: sipush          1000
        //   165: if_icmple       233
        //   168: new             Ljava/lang/StringBuilder;
        //   171: dup            
        //   172: invokespecial   java/lang/StringBuilder.<init>:()V
        //   175: ldc             "Too many supertypes for type: "
        //   177: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   180: aload_2         /* subType */
        //   181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   184: ldc             ". Supertypes = "
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: aload           visitedSupertypes$iv
        //   191: checkcast       Ljava/lang/Iterable;
        //   194: aconst_null    
        //   195: aconst_null    
        //   196: aconst_null    
        //   197: iconst_0       
        //   198: aconst_null    
        //   199: aconst_null    
        //   200: bipush          63
        //   202: aconst_null    
        //   203: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   206: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   209: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   212: astore          11
        //   214: iconst_0       
        //   215: istore          12
        //   217: new             Ljava/lang/IllegalStateException;
        //   220: dup            
        //   221: aload           11
        //   223: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   226: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   229: checkcast       Ljava/lang/Throwable;
        //   232: athrow         
        //   233: aload           deque$iv
        //   235: invokevirtual   java/util/ArrayDeque.pop:()Ljava/lang/Object;
        //   238: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   241: astore          current$iv
        //   243: aload           visitedSupertypes$iv
        //   245: aload           current$iv
        //   247: dup            
        //   248: ldc             "current"
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   253: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   258: ifne            264
        //   261: goto            127
        //   264: aload           current$iv
        //   266: astore          it
        //   268: iconst_0       
        //   269: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$2
        //   271: aload_1         /* $this$findCorrespondingSupertypes */
        //   272: aload           it
        //   274: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.isClassType:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   277: ifeq            297
        //   280: aload           classTypeSupertypes
        //   282: aload           it
        //   284: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/SmartList.add:(Ljava/lang/Object;)Z
        //   287: pop            
        //   288: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$None.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$None;
        //   291: checkcast       Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy;
        //   294: goto            303
        //   297: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$LowerIfFlexible.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$LowerIfFlexible;
        //   300: checkcast       Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy;
        //   303: astore          13
        //   305: iconst_0       
        //   306: istore          14
        //   308: iconst_0       
        //   309: istore          15
        //   311: aload           13
        //   313: astore          it$iv
        //   315: iconst_0       
        //   316: istore          $i$a$-takeIf-AbstractTypeCheckerContext$anySupertype$policy$1$iv
        //   318: aload           it$iv
        //   320: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$None.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy$None;
        //   323: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   326: iconst_1       
        //   327: ixor           
        //   328: ifeq            336
        //   331: aload           13
        //   333: goto            337
        //   336: aconst_null    
        //   337: dup            
        //   338: ifnull          344
        //   341: goto            348
        //   344: pop            
        //   345: goto            127
        //   348: astore          policy$iv
        //   350: aload           this_$iv
        //   352: aload           this_$iv
        //   354: aload           current$iv
        //   356: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   359: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.supertypes:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/Collection;
        //   362: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   367: astore          14
        //   369: aload           14
        //   371: invokeinterface java/util/Iterator.hasNext:()Z
        //   376: ifeq            432
        //   379: aload           14
        //   381: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   386: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   389: astore          supertype$iv
        //   391: aload           policy$iv
        //   393: aload           this_$iv
        //   395: aload           supertype$iv
        //   397: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext$SupertypesPolicy.transformType:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   400: astore          newType$iv
        //   402: aload           newType$iv
        //   404: astore          it
        //   406: iconst_0       
        //   407: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1
        //   409: iconst_0       
        //   410: ifeq            421
        //   413: aload           this_$iv
        //   415: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.clear:()V
        //   418: goto            440
        //   421: aload           deque$iv
        //   423: aload           newType$iv
        //   425: invokevirtual   java/util/ArrayDeque.add:(Ljava/lang/Object;)Z
        //   428: pop            
        //   429: goto            369
        //   432: goto            127
        //   435: aload           this_$iv
        //   437: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext.clear:()V
        //   440: nop            
        //   441: aload           classTypeSupertypes
        //   443: checkcast       Ljava/lang/Iterable;
        //   446: astore          $this$flatMap$iv
        //   448: iconst_0       
        //   449: istore          $i$f$flatMap
        //   451: aload           $this$flatMap$iv
        //   453: astore          7
        //   455: new             Ljava/util/ArrayList;
        //   458: dup            
        //   459: invokespecial   java/util/ArrayList.<init>:()V
        //   462: checkcast       Ljava/util/Collection;
        //   465: astore          destination$iv$iv
        //   467: iconst_0       
        //   468: istore          $i$f$flatMapTo
        //   470: aload           $this$flatMapTo$iv$iv
        //   472: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   477: astore          10
        //   479: aload           10
        //   481: invokeinterface java/util/Iterator.hasNext:()Z
        //   486: ifeq            541
        //   489: aload           10
        //   491: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   496: astore          element$iv$iv
        //   498: aload           element$iv$iv
        //   500: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   503: astore          it
        //   505: iconst_0       
        //   506: istore          $i$a$-flatMap-AbstractTypeChecker$findCorrespondingSupertypes$3
        //   508: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   511: aload_1         /* $this$findCorrespondingSupertypes */
        //   512: aload           it
        //   514: dup            
        //   515: ldc_w           "it"
        //   518: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   521: aload_3         /* superConstructor */
        //   522: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   525: checkcast       Ljava/lang/Iterable;
        //   528: astore          list$iv$iv
        //   530: aload           destination$iv$iv
        //   532: aload           list$iv$iv
        //   534: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   537: pop            
        //   538: goto            479
        //   541: aload           destination$iv$iv
        //   543: checkcast       Ljava/util/List;
        //   546: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeCheckerContext;Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;
        //    StackMapTable: 00 17 24 FF 00 17 00 04 00 07 00 1D 07 00 42 07 01 45 00 00 FD 00 1B 07 02 5C 07 00 1D 50 07 00 9A FF 00 0D 00 0A 00 07 00 1D 07 00 42 07 01 45 07 02 5C 07 00 1D 00 00 00 07 00 9A 00 01 07 00 A0 FC 00 07 07 00 A0 17 40 01 FB 00 50 FC 00 1E 07 00 42 20 45 07 00 E7 20 40 07 00 E7 FF 00 06 00 0B 00 07 00 1D 07 00 42 07 01 45 07 02 5C 07 00 1D 00 00 00 07 00 9A 07 00 A0 00 01 07 00 E7 FF 00 03 00 0C 00 07 00 1D 07 00 42 07 01 45 07 02 5C 07 00 1D 00 00 00 07 00 9A 07 00 A0 07 00 42 00 01 07 00 E7 FF 00 14 00 0F 00 07 00 1D 07 00 42 07 01 45 07 02 5C 07 00 1D 00 00 00 07 00 9A 07 00 A0 00 07 00 E7 00 07 00 FA 00 00 FC 00 33 07 00 42 FF 00 0A 00 0B 00 07 00 1D 07 00 42 07 01 45 07 02 5C 07 00 1D 00 00 00 07 00 9A 07 00 A0 00 00 FF 00 02 00 06 00 07 00 1D 00 07 01 45 07 02 5C 07 00 1D 00 00 FA 00 04 FF 00 26 00 0B 00 07 00 1D 00 07 01 45 00 00 00 00 07 00 A6 00 07 00 FA 00 00 FF 00 3D 00 09 00 00 00 00 00 00 00 00 07 00 A6 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private AbstractTypeChecker() {
    }
    
    static {
        INSTANCE = new AbstractTypeChecker();
    }
}
