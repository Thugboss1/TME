// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import java.lang.reflect.Field;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.NameUtils;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r" }, d2 = { "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "", "()V", "asString", "", "JavaField", "JavaMethodProperty", "KotlinProperty", "MappedKotlinProperty", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaField;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty;", "kotlin-reflection" })
public abstract class JvmPropertySignature
{
    @NotNull
    public abstract String asString();
    
    private JvmPropertySignature() {
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b" }, d2 = { "Lkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "proto", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;", "signature", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;)V", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "getNameResolver", "()Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;", "getProto", "()Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", "string", "", "getTypeTable", "()Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;", "asString", "getManglingSuffix", "kotlin-reflection" })
    public static final class KotlinProperty extends JvmPropertySignature
    {
        private final String string;
        @NotNull
        private final PropertyDescriptor descriptor;
        @NotNull
        private final ProtoBuf.Property proto;
        @NotNull
        private final JvmProtoBuf.JvmPropertySignature signature;
        @NotNull
        private final NameResolver nameResolver;
        @NotNull
        private final TypeTable typeTable;
        
        private final String getManglingSuffix() {
            final DeclarationDescriptor containingDeclaration2 = this.descriptor.getContainingDeclaration();
            Intrinsics.checkExpressionValueIsNotNull(containingDeclaration2, "descriptor.containingDeclaration");
            final DeclarationDescriptor containingDeclaration = containingDeclaration2;
            if (Intrinsics.areEqual(this.descriptor.getVisibility(), Visibilities.INTERNAL) && containingDeclaration instanceof DeserializedClassDescriptor) {
                final ProtoBuf.Class classProto = ((DeserializedClassDescriptor)containingDeclaration).getClassProto();
                final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)classProto;
                final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> classModuleName = JvmProtoBuf.classModuleName;
                Intrinsics.checkExpressionValueIsNotNull(classModuleName, "JvmProtoBuf.classModuleName");
                final Integer n = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, Integer>)classModuleName);
                String string = null;
                Label_0118: {
                    if (n != null) {
                        final Integer n2 = n;
                        final NameResolver nameResolver = this.nameResolver;
                        final int p1 = n2.intValue();
                        final int n3 = 0;
                        if ((string = nameResolver.getString(p1)) != null) {
                            break Label_0118;
                        }
                    }
                    string = "main";
                }
                final String moduleName = string;
                return "$" + NameUtils.sanitizeAsJavaIdentifier(moduleName);
            }
            if (Intrinsics.areEqual(this.descriptor.getVisibility(), Visibilities.PRIVATE) && containingDeclaration instanceof PackageFragmentDescriptor) {
                final PropertyDescriptor descriptor = this.descriptor;
                if (descriptor == null) {
                    throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
                }
                final DeserializedContainerSource packagePartSource = ((DeserializedPropertyDescriptor)descriptor).getContainerSource();
                if (packagePartSource instanceof JvmPackagePartSource && ((JvmPackagePartSource)packagePartSource).getFacadeClassName() != null) {
                    return "$" + ((JvmPackagePartSource)packagePartSource).getSimpleName().asString();
                }
            }
            return "";
        }
        
        @NotNull
        @Override
        public String asString() {
            return this.string;
        }
        
        @NotNull
        public final PropertyDescriptor getDescriptor() {
            return this.descriptor;
        }
        
        @NotNull
        public final ProtoBuf.Property getProto() {
            return this.proto;
        }
        
        @NotNull
        public final JvmProtoBuf.JvmPropertySignature getSignature() {
            return this.signature;
        }
        
        @NotNull
        public final NameResolver getNameResolver() {
            return this.nameResolver;
        }
        
        @NotNull
        public final TypeTable getTypeTable() {
            return this.typeTable;
        }
        
        public KotlinProperty(@NotNull final PropertyDescriptor descriptor, @NotNull final ProtoBuf.Property proto, @NotNull final JvmProtoBuf.JvmPropertySignature signature, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "descriptor"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* proto */
            //     7: ldc             "proto"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* signature */
            //    13: ldc             "signature"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload           nameResolver
            //    20: ldc             "nameResolver"
            //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    25: aload           typeTable
            //    27: ldc             "typeTable"
            //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    32: aload_0         /* this */
            //    33: aconst_null    
            //    34: invokespecial   kotlin/reflect/jvm/internal/JvmPropertySignature.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //    37: aload_0         /* this */
            //    38: aload_1         /* descriptor */
            //    39: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.descriptor:Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //    42: aload_0         /* this */
            //    43: aload_2         /* proto */
            //    44: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.proto:Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //    47: aload_0         /* this */
            //    48: aload_3         /* signature */
            //    49: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.signature:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;
            //    52: aload_0         /* this */
            //    53: aload           nameResolver
            //    55: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //    58: aload_0         /* this */
            //    59: aload           typeTable
            //    61: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.typeTable:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
            //    64: aload_0         /* this */
            //    65: aload_0         /* this */
            //    66: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.signature:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;
            //    69: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.hasGetter:()Z
            //    72: ifeq            144
            //    75: new             Ljava/lang/StringBuilder;
            //    78: dup            
            //    79: invokespecial   java/lang/StringBuilder.<init>:()V
            //    82: aload_0         /* this */
            //    83: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //    86: aload_0         /* this */
            //    87: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.signature:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;
            //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.getGetter:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
            //    93: dup            
            //    94: ldc             "signature.getter"
            //    96: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getName:()I
            //   102: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
            //   107: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   110: aload_0         /* this */
            //   111: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   114: aload_0         /* this */
            //   115: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.signature:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;
            //   118: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.getGetter:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
            //   121: dup            
            //   122: ldc             "signature.getter"
            //   124: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   127: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getDesc:()I
            //   130: invokeinterface kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
            //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   138: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   141: goto            259
            //   144: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.INSTANCE:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;
            //   147: aload_0         /* this */
            //   148: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.proto:Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   151: aload_0         /* this */
            //   152: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.nameResolver:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   155: aload_0         /* this */
            //   156: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.typeTable:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
            //   159: iconst_0       
            //   160: bipush          8
            //   162: aconst_null    
            //   163: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.getJvmFieldSignature$default:(Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Field;
            //   166: dup            
            //   167: ifnull          173
            //   170: goto            207
            //   173: pop            
            //   174: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
            //   177: dup            
            //   178: new             Ljava/lang/StringBuilder;
            //   181: dup            
            //   182: invokespecial   java/lang/StringBuilder.<init>:()V
            //   185: ldc             "No field signature for property: "
            //   187: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   190: aload_0         /* this */
            //   191: getfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.descriptor:Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //   194: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   197: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   200: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
            //   203: checkcast       Ljava/lang/Throwable;
            //   206: athrow         
            //   207: astore          8
            //   209: aload           8
            //   211: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Field.component1:()Ljava/lang/String;
            //   214: astore          6
            //   216: aload           8
            //   218: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Field.component2:()Ljava/lang/String;
            //   221: astore          desc
            //   223: new             Ljava/lang/StringBuilder;
            //   226: dup            
            //   227: invokespecial   java/lang/StringBuilder.<init>:()V
            //   230: aload           name
            //   232: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/JvmAbi.getterName:(Ljava/lang/String;)Ljava/lang/String;
            //   235: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   238: aload_0         /* this */
            //   239: invokespecial   kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.getManglingSuffix:()Ljava/lang/String;
            //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   245: ldc_w           "()"
            //   248: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   251: aload           desc
            //   253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   256: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   259: putfield        kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.string:Ljava/lang/String;
            //   262: return         
            //    StackMapTable: 00 04 FF 00 90 00 01 07 00 02 00 01 07 00 02 FF 00 1C 00 01 07 00 02 00 02 07 00 02 07 00 F6 FF 00 21 00 01 07 00 02 00 02 07 00 02 07 00 F6 FF 00 33 00 00 00 02 07 00 02 07 00 7A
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "getterMethod", "Ljava/lang/reflect/Method;", "setterMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getGetterMethod", "()Ljava/lang/reflect/Method;", "getSetterMethod", "asString", "", "kotlin-reflection" })
    public static final class JavaMethodProperty extends JvmPropertySignature
    {
        @NotNull
        private final Method getterMethod;
        @Nullable
        private final Method setterMethod;
        
        @NotNull
        @Override
        public String asString() {
            return RuntimeTypeMapperKt.access$getSignature$p(this.getterMethod);
        }
        
        @NotNull
        public final Method getGetterMethod() {
            return this.getterMethod;
        }
        
        @Nullable
        public final Method getSetterMethod() {
            return this.setterMethod;
        }
        
        public JavaMethodProperty(@NotNull final Method getterMethod, @Nullable final Method setterMethod) {
            Intrinsics.checkParameterIsNotNull(getterMethod, "getterMethod");
            super(null);
            this.getterMethod = getterMethod;
            this.setterMethod = setterMethod;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaField;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "getField", "()Ljava/lang/reflect/Field;", "asString", "", "kotlin-reflection" })
    public static final class JavaField extends JvmPropertySignature
    {
        @NotNull
        private final Field field;
        
        @NotNull
        @Override
        public String asString() {
            final StringBuilder append = new StringBuilder().append(JvmAbi.getterName(this.field.getName())).append("()");
            final Class<?> type = this.field.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "field.type");
            return append.append(ReflectClassUtilKt.getDesc(type)).toString();
        }
        
        @NotNull
        public final Field getField() {
            return this.field;
        }
        
        public JavaField(@NotNull final Field field) {
            Intrinsics.checkParameterIsNotNull(field, "field");
            super(null);
            this.field = field;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "getterSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "setterSignature", "(Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;)V", "getGetterSignature", "()Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "getSetterSignature", "asString", "", "kotlin-reflection" })
    public static final class MappedKotlinProperty extends JvmPropertySignature
    {
        @NotNull
        private final JvmFunctionSignature.KotlinFunction getterSignature;
        @Nullable
        private final JvmFunctionSignature.KotlinFunction setterSignature;
        
        @NotNull
        @Override
        public String asString() {
            return this.getterSignature.asString();
        }
        
        @NotNull
        public final JvmFunctionSignature.KotlinFunction getGetterSignature() {
            return this.getterSignature;
        }
        
        @Nullable
        public final JvmFunctionSignature.KotlinFunction getSetterSignature() {
            return this.setterSignature;
        }
        
        public MappedKotlinProperty(@NotNull final JvmFunctionSignature.KotlinFunction getterSignature, @Nullable final JvmFunctionSignature.KotlinFunction setterSignature) {
            Intrinsics.checkParameterIsNotNull(getterSignature, "getterSignature");
            super(null);
            this.getterSignature = getterSignature;
            this.setterSignature = setterSignature;
        }
    }
}
