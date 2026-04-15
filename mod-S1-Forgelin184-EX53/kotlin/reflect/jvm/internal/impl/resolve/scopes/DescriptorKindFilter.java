// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class DescriptorKindFilter
{
    private final int kindMask;
    @NotNull
    private final List<DescriptorKindExclude> excludes;
    private static int nextMaskValue;
    private static final int NON_SINGLETON_CLASSIFIERS_MASK;
    private static final int SINGLETON_CLASSIFIERS_MASK;
    private static final int TYPE_ALIASES_MASK;
    private static final int PACKAGES_MASK;
    private static final int FUNCTIONS_MASK;
    private static final int VARIABLES_MASK;
    private static final int ALL_KINDS_MASK;
    private static final int CLASSIFIERS_MASK;
    private static final int VALUES_MASK;
    private static final int CALLABLES_MASK;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter ALL;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter CALLABLES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter SINGLETON_CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter TYPE_ALIASES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter CLASSIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter PACKAGES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter FUNCTIONS;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter VARIABLES;
    @JvmField
    @NotNull
    public static final DescriptorKindFilter VALUES;
    private static final List<Companion.MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
    private static final List<Companion.MaskToName> DEBUG_MASK_BIT_NAMES;
    public static final Companion Companion;
    
    public final int getKindMask() {
        return this.kindMask;
    }
    
    public final boolean acceptsKinds(final int kinds) {
        return (this.kindMask & kinds) != 0x0;
    }
    
    @Nullable
    public final DescriptorKindFilter restrictedToKindsOrNull(final int kinds) {
        final int mask = this.kindMask & kinds;
        if (mask == 0) {
            return null;
        }
        return new DescriptorKindFilter(mask, this.excludes);
    }
    
    @NotNull
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: checkcast       Ljava/lang/Iterable;
        //     6: astore_2        /* $this$firstOrNull$iv */
        //     7: iconst_0       
        //     8: istore_3        /* $i$f$firstOrNull */
        //     9: aload_2         /* $this$firstOrNull$iv */
        //    10: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    15: astore          4
        //    17: aload           4
        //    19: invokeinterface java/util/Iterator.hasNext:()Z
        //    24: ifeq            71
        //    27: aload           4
        //    29: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    34: astore          element$iv
        //    36: aload           element$iv
        //    38: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //    41: astore          it
        //    43: iconst_0       
        //    44: istore          $i$a$-firstOrNull-DescriptorKindFilter$toString$predefinedFilterName$1
        //    46: aload           it
        //    48: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getMask:()I
        //    51: aload_0         /* this */
        //    52: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.kindMask:I
        //    55: if_icmpne       62
        //    58: iconst_1       
        //    59: goto            63
        //    62: iconst_0       
        //    63: ifeq            17
        //    66: aload           element$iv
        //    68: goto            72
        //    71: aconst_null    
        //    72: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //    75: dup            
        //    76: ifnull          85
        //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getName:()Ljava/lang/String;
        //    82: goto            87
        //    85: pop            
        //    86: aconst_null    
        //    87: astore_1        /* predefinedFilterName */
        //    88: aload_1         /* predefinedFilterName */
        //    89: dup            
        //    90: ifnull          96
        //    93: goto            260
        //    96: pop            
        //    97: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_MASK_BIT_NAMES:Ljava/util/List;
        //   100: checkcast       Ljava/lang/Iterable;
        //   103: astore_3        /* $this$mapNotNull$iv */
        //   104: iconst_0       
        //   105: istore          $i$f$mapNotNull
        //   107: aload_3         /* $this$mapNotNull$iv */
        //   108: astore          5
        //   110: new             Ljava/util/ArrayList;
        //   113: dup            
        //   114: invokespecial   java/util/ArrayList.<init>:()V
        //   117: checkcast       Ljava/util/Collection;
        //   120: astore          destination$iv$iv
        //   122: iconst_0       
        //   123: istore          $i$f$mapNotNullTo
        //   125: aload           $this$mapNotNullTo$iv$iv
        //   127: astore          $this$forEach$iv$iv$iv
        //   129: iconst_0       
        //   130: istore          $i$f$forEach
        //   132: aload           $this$forEach$iv$iv$iv
        //   134: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   139: astore          10
        //   141: aload           10
        //   143: invokeinterface java/util/Iterator.hasNext:()Z
        //   148: ifeq            235
        //   151: aload           10
        //   153: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   158: astore          element$iv$iv$iv
        //   160: aload           element$iv$iv$iv
        //   162: astore          element$iv$iv
        //   164: iconst_0       
        //   165: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   167: aload           element$iv$iv
        //   169: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   172: astore          it
        //   174: iconst_0       
        //   175: istore          $i$a$-mapNotNull-DescriptorKindFilter$toString$kindString$1
        //   177: aload_0         /* this */
        //   178: aload           it
        //   180: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getMask:()I
        //   183: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //   186: ifeq            197
        //   189: aload           it
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.getName:()Ljava/lang/String;
        //   194: goto            198
        //   197: aconst_null    
        //   198: dup            
        //   199: ifnull          230
        //   202: astore          16
        //   204: iconst_0       
        //   205: istore          17
        //   207: iconst_0       
        //   208: istore          18
        //   210: aload           16
        //   212: astore          it$iv$iv
        //   214: iconst_0       
        //   215: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   217: aload           destination$iv$iv
        //   219: aload           it$iv$iv
        //   221: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   226: pop            
        //   227: goto            231
        //   230: pop            
        //   231: nop            
        //   232: goto            141
        //   235: nop            
        //   236: aload           destination$iv$iv
        //   238: checkcast       Ljava/util/List;
        //   241: checkcast       Ljava/lang/Iterable;
        //   244: ldc             " | "
        //   246: checkcast       Ljava/lang/CharSequence;
        //   249: aconst_null    
        //   250: aconst_null    
        //   251: iconst_0       
        //   252: aconst_null    
        //   253: aconst_null    
        //   254: bipush          62
        //   256: aconst_null    
        //   257: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   260: astore_2        /* kindString */
        //   261: new             Ljava/lang/StringBuilder;
        //   264: dup            
        //   265: invokespecial   java/lang/StringBuilder.<init>:()V
        //   268: ldc             "DescriptorKindFilter("
        //   270: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   273: aload_2         /* kindString */
        //   274: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   277: ldc             ", "
        //   279: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   282: aload_0         /* this */
        //   283: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.excludes:Ljava/util/List;
        //   286: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   289: bipush          41
        //   291: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   294: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   297: areturn        
        //    StackMapTable: 00 0F FF 00 11 00 05 07 00 02 00 00 00 07 00 47 00 00 FC 00 2C 07 00 04 40 01 FF 00 07 00 01 07 00 02 00 00 40 07 00 04 4C 07 00 51 41 07 00 59 48 07 00 59 FF 00 2C 00 0B 07 00 02 00 00 00 00 00 07 00 62 00 00 00 07 00 47 00 00 37 40 07 00 59 5F 07 00 59 00 FF 00 03 00 07 07 00 02 00 00 00 00 00 07 00 62 00 00 FF 00 18 00 01 07 00 02 00 01 07 00 59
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
    public final List<DescriptorKindExclude> getExcludes() {
        return this.excludes;
    }
    
    public DescriptorKindFilter(final int kindMask, @NotNull final List<? extends DescriptorKindExclude> excludes) {
        Intrinsics.checkParameterIsNotNull(excludes, "excludes");
        this.excludes = (List<DescriptorKindExclude>)excludes;
        int mask = kindMask;
        final Iterable $this$forEach$iv = this.excludes;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final DescriptorKindExclude it = (DescriptorKindExclude)element$iv;
            final int n = 0;
            mask &= ~it.getFullyExcludedDescriptorKinds();
        }
        this.kindMask = mask;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    11: iconst_1       
        //    12: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.nextMaskValue:I
        //    15: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    18: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    21: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //    24: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    27: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    30: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    33: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    36: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    39: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //    42: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    45: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    48: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES_MASK:I
        //    51: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    54: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    57: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //    60: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    63: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    66: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //    69: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    72: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.access$nextMask:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;)I
        //    75: iconst_1       
        //    76: isub           
        //    77: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL_KINDS_MASK:I
        //    80: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //    83: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    86: ior            
        //    87: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //    90: ior            
        //    91: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS_MASK:I
        //    94: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //    97: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   100: ior            
        //   101: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   104: ior            
        //   105: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES_MASK:I
        //   108: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   111: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   114: ior            
        //   115: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES_MASK:I
        //   118: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   121: dup            
        //   122: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL_KINDS_MASK:I
        //   125: aconst_null    
        //   126: iconst_2       
        //   127: aconst_null    
        //   128: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   131: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.ALL:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   134: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   137: dup            
        //   138: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES_MASK:I
        //   141: aconst_null    
        //   142: iconst_2       
        //   143: aconst_null    
        //   144: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   147: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CALLABLES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   150: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   153: dup            
        //   154: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK:I
        //   157: aconst_null    
        //   158: iconst_2       
        //   159: aconst_null    
        //   160: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   163: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   166: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   169: dup            
        //   170: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK:I
        //   173: aconst_null    
        //   174: iconst_2       
        //   175: aconst_null    
        //   176: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   179: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.SINGLETON_CLASSIFIERS:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   182: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   185: dup            
        //   186: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES_MASK:I
        //   189: aconst_null    
        //   190: iconst_2       
        //   191: aconst_null    
        //   192: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   195: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.TYPE_ALIASES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   198: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   201: dup            
        //   202: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS_MASK:I
        //   205: aconst_null    
        //   206: iconst_2       
        //   207: aconst_null    
        //   208: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   211: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.CLASSIFIERS:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   214: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   217: dup            
        //   218: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES_MASK:I
        //   221: aconst_null    
        //   222: iconst_2       
        //   223: aconst_null    
        //   224: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   227: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.PACKAGES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   230: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   233: dup            
        //   234: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS_MASK:I
        //   237: aconst_null    
        //   238: iconst_2       
        //   239: aconst_null    
        //   240: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   243: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   246: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   249: dup            
        //   250: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES_MASK:I
        //   253: aconst_null    
        //   254: iconst_2       
        //   255: aconst_null    
        //   256: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   259: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   262: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   265: dup            
        //   266: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES_MASK:I
        //   269: aconst_null    
        //   270: iconst_2       
        //   271: aconst_null    
        //   272: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.<init>:(ILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   275: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VALUES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   278: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //   281: astore_0        /* this_$iv */
        //   282: iconst_0       
        //   283: istore_1        /* $i$f$staticFields */
        //   284: ldc             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;.class
        //   286: invokevirtual   java/lang/Class.getFields:()[Ljava/lang/reflect/Field;
        //   289: dup            
        //   290: ldc             "T::class.java.fields"
        //   292: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   295: astore_2        /* $this$filter$iv$iv */
        //   296: iconst_0       
        //   297: istore_3        /* $i$f$filter */
        //   298: aload_2         /* $this$filter$iv$iv */
        //   299: astore          4
        //   301: new             Ljava/util/ArrayList;
        //   304: dup            
        //   305: invokespecial   java/util/ArrayList.<init>:()V
        //   308: checkcast       Ljava/util/Collection;
        //   311: astore          destination$iv$iv$iv
        //   313: iconst_0       
        //   314: istore          $i$f$filterTo
        //   316: aload           $this$filterTo$iv$iv$iv
        //   318: astore          7
        //   320: aload           7
        //   322: arraylength    
        //   323: istore          8
        //   325: iconst_0       
        //   326: istore          9
        //   328: iload           9
        //   330: iload           8
        //   332: if_icmpge       382
        //   335: aload           7
        //   337: iload           9
        //   339: aaload         
        //   340: astore          element$iv$iv$iv
        //   342: aload           element$iv$iv$iv
        //   344: astore          it$iv
        //   346: iconst_0       
        //   347: istore          $i$a$-filter-DescriptorKindFilter$Companion$staticFields$1$iv
        //   349: aload           it$iv
        //   351: dup            
        //   352: ldc             "it"
        //   354: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   357: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   360: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   363: ifeq            376
        //   366: aload           destination$iv$iv$iv
        //   368: aload           element$iv$iv$iv
        //   370: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   375: pop            
        //   376: iinc            9, 1
        //   379: goto            328
        //   382: aload           destination$iv$iv$iv
        //   384: checkcast       Ljava/util/List;
        //   387: nop            
        //   388: checkcast       Ljava/lang/Iterable;
        //   391: astore_0        /* $this$mapNotNull$iv */
        //   392: iconst_0       
        //   393: istore_1        /* $i$f$mapNotNull */
        //   394: aload_0         /* $this$mapNotNull$iv */
        //   395: astore_2       
        //   396: new             Ljava/util/ArrayList;
        //   399: dup            
        //   400: invokespecial   java/util/ArrayList.<init>:()V
        //   403: checkcast       Ljava/util/Collection;
        //   406: astore_3        /* destination$iv$iv */
        //   407: iconst_0       
        //   408: istore          $i$f$mapNotNullTo
        //   410: aload_2         /* $this$mapNotNullTo$iv$iv */
        //   411: astore          $this$forEach$iv$iv$iv
        //   413: iconst_0       
        //   414: istore          $i$f$forEach
        //   416: aload           $this$forEach$iv$iv$iv
        //   418: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   423: astore          7
        //   425: aload           7
        //   427: invokeinterface java/util/Iterator.hasNext:()Z
        //   432: ifeq            558
        //   435: aload           7
        //   437: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   442: astore          element$iv$iv$iv
        //   444: aload           element$iv$iv$iv
        //   446: astore          element$iv$iv
        //   448: iconst_0       
        //   449: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   451: aload           element$iv$iv
        //   453: checkcast       Ljava/lang/reflect/Field;
        //   456: astore          field
        //   458: iconst_0       
        //   459: istore          $i$a$-mapNotNull-DescriptorKindFilter$Companion$DEBUG_PREDEFINED_FILTERS_MASK_NAMES$1
        //   461: aload           field
        //   463: aconst_null    
        //   464: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   467: dup            
        //   468: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   471: ifne            476
        //   474: pop            
        //   475: aconst_null    
        //   476: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //   479: astore          filter
        //   481: aload           filter
        //   483: ifnull          520
        //   486: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   489: dup            
        //   490: aload           filter
        //   492: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.kindMask:I
        //   495: aload           field
        //   497: dup            
        //   498: ldc_w           "field"
        //   501: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   504: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   507: dup            
        //   508: ldc_w           "field.name"
        //   511: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   514: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.<init>:(ILjava/lang/String;)V
        //   517: goto            521
        //   520: aconst_null    
        //   521: nop            
        //   522: dup            
        //   523: ifnull          553
        //   526: astore          14
        //   528: iconst_0       
        //   529: istore          15
        //   531: iconst_0       
        //   532: istore          16
        //   534: aload           14
        //   536: astore          it$iv$iv
        //   538: iconst_0       
        //   539: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   541: aload_3         /* destination$iv$iv */
        //   542: aload           it$iv$iv
        //   544: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   549: pop            
        //   550: goto            554
        //   553: pop            
        //   554: nop            
        //   555: goto            425
        //   558: nop            
        //   559: aload_3         /* destination$iv$iv */
        //   560: checkcast       Ljava/util/List;
        //   563: checkcast       Ljava/lang/Iterable;
        //   566: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   569: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_PREDEFINED_FILTERS_MASK_NAMES:Ljava/util/List;
        //   572: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //   575: astore_0        /* this_$iv */
        //   576: iconst_0       
        //   577: istore_1        /* $i$f$staticFields */
        //   578: ldc             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;.class
        //   580: invokevirtual   java/lang/Class.getFields:()[Ljava/lang/reflect/Field;
        //   583: dup            
        //   584: ldc             "T::class.java.fields"
        //   586: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   589: astore_2        /* $this$filter$iv$iv */
        //   590: iconst_0       
        //   591: istore_3        /* $i$f$filter */
        //   592: aload_2         /* $this$filter$iv$iv */
        //   593: astore          4
        //   595: new             Ljava/util/ArrayList;
        //   598: dup            
        //   599: invokespecial   java/util/ArrayList.<init>:()V
        //   602: checkcast       Ljava/util/Collection;
        //   605: astore          destination$iv$iv$iv
        //   607: iconst_0       
        //   608: istore          $i$f$filterTo
        //   610: aload           $this$filterTo$iv$iv$iv
        //   612: astore          7
        //   614: aload           7
        //   616: arraylength    
        //   617: istore          8
        //   619: iconst_0       
        //   620: istore          9
        //   622: iload           9
        //   624: iload           8
        //   626: if_icmpge       676
        //   629: aload           7
        //   631: iload           9
        //   633: aaload         
        //   634: astore          element$iv$iv$iv
        //   636: aload           element$iv$iv$iv
        //   638: astore          it$iv
        //   640: iconst_0       
        //   641: istore          $i$a$-filter-DescriptorKindFilter$Companion$staticFields$1$iv
        //   643: aload           it$iv
        //   645: dup            
        //   646: ldc             "it"
        //   648: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   651: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   654: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   657: ifeq            670
        //   660: aload           destination$iv$iv$iv
        //   662: aload           element$iv$iv$iv
        //   664: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   669: pop            
        //   670: iinc            9, 1
        //   673: goto            622
        //   676: aload           destination$iv$iv$iv
        //   678: checkcast       Ljava/util/List;
        //   681: nop            
        //   682: checkcast       Ljava/lang/Iterable;
        //   685: astore_0        /* $this$filter$iv */
        //   686: iconst_0       
        //   687: istore_1        /* $i$f$filter */
        //   688: aload_0         /* $this$filter$iv */
        //   689: astore_2       
        //   690: new             Ljava/util/ArrayList;
        //   693: dup            
        //   694: invokespecial   java/util/ArrayList.<init>:()V
        //   697: checkcast       Ljava/util/Collection;
        //   700: astore_3        /* destination$iv$iv */
        //   701: iconst_0       
        //   702: istore          $i$f$filterTo
        //   704: aload_2         /* $this$filterTo$iv$iv */
        //   705: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   710: astore          5
        //   712: aload           5
        //   714: invokeinterface java/util/Iterator.hasNext:()Z
        //   719: ifeq            773
        //   722: aload           5
        //   724: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   729: astore          element$iv$iv
        //   731: aload           element$iv$iv
        //   733: checkcast       Ljava/lang/reflect/Field;
        //   736: astore          it
        //   738: iconst_0       
        //   739: istore          $i$a$-filter-DescriptorKindFilter$Companion$DEBUG_MASK_BIT_NAMES$1
        //   741: aload           it
        //   743: dup            
        //   744: ldc             "it"
        //   746: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   749: invokevirtual   java/lang/reflect/Field.getType:()Ljava/lang/Class;
        //   752: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   755: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   758: ifeq            712
        //   761: aload_3         /* destination$iv$iv */
        //   762: aload           element$iv$iv
        //   764: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   769: pop            
        //   770: goto            712
        //   773: aload_3         /* destination$iv$iv */
        //   774: checkcast       Ljava/util/List;
        //   777: checkcast       Ljava/lang/Iterable;
        //   780: astore_0        /* $this$mapNotNull$iv */
        //   781: iconst_0       
        //   782: istore_1        /* $i$f$mapNotNull */
        //   783: aload_0         /* $this$mapNotNull$iv */
        //   784: astore_2       
        //   785: new             Ljava/util/ArrayList;
        //   788: dup            
        //   789: invokespecial   java/util/ArrayList.<init>:()V
        //   792: checkcast       Ljava/util/Collection;
        //   795: astore_3        /* destination$iv$iv */
        //   796: iconst_0       
        //   797: istore          $i$f$mapNotNullTo
        //   799: aload_2         /* $this$mapNotNullTo$iv$iv */
        //   800: astore          $this$forEach$iv$iv$iv
        //   802: iconst_0       
        //   803: istore          $i$f$forEach
        //   805: aload           $this$forEach$iv$iv$iv
        //   807: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   812: astore          7
        //   814: aload           7
        //   816: invokeinterface java/util/Iterator.hasNext:()Z
        //   821: ifeq            971
        //   824: aload           7
        //   826: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   831: astore          element$iv$iv$iv
        //   833: aload           element$iv$iv$iv
        //   835: astore          element$iv$iv
        //   837: iconst_0       
        //   838: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   840: aload           element$iv$iv
        //   842: checkcast       Ljava/lang/reflect/Field;
        //   845: astore          field
        //   847: iconst_0       
        //   848: istore          $i$a$-mapNotNull-DescriptorKindFilter$Companion$DEBUG_MASK_BIT_NAMES$2
        //   850: aload           field
        //   852: aconst_null    
        //   853: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   856: dup            
        //   857: ifnonnull       871
        //   860: new             Lkotlin/TypeCastException;
        //   863: dup            
        //   864: ldc_w           "null cannot be cast to non-null type kotlin.Int"
        //   867: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   870: athrow         
        //   871: checkcast       Ljava/lang/Integer;
        //   874: invokevirtual   java/lang/Integer.intValue:()I
        //   877: istore          mask
        //   879: iload           mask
        //   881: iload           mask
        //   883: iload           mask
        //   885: ineg           
        //   886: iand           
        //   887: if_icmpne       894
        //   890: iconst_1       
        //   891: goto            895
        //   894: iconst_0       
        //   895: istore          isOneBitMask
        //   897: iload           isOneBitMask
        //   899: ifeq            933
        //   902: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName;
        //   905: dup            
        //   906: iload           mask
        //   908: aload           field
        //   910: dup            
        //   911: ldc_w           "field"
        //   914: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   917: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   920: dup            
        //   921: ldc_w           "field.name"
        //   924: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   927: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion$MaskToName.<init>:(ILjava/lang/String;)V
        //   930: goto            934
        //   933: aconst_null    
        //   934: nop            
        //   935: dup            
        //   936: ifnull          966
        //   939: astore          15
        //   941: iconst_0       
        //   942: istore          16
        //   944: iconst_0       
        //   945: istore          17
        //   947: aload           15
        //   949: astore          it$iv$iv
        //   951: iconst_0       
        //   952: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   954: aload_3         /* destination$iv$iv */
        //   955: aload           it$iv$iv
        //   957: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   962: pop            
        //   963: goto            967
        //   966: pop            
        //   967: nop            
        //   968: goto            814
        //   971: nop            
        //   972: aload_3         /* destination$iv$iv */
        //   973: checkcast       Ljava/util/List;
        //   976: checkcast       Ljava/lang/Iterable;
        //   979: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   982: putstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.DEBUG_MASK_BIT_NAMES:Ljava/util/List;
        //   985: return         
        //    StackMapTable: 00 18 FF 01 48 00 0A 00 00 00 00 00 07 00 62 00 07 00 F9 01 01 00 00 2F FF 00 05 00 06 00 00 00 00 00 07 00 62 00 00 FF 00 2A 00 08 00 00 00 07 00 62 00 00 00 07 00 47 00 00 FF 00 32 00 0C 00 00 00 07 00 62 00 00 00 07 00 47 00 00 00 07 00 FC 00 01 07 00 04 FF 00 2B 00 08 00 00 00 07 00 62 00 00 00 07 00 47 00 00 40 07 00 51 5F 07 00 51 00 FF 00 03 00 04 00 00 00 07 00 62 00 00 FF 00 3F 00 0A 00 00 00 00 00 07 00 62 00 07 00 F9 01 01 00 00 2F FF 00 05 00 06 00 00 00 00 00 07 00 62 00 00 FF 00 23 00 06 00 00 00 07 00 62 00 07 00 47 00 00 F9 00 3C FF 00 28 00 08 00 00 00 07 00 62 00 00 00 07 00 47 00 00 FF 00 38 00 0C 00 00 00 07 00 62 00 00 00 07 00 47 00 00 00 07 00 FC 00 01 07 00 04 FD 00 16 00 01 40 01 FF 00 25 00 08 00 00 00 07 00 62 00 00 00 07 00 47 00 00 40 07 00 51 5F 07 00 51 00 FF 00 03 00 04 00 00 00 07 00 62 00 00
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
    
    public static final /* synthetic */ int access$getNextMaskValue$cp() {
        return DescriptorKindFilter.nextMaskValue;
    }
    
    public static final /* synthetic */ void access$setNextMaskValue$cp(final int <set-?>) {
        DescriptorKindFilter.nextMaskValue = <set-?>;
    }
    
    public static final /* synthetic */ int access$getNON_SINGLETON_CLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
    }
    
    public static final /* synthetic */ int access$getSINGLETON_CLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
    }
    
    public static final /* synthetic */ int access$getTYPE_ALIASES_MASK$cp() {
        return DescriptorKindFilter.TYPE_ALIASES_MASK;
    }
    
    public static final /* synthetic */ int access$getPACKAGES_MASK$cp() {
        return DescriptorKindFilter.PACKAGES_MASK;
    }
    
    public static final /* synthetic */ int access$getFUNCTIONS_MASK$cp() {
        return DescriptorKindFilter.FUNCTIONS_MASK;
    }
    
    public static final /* synthetic */ int access$getVARIABLES_MASK$cp() {
        return DescriptorKindFilter.VARIABLES_MASK;
    }
    
    public static final /* synthetic */ int access$getALL_KINDS_MASK$cp() {
        return DescriptorKindFilter.ALL_KINDS_MASK;
    }
    
    public static final /* synthetic */ int access$getCLASSIFIERS_MASK$cp() {
        return DescriptorKindFilter.CLASSIFIERS_MASK;
    }
    
    public static final class Companion
    {
        private final int nextMask() {
            final int $this$apply = DescriptorKindFilter.access$getNextMaskValue$cp();
            final int n = 0;
            DescriptorKindFilter.access$setNextMaskValue$cp(DescriptorKindFilter.access$getNextMaskValue$cp() << 1);
            return $this$apply;
        }
        
        public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getNON_SINGLETON_CLASSIFIERS_MASK$cp();
        }
        
        public final int getSINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getSINGLETON_CLASSIFIERS_MASK$cp();
        }
        
        public final int getTYPE_ALIASES_MASK() {
            return DescriptorKindFilter.access$getTYPE_ALIASES_MASK$cp();
        }
        
        public final int getPACKAGES_MASK() {
            return DescriptorKindFilter.access$getPACKAGES_MASK$cp();
        }
        
        public final int getFUNCTIONS_MASK() {
            return DescriptorKindFilter.access$getFUNCTIONS_MASK$cp();
        }
        
        public final int getVARIABLES_MASK() {
            return DescriptorKindFilter.access$getVARIABLES_MASK$cp();
        }
        
        public final int getALL_KINDS_MASK() {
            return DescriptorKindFilter.access$getALL_KINDS_MASK$cp();
        }
        
        public final int getCLASSIFIERS_MASK() {
            return DescriptorKindFilter.access$getCLASSIFIERS_MASK$cp();
        }
        
        private Companion() {
        }
        
        private static final class MaskToName
        {
            private final int mask;
            @NotNull
            private final String name;
            
            public final int getMask() {
                return this.mask;
            }
            
            @NotNull
            public final String getName() {
                return this.name;
            }
            
            public MaskToName(final int mask, @NotNull final String name) {
                Intrinsics.checkParameterIsNotNull(name, "name");
                this.mask = mask;
                this.name = name;
            }
        }
    }
}
