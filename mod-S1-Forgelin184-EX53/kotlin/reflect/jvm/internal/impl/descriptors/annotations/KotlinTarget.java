// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

public enum KotlinTarget
{
    public static final enum KotlinTarget CLASS;
    public static final enum KotlinTarget ANNOTATION_CLASS;
    public static final enum KotlinTarget TYPE_PARAMETER;
    public static final enum KotlinTarget PROPERTY;
    public static final enum KotlinTarget FIELD;
    public static final enum KotlinTarget LOCAL_VARIABLE;
    public static final enum KotlinTarget VALUE_PARAMETER;
    public static final enum KotlinTarget CONSTRUCTOR;
    public static final enum KotlinTarget FUNCTION;
    public static final enum KotlinTarget PROPERTY_GETTER;
    public static final enum KotlinTarget PROPERTY_SETTER;
    public static final enum KotlinTarget TYPE;
    public static final enum KotlinTarget EXPRESSION;
    public static final enum KotlinTarget FILE;
    public static final enum KotlinTarget TYPEALIAS;
    public static final enum KotlinTarget TYPE_PROJECTION;
    public static final enum KotlinTarget STAR_PROJECTION;
    public static final enum KotlinTarget PROPERTY_PARAMETER;
    public static final enum KotlinTarget CLASS_ONLY;
    public static final enum KotlinTarget OBJECT;
    public static final enum KotlinTarget COMPANION_OBJECT;
    public static final enum KotlinTarget INTERFACE;
    public static final enum KotlinTarget ENUM_CLASS;
    public static final enum KotlinTarget ENUM_ENTRY;
    public static final enum KotlinTarget LOCAL_CLASS;
    public static final enum KotlinTarget LOCAL_FUNCTION;
    public static final enum KotlinTarget MEMBER_FUNCTION;
    public static final enum KotlinTarget TOP_LEVEL_FUNCTION;
    public static final enum KotlinTarget MEMBER_PROPERTY;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITH_DELEGATE;
    public static final enum KotlinTarget TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final enum KotlinTarget INITIALIZER;
    public static final enum KotlinTarget DESTRUCTURING_DECLARATION;
    public static final enum KotlinTarget LAMBDA_EXPRESSION;
    public static final enum KotlinTarget ANONYMOUS_FUNCTION;
    public static final enum KotlinTarget OBJECT_LITERAL;
    @NotNull
    private final String description;
    private final boolean isDefault;
    private static final HashMap<String, KotlinTarget> map;
    @NotNull
    private static final Set<KotlinTarget> DEFAULT_TARGET_SET;
    @NotNull
    private static final Set<KotlinTarget> ALL_TARGET_SET;
    @NotNull
    private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING;
    public static final Companion Companion;
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: anewarray       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //     5: dup            
        //     6: dup            
        //     7: iconst_0       
        //     8: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    11: dup            
        //    12: ldc             "CLASS"
        //    14: iconst_0       
        //    15: ldc             "class"
        //    17: iconst_0       
        //    18: iconst_2       
        //    19: aconst_null    
        //    20: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    23: dup            
        //    24: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    27: aastore        
        //    28: dup            
        //    29: iconst_1       
        //    30: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    33: dup            
        //    34: ldc             "ANNOTATION_CLASS"
        //    36: iconst_1       
        //    37: ldc             "annotation class"
        //    39: iconst_0       
        //    40: iconst_2       
        //    41: aconst_null    
        //    42: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    45: dup            
        //    46: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANNOTATION_CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    49: aastore        
        //    50: dup            
        //    51: iconst_2       
        //    52: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    55: dup            
        //    56: ldc             "TYPE_PARAMETER"
        //    58: iconst_2       
        //    59: ldc             "type parameter"
        //    61: iconst_0       
        //    62: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //    65: dup            
        //    66: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    69: aastore        
        //    70: dup            
        //    71: iconst_3       
        //    72: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    75: dup            
        //    76: ldc             "PROPERTY"
        //    78: iconst_3       
        //    79: ldc             "property"
        //    81: iconst_0       
        //    82: iconst_2       
        //    83: aconst_null    
        //    84: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    87: dup            
        //    88: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    91: aastore        
        //    92: dup            
        //    93: iconst_4       
        //    94: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //    97: dup            
        //    98: ldc             "FIELD"
        //   100: iconst_4       
        //   101: ldc             "field"
        //   103: iconst_0       
        //   104: iconst_2       
        //   105: aconst_null    
        //   106: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   109: dup            
        //   110: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   113: aastore        
        //   114: dup            
        //   115: iconst_5       
        //   116: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   119: dup            
        //   120: ldc             "LOCAL_VARIABLE"
        //   122: iconst_5       
        //   123: ldc             "local variable"
        //   125: iconst_0       
        //   126: iconst_2       
        //   127: aconst_null    
        //   128: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   131: dup            
        //   132: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_VARIABLE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   135: aastore        
        //   136: dup            
        //   137: bipush          6
        //   139: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   142: dup            
        //   143: ldc             "VALUE_PARAMETER"
        //   145: bipush          6
        //   147: ldc             "value parameter"
        //   149: iconst_0       
        //   150: iconst_2       
        //   151: aconst_null    
        //   152: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   155: dup            
        //   156: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   159: aastore        
        //   160: dup            
        //   161: bipush          7
        //   163: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   166: dup            
        //   167: ldc             "CONSTRUCTOR"
        //   169: bipush          7
        //   171: ldc             "constructor"
        //   173: iconst_0       
        //   174: iconst_2       
        //   175: aconst_null    
        //   176: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   179: dup            
        //   180: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CONSTRUCTOR:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   183: aastore        
        //   184: dup            
        //   185: bipush          8
        //   187: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   190: dup            
        //   191: ldc             "FUNCTION"
        //   193: bipush          8
        //   195: ldc             "function"
        //   197: iconst_0       
        //   198: iconst_2       
        //   199: aconst_null    
        //   200: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   203: dup            
        //   204: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FUNCTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   207: aastore        
        //   208: dup            
        //   209: bipush          9
        //   211: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   214: dup            
        //   215: ldc             "PROPERTY_GETTER"
        //   217: bipush          9
        //   219: ldc             "getter"
        //   221: iconst_0       
        //   222: iconst_2       
        //   223: aconst_null    
        //   224: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   227: dup            
        //   228: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   231: aastore        
        //   232: dup            
        //   233: bipush          10
        //   235: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   238: dup            
        //   239: ldc             "PROPERTY_SETTER"
        //   241: bipush          10
        //   243: ldc             "setter"
        //   245: iconst_0       
        //   246: iconst_2       
        //   247: aconst_null    
        //   248: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   251: dup            
        //   252: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   255: aastore        
        //   256: dup            
        //   257: bipush          11
        //   259: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   262: dup            
        //   263: ldc             "TYPE"
        //   265: bipush          11
        //   267: ldc             "type usage"
        //   269: iconst_0       
        //   270: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   273: dup            
        //   274: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   277: aastore        
        //   278: dup            
        //   279: bipush          12
        //   281: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   284: dup            
        //   285: ldc             "EXPRESSION"
        //   287: bipush          12
        //   289: ldc             "expression"
        //   291: iconst_0       
        //   292: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   295: dup            
        //   296: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.EXPRESSION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   299: aastore        
        //   300: dup            
        //   301: bipush          13
        //   303: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   306: dup            
        //   307: ldc             "FILE"
        //   309: bipush          13
        //   311: ldc             "file"
        //   313: iconst_0       
        //   314: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   317: dup            
        //   318: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   321: aastore        
        //   322: dup            
        //   323: bipush          14
        //   325: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   328: dup            
        //   329: ldc             "TYPEALIAS"
        //   331: bipush          14
        //   333: ldc             "typealias"
        //   335: iconst_0       
        //   336: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   339: dup            
        //   340: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPEALIAS:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   343: aastore        
        //   344: dup            
        //   345: bipush          15
        //   347: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   350: dup            
        //   351: ldc             "TYPE_PROJECTION"
        //   353: bipush          15
        //   355: ldc             "type projection"
        //   357: iconst_0       
        //   358: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   361: dup            
        //   362: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TYPE_PROJECTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   365: aastore        
        //   366: dup            
        //   367: bipush          16
        //   369: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   372: dup            
        //   373: ldc             "STAR_PROJECTION"
        //   375: bipush          16
        //   377: ldc             "star projection"
        //   379: iconst_0       
        //   380: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   383: dup            
        //   384: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.STAR_PROJECTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   387: aastore        
        //   388: dup            
        //   389: bipush          17
        //   391: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   394: dup            
        //   395: ldc             "PROPERTY_PARAMETER"
        //   397: bipush          17
        //   399: ldc             "property constructor parameter"
        //   401: iconst_0       
        //   402: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   405: dup            
        //   406: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   409: aastore        
        //   410: dup            
        //   411: bipush          18
        //   413: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   416: dup            
        //   417: ldc             "CLASS_ONLY"
        //   419: bipush          18
        //   421: ldc             "class"
        //   423: iconst_0       
        //   424: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   427: dup            
        //   428: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.CLASS_ONLY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   431: aastore        
        //   432: dup            
        //   433: bipush          19
        //   435: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   438: dup            
        //   439: ldc             "OBJECT"
        //   441: bipush          19
        //   443: ldc             "object"
        //   445: iconst_0       
        //   446: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   449: dup            
        //   450: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   453: aastore        
        //   454: dup            
        //   455: bipush          20
        //   457: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   460: dup            
        //   461: ldc             "COMPANION_OBJECT"
        //   463: bipush          20
        //   465: ldc             "companion object"
        //   467: iconst_0       
        //   468: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   471: dup            
        //   472: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.COMPANION_OBJECT:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   475: aastore        
        //   476: dup            
        //   477: bipush          21
        //   479: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   482: dup            
        //   483: ldc             "INTERFACE"
        //   485: bipush          21
        //   487: ldc             "interface"
        //   489: iconst_0       
        //   490: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   493: dup            
        //   494: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INTERFACE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   497: aastore        
        //   498: dup            
        //   499: bipush          22
        //   501: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   504: dup            
        //   505: ldc             "ENUM_CLASS"
        //   507: bipush          22
        //   509: ldc             "enum class"
        //   511: iconst_0       
        //   512: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   515: dup            
        //   516: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   519: aastore        
        //   520: dup            
        //   521: bipush          23
        //   523: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   526: dup            
        //   527: ldc             "ENUM_ENTRY"
        //   529: bipush          23
        //   531: ldc             "enum entry"
        //   533: iconst_0       
        //   534: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   537: dup            
        //   538: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ENUM_ENTRY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   541: aastore        
        //   542: dup            
        //   543: bipush          24
        //   545: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   548: dup            
        //   549: ldc             "LOCAL_CLASS"
        //   551: bipush          24
        //   553: ldc             "local class"
        //   555: iconst_0       
        //   556: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   559: dup            
        //   560: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   563: aastore        
        //   564: dup            
        //   565: bipush          25
        //   567: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   570: dup            
        //   571: ldc             "LOCAL_FUNCTION"
        //   573: bipush          25
        //   575: ldc             "local function"
        //   577: iconst_0       
        //   578: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   581: dup            
        //   582: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LOCAL_FUNCTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   585: aastore        
        //   586: dup            
        //   587: bipush          26
        //   589: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   592: dup            
        //   593: ldc             "MEMBER_FUNCTION"
        //   595: bipush          26
        //   597: ldc             "member function"
        //   599: iconst_0       
        //   600: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   603: dup            
        //   604: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_FUNCTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   607: aastore        
        //   608: dup            
        //   609: bipush          27
        //   611: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   614: dup            
        //   615: ldc             "TOP_LEVEL_FUNCTION"
        //   617: bipush          27
        //   619: ldc             "top level function"
        //   621: iconst_0       
        //   622: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   625: dup            
        //   626: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_FUNCTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   629: aastore        
        //   630: dup            
        //   631: bipush          28
        //   633: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   636: dup            
        //   637: ldc             "MEMBER_PROPERTY"
        //   639: bipush          28
        //   641: ldc             "member property"
        //   643: iconst_0       
        //   644: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   647: dup            
        //   648: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   651: aastore        
        //   652: dup            
        //   653: bipush          29
        //   655: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   658: dup            
        //   659: ldc             "MEMBER_PROPERTY_WITH_BACKING_FIELD"
        //   661: bipush          29
        //   663: ldc             "member property with backing field"
        //   665: iconst_0       
        //   666: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   669: dup            
        //   670: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITH_BACKING_FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   673: aastore        
        //   674: dup            
        //   675: bipush          30
        //   677: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   680: dup            
        //   681: ldc             "MEMBER_PROPERTY_WITH_DELEGATE"
        //   683: bipush          30
        //   685: ldc             "member property with delegate"
        //   687: iconst_0       
        //   688: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   691: dup            
        //   692: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITH_DELEGATE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   695: aastore        
        //   696: dup            
        //   697: bipush          31
        //   699: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   702: dup            
        //   703: ldc             "MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE"
        //   705: bipush          31
        //   707: ldc             "member property without backing field or delegate"
        //   709: iconst_0       
        //   710: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   713: dup            
        //   714: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   717: aastore        
        //   718: dup            
        //   719: bipush          32
        //   721: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   724: dup            
        //   725: ldc             "TOP_LEVEL_PROPERTY"
        //   727: bipush          32
        //   729: ldc             "top level property"
        //   731: iconst_0       
        //   732: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   735: dup            
        //   736: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   739: aastore        
        //   740: dup            
        //   741: bipush          33
        //   743: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   746: dup            
        //   747: ldc             "TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD"
        //   749: bipush          33
        //   751: ldc             "top level property with backing field"
        //   753: iconst_0       
        //   754: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   757: dup            
        //   758: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   761: aastore        
        //   762: dup            
        //   763: bipush          34
        //   765: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   768: dup            
        //   769: ldc             "TOP_LEVEL_PROPERTY_WITH_DELEGATE"
        //   771: bipush          34
        //   773: ldc             "top level property with delegate"
        //   775: iconst_0       
        //   776: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   779: dup            
        //   780: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITH_DELEGATE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   783: aastore        
        //   784: dup            
        //   785: bipush          35
        //   787: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   790: dup            
        //   791: ldc             "TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE"
        //   793: bipush          35
        //   795: ldc             "top level property without backing field or delegate"
        //   797: iconst_0       
        //   798: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   801: dup            
        //   802: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   805: aastore        
        //   806: dup            
        //   807: bipush          36
        //   809: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   812: dup            
        //   813: ldc_w           "INITIALIZER"
        //   816: bipush          36
        //   818: ldc_w           "initializer"
        //   821: iconst_0       
        //   822: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   825: dup            
        //   826: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.INITIALIZER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   829: aastore        
        //   830: dup            
        //   831: bipush          37
        //   833: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   836: dup            
        //   837: ldc_w           "DESTRUCTURING_DECLARATION"
        //   840: bipush          37
        //   842: ldc_w           "destructuring declaration"
        //   845: iconst_0       
        //   846: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   849: dup            
        //   850: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.DESTRUCTURING_DECLARATION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   853: aastore        
        //   854: dup            
        //   855: bipush          38
        //   857: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   860: dup            
        //   861: ldc_w           "LAMBDA_EXPRESSION"
        //   864: bipush          38
        //   866: ldc_w           "lambda expression"
        //   869: iconst_0       
        //   870: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   873: dup            
        //   874: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.LAMBDA_EXPRESSION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   877: aastore        
        //   878: dup            
        //   879: bipush          39
        //   881: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   884: dup            
        //   885: ldc_w           "ANONYMOUS_FUNCTION"
        //   888: bipush          39
        //   890: ldc_w           "anonymous function"
        //   893: iconst_0       
        //   894: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   897: dup            
        //   898: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ANONYMOUS_FUNCTION:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   901: aastore        
        //   902: dup            
        //   903: bipush          40
        //   905: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   908: dup            
        //   909: ldc_w           "OBJECT_LITERAL"
        //   912: bipush          40
        //   914: ldc_w           "object literal"
        //   917: iconst_0       
        //   918: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.<init>:(Ljava/lang/String;ILjava/lang/String;Z)V
        //   921: dup            
        //   922: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.OBJECT_LITERAL:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   925: aastore        
        //   926: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.$VALUES:[Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   929: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion;
        //   932: dup            
        //   933: aconst_null    
        //   934: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   937: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget$Companion;
        //   940: new             Ljava/util/HashMap;
        //   943: dup            
        //   944: invokespecial   java/util/HashMap.<init>:()V
        //   947: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.map:Ljava/util/HashMap;
        //   950: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.values:()[Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   953: astore_2       
        //   954: aload_2        
        //   955: arraylength    
        //   956: istore_3       
        //   957: iconst_0       
        //   958: istore_1       
        //   959: iload_1        
        //   960: iload_3        
        //   961: if_icmpge       991
        //   964: aload_2        
        //   965: iload_1        
        //   966: aaload         
        //   967: astore_0        /* target */
        //   968: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.map:Ljava/util/HashMap;
        //   971: checkcast       Ljava/util/Map;
        //   974: aload_0         /* target */
        //   975: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.name:()Ljava/lang/String;
        //   978: aload_0         /* target */
        //   979: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   984: pop            
        //   985: iinc            1, 1
        //   988: goto            959
        //   991: nop            
        //   992: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.values:()[Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   995: astore_0       
        //   996: astore          11
        //   998: iconst_0       
        //   999: istore_1        /* $i$f$filter */
        //  1000: aload_0         /* $this$filter$iv */
        //  1001: astore_2       
        //  1002: new             Ljava/util/ArrayList;
        //  1005: dup            
        //  1006: invokespecial   java/util/ArrayList.<init>:()V
        //  1009: checkcast       Ljava/util/Collection;
        //  1012: astore_3        /* destination$iv$iv */
        //  1013: iconst_0       
        //  1014: istore          $i$f$filterTo
        //  1016: aload_2         /* $this$filterTo$iv$iv */
        //  1017: astore          5
        //  1019: aload           5
        //  1021: arraylength    
        //  1022: istore          6
        //  1024: iconst_0       
        //  1025: istore          7
        //  1027: iload           7
        //  1029: iload           6
        //  1031: if_icmpge       1071
        //  1034: aload           5
        //  1036: iload           7
        //  1038: aaload         
        //  1039: astore          element$iv$iv
        //  1041: aload           element$iv$iv
        //  1043: astore          it
        //  1045: iconst_0       
        //  1046: istore          $i$a$-filter-KotlinTarget$Companion$DEFAULT_TARGET_SET$1
        //  1048: aload           it
        //  1050: getfield        kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.isDefault:Z
        //  1053: ifeq            1065
        //  1056: aload_3         /* destination$iv$iv */
        //  1057: aload           element$iv$iv
        //  1059: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1064: pop            
        //  1065: iinc            7, 1
        //  1068: goto            1027
        //  1071: aload_3         /* destination$iv$iv */
        //  1072: checkcast       Ljava/util/List;
        //  1075: astore          12
        //  1077: aload           11
        //  1079: aload           12
        //  1081: checkcast       Ljava/lang/Iterable;
        //  1084: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //  1087: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.DEFAULT_TARGET_SET:Ljava/util/Set;
        //  1090: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.values:()[Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1093: invokestatic    kotlin/collections/ArraysKt.toSet:([Ljava/lang/Object;)Ljava/util/Set;
        //  1096: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.ALL_TARGET_SET:Ljava/util/Set;
        //  1099: bipush          9
        //  1101: anewarray       Lkotlin/Pair;
        //  1104: dup            
        //  1105: iconst_0       
        //  1106: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1109: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1112: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1115: aastore        
        //  1116: dup            
        //  1117: iconst_1       
        //  1118: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1121: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1124: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1127: aastore        
        //  1128: dup            
        //  1129: iconst_2       
        //  1130: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1133: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1136: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1139: aastore        
        //  1140: dup            
        //  1141: iconst_3       
        //  1142: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.FILE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1145: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FILE:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1148: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1151: aastore        
        //  1152: dup            
        //  1153: iconst_4       
        //  1154: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_GETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1157: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_GETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1160: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1163: aastore        
        //  1164: dup            
        //  1165: iconst_5       
        //  1166: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_SETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1169: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.PROPERTY_SETTER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1172: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1175: aastore        
        //  1176: dup            
        //  1177: bipush          6
        //  1179: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.RECEIVER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1182: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1185: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1188: aastore        
        //  1189: dup            
        //  1190: bipush          7
        //  1192: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.SETTER_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1195: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1198: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1201: aastore        
        //  1202: dup            
        //  1203: bipush          8
        //  1205: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;
        //  1208: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.FIELD:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //  1211: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1214: aastore        
        //  1215: invokestatic    kotlin/collections/MapsKt.mapOf:([Lkotlin/Pair;)Ljava/util/Map;
        //  1218: putstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.USE_SITE_MAPPING:Ljava/util/Map;
        //  1221: return         
        //    StackMapTable: 00 05 FF 03 BF 00 04 00 01 07 01 2B 01 00 01 07 01 2B FF 00 1F 00 00 00 01 07 01 2B FF 00 23 00 0C 00 00 00 07 01 3A 00 07 01 2B 01 01 00 00 00 07 01 2B 00 00 25 FF 00 05 00 0C 00 00 00 07 01 3A 00 00 00 00 00 00 00 07 01 2B 00 00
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
    
    private KotlinTarget(final String description, final boolean isDefault) {
        this.description = description;
        this.isDefault = isDefault;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
