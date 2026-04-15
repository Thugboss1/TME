// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import java.util.Set;

public enum DescriptorRendererModifier
{
    public static final enum DescriptorRendererModifier VISIBILITY;
    public static final enum DescriptorRendererModifier MODALITY;
    public static final enum DescriptorRendererModifier OVERRIDE;
    public static final enum DescriptorRendererModifier ANNOTATIONS;
    public static final enum DescriptorRendererModifier INNER;
    public static final enum DescriptorRendererModifier MEMBER_KIND;
    public static final enum DescriptorRendererModifier DATA;
    public static final enum DescriptorRendererModifier INLINE;
    public static final enum DescriptorRendererModifier EXPECT;
    public static final enum DescriptorRendererModifier ACTUAL;
    public static final enum DescriptorRendererModifier CONST;
    public static final enum DescriptorRendererModifier LATEINIT;
    private final boolean includeByDefault;
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> DEFAULTS;
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> ALL;
    public static final Companion Companion;
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: anewarray       Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //     5: dup            
        //     6: dup            
        //     7: iconst_0       
        //     8: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    11: dup            
        //    12: ldc             "VISIBILITY"
        //    14: iconst_0       
        //    15: iconst_1       
        //    16: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    19: dup            
        //    20: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.VISIBILITY:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    23: aastore        
        //    24: dup            
        //    25: iconst_1       
        //    26: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    29: dup            
        //    30: ldc             "MODALITY"
        //    32: iconst_1       
        //    33: iconst_1       
        //    34: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    37: dup            
        //    38: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.MODALITY:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    41: aastore        
        //    42: dup            
        //    43: iconst_2       
        //    44: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    47: dup            
        //    48: ldc             "OVERRIDE"
        //    50: iconst_2       
        //    51: iconst_1       
        //    52: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    55: dup            
        //    56: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.OVERRIDE:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    59: aastore        
        //    60: dup            
        //    61: iconst_3       
        //    62: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    65: dup            
        //    66: ldc             "ANNOTATIONS"
        //    68: iconst_3       
        //    69: iconst_0       
        //    70: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    73: dup            
        //    74: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ANNOTATIONS:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    77: aastore        
        //    78: dup            
        //    79: iconst_4       
        //    80: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    83: dup            
        //    84: ldc             "INNER"
        //    86: iconst_4       
        //    87: iconst_1       
        //    88: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    91: dup            
        //    92: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.INNER:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    95: aastore        
        //    96: dup            
        //    97: iconst_5       
        //    98: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   101: dup            
        //   102: ldc             "MEMBER_KIND"
        //   104: iconst_5       
        //   105: iconst_1       
        //   106: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   109: dup            
        //   110: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.MEMBER_KIND:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   113: aastore        
        //   114: dup            
        //   115: bipush          6
        //   117: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   120: dup            
        //   121: ldc             "DATA"
        //   123: bipush          6
        //   125: iconst_1       
        //   126: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   129: dup            
        //   130: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.DATA:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   133: aastore        
        //   134: dup            
        //   135: bipush          7
        //   137: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   140: dup            
        //   141: ldc             "INLINE"
        //   143: bipush          7
        //   145: iconst_1       
        //   146: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   149: dup            
        //   150: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.INLINE:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   153: aastore        
        //   154: dup            
        //   155: bipush          8
        //   157: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   160: dup            
        //   161: ldc             "EXPECT"
        //   163: bipush          8
        //   165: iconst_1       
        //   166: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   169: dup            
        //   170: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.EXPECT:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   173: aastore        
        //   174: dup            
        //   175: bipush          9
        //   177: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   180: dup            
        //   181: ldc             "ACTUAL"
        //   183: bipush          9
        //   185: iconst_1       
        //   186: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   189: dup            
        //   190: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ACTUAL:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   193: aastore        
        //   194: dup            
        //   195: bipush          10
        //   197: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   200: dup            
        //   201: ldc             "CONST"
        //   203: bipush          10
        //   205: iconst_1       
        //   206: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   209: dup            
        //   210: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.CONST:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   213: aastore        
        //   214: dup            
        //   215: bipush          11
        //   217: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   220: dup            
        //   221: ldc             "LATEINIT"
        //   223: bipush          11
        //   225: iconst_1       
        //   226: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   229: dup            
        //   230: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.LATEINIT:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   233: aastore        
        //   234: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.$VALUES:[Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   237: new             Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion;
        //   240: dup            
        //   241: aconst_null    
        //   242: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   245: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.Companion:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion;
        //   248: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.values:()[Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   251: astore_0       
        //   252: astore          11
        //   254: iconst_0       
        //   255: istore_1        /* $i$f$filter */
        //   256: aload_0         /* $this$filter$iv */
        //   257: astore_2       
        //   258: new             Ljava/util/ArrayList;
        //   261: dup            
        //   262: invokespecial   java/util/ArrayList.<init>:()V
        //   265: checkcast       Ljava/util/Collection;
        //   268: astore_3        /* destination$iv$iv */
        //   269: iconst_0       
        //   270: istore          $i$f$filterTo
        //   272: aload_2         /* $this$filterTo$iv$iv */
        //   273: astore          5
        //   275: aload           5
        //   277: arraylength    
        //   278: istore          6
        //   280: iconst_0       
        //   281: istore          7
        //   283: iload           7
        //   285: iload           6
        //   287: if_icmpge       327
        //   290: aload           5
        //   292: iload           7
        //   294: aaload         
        //   295: astore          element$iv$iv
        //   297: aload           element$iv$iv
        //   299: astore          it
        //   301: iconst_0       
        //   302: istore          $i$a$-filter-DescriptorRendererModifier$Companion$DEFAULTS$1
        //   304: aload           it
        //   306: getfield        kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.includeByDefault:Z
        //   309: ifeq            321
        //   312: aload_3         /* destination$iv$iv */
        //   313: aload           element$iv$iv
        //   315: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   320: pop            
        //   321: iinc            7, 1
        //   324: goto            283
        //   327: aload_3         /* destination$iv$iv */
        //   328: checkcast       Ljava/util/List;
        //   331: astore          12
        //   333: aload           11
        //   335: aload           12
        //   337: checkcast       Ljava/lang/Iterable;
        //   340: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   343: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.DEFAULTS:Ljava/util/Set;
        //   346: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.values:()[Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   349: invokestatic    kotlin/collections/ArraysKt.toSet:([Ljava/lang/Object;)Ljava/util/Set;
        //   352: putstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ALL:Ljava/util/Set;
        //   355: return         
        //    StackMapTable: 00 03 FF 01 1B 00 0C 00 00 00 07 00 5C 00 07 00 5D 01 01 00 00 00 07 00 5D 00 00 25 FF 00 05 00 0C 00 00 00 07 00 5C 00 00 00 00 00 00 00 07 00 5D 00 00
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
    
    private DescriptorRendererModifier(final boolean includeByDefault) {
        this.includeByDefault = includeByDefault;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
