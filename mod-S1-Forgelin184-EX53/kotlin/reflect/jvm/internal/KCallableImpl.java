// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import java.util.Map;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.KVisibility;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.calls.Caller;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.KParameter;
import java.util.ArrayList;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KCallable;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J%\u00105\u001a\u00028\u00002\u0016\u00106\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010807\"\u0004\u0018\u000108H\u0016¢\u0006\u0002\u00109J#\u0010:\u001a\u00028\u00002\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u0001080;H\u0002¢\u0006\u0002\u0010<J#\u0010=\u001a\u00028\u00002\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u0001080;H\u0016¢\u0006\u0002\u0010<J3\u0010>\u001a\u00028\u00002\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u0001080;2\f\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@H\u0000¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u0001082\u0006\u0010D\u001a\u00020EH\u0002J\n\u0010F\u001a\u0004\u0018\u00010EH\u0002R(\u0010\u0004\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \b*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\r0\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000f \b*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010#R\u0014\u0010$\u001a\u00020\"8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b$\u0010#R\u0012\u0010%\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010#R\u0014\u0010'\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0012R\u0014\u0010*\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0012R\u0016\u00101\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006G" }, d2 = { "Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "()V", "_annotations", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "_parameters", "Ljava/util/ArrayList;", "Lkotlin/reflect/KParameter;", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeImpl;", "_typeParameters", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "annotations", "getAnnotations", "()Ljava/util/List;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "isAbstract", "", "()Z", "isAnnotationConstructor", "isBound", "isFinal", "isOpen", "parameters", "getParameters", "returnType", "Lkotlin/reflect/KType;", "getReturnType", "()Lkotlin/reflect/KType;", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "call", "args", "", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "callAnnotationConstructor", "", "(Ljava/util/Map;)Ljava/lang/Object;", "callBy", "callDefaultMethod", "continuationArgument", "Lkotlin/coroutines/Continuation;", "callDefaultMethod$kotlin_reflection", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultPrimitiveValue", "type", "Ljava/lang/reflect/Type;", "extractContinuationArgument", "kotlin-reflection" })
public abstract class KCallableImpl<R> implements KCallable<R>
{
    private final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;
    private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;
    private final ReflectProperties.LazySoftVal<KTypeImpl> _returnType;
    private final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;
    
    @NotNull
    public abstract CallableMemberDescriptor getDescriptor();
    
    @NotNull
    public abstract Caller<?> getCaller();
    
    @Nullable
    public abstract Caller<?> getDefaultCaller();
    
    @NotNull
    public abstract KDeclarationContainerImpl getContainer();
    
    public abstract boolean isBound();
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        final List<Annotation> invoke = this._annotations.invoke();
        Intrinsics.checkExpressionValueIsNotNull(invoke, "_annotations()");
        return invoke;
    }
    
    @NotNull
    @Override
    public List<KParameter> getParameters() {
        final ArrayList<KParameter> invoke = this._parameters.invoke();
        Intrinsics.checkExpressionValueIsNotNull(invoke, "_parameters()");
        return invoke;
    }
    
    @NotNull
    @Override
    public KType getReturnType() {
        final KTypeImpl invoke = this._returnType.invoke();
        Intrinsics.checkExpressionValueIsNotNull(invoke, "_returnType()");
        return invoke;
    }
    
    @NotNull
    @Override
    public List<KTypeParameter> getTypeParameters() {
        final List<KTypeParameterImpl> invoke = this._typeParameters.invoke();
        Intrinsics.checkExpressionValueIsNotNull(invoke, "_typeParameters()");
        return (List<KTypeParameter>)invoke;
    }
    
    @Nullable
    @Override
    public KVisibility getVisibility() {
        final Visibility visibility = this.getDescriptor().getVisibility();
        Intrinsics.checkExpressionValueIsNotNull(visibility, "descriptor.visibility");
        return UtilKt.toKVisibility(visibility);
    }
    
    @Override
    public boolean isFinal() {
        return this.getDescriptor().getModality() == Modality.FINAL;
    }
    
    @Override
    public boolean isOpen() {
        return this.getDescriptor().getModality() == Modality.OPEN;
    }
    
    @Override
    public boolean isAbstract() {
        return this.getDescriptor().getModality() == Modality.ABSTRACT;
    }
    
    protected final boolean isAnnotationConstructor() {
        return Intrinsics.areEqual(this.getName(), "<init>") && this.getContainer().getJClass().isAnnotation();
    }
    
    @Override
    public R call(@NotNull final Object... args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        final int $i$f$reflectionCall = 0;
        try {
            final int n = 0;
            return (R)this.getCaller().call(args);
        }
        catch (final IllegalAccessException e$iv) {
            throw new IllegalCallableAccessException(e$iv);
        }
    }
    
    @Override
    public R callBy(@NotNull final Map<KParameter, ?> args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        return this.isAnnotationConstructor() ? this.callAnnotationConstructor(args) : this.callDefaultMethod$kotlin_reflection(args, null);
    }
    
    public final R callDefaultMethod$kotlin_reflection(@NotNull final Map<KParameter, ?> args, @Nullable final Continuation<?> continuationArgument) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "args"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getParameters:()Ljava/util/List;
        //    10: astore_3        /* parameters */
        //    11: new             Ljava/util/ArrayList;
        //    14: dup            
        //    15: aload_3         /* parameters */
        //    16: invokeinterface java/util/List.size:()I
        //    21: invokespecial   java/util/ArrayList.<init>:(I)V
        //    24: astore          arguments
        //    26: iconst_0       
        //    27: istore          mask
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: iconst_1       
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: astore          masks
        //    39: iconst_0       
        //    40: istore          index
        //    42: iconst_0       
        //    43: istore          anyOptional
        //    45: aload_3         /* parameters */
        //    46: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    51: astore          10
        //    53: aload           10
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            230
        //    63: aload           10
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: checkcast       Lkotlin/reflect/KParameter;
        //    73: astore          parameter
        //    75: iload           index
        //    77: ifeq            102
        //    80: iload           index
        //    82: bipush          32
        //    84: irem           
        //    85: ifne            102
        //    88: aload           masks
        //    90: iload           mask
        //    92: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    95: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    98: pop            
        //    99: iconst_0       
        //   100: istore          mask
        //   102: nop            
        //   103: aload_1         /* args */
        //   104: aload           parameter
        //   106: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   111: ifeq            131
        //   114: aload           arguments
        //   116: aload_1         /* args */
        //   117: aload           parameter
        //   119: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   124: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   127: pop            
        //   128: goto            211
        //   131: aload           parameter
        //   133: invokeinterface kotlin/reflect/KParameter.isOptional:()Z
        //   138: ifeq            179
        //   141: aload           arguments
        //   143: aload_0         /* this */
        //   144: aload           parameter
        //   146: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   151: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaType:(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;
        //   154: invokespecial   kotlin/reflect/jvm/internal/KCallableImpl.defaultPrimitiveValue:(Ljava/lang/reflect/Type;)Ljava/lang/Object;
        //   157: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   160: pop            
        //   161: iload           mask
        //   163: iconst_1       
        //   164: iload           index
        //   166: bipush          32
        //   168: irem           
        //   169: ishl           
        //   170: ior            
        //   171: istore          mask
        //   173: iconst_1       
        //   174: istore          anyOptional
        //   176: goto            211
        //   179: new             Ljava/lang/IllegalArgumentException;
        //   182: dup            
        //   183: new             Ljava/lang/StringBuilder;
        //   186: dup            
        //   187: invokespecial   java/lang/StringBuilder.<init>:()V
        //   190: ldc_w           "No argument provided for a required parameter: "
        //   193: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   196: aload           parameter
        //   198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   201: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   204: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   207: checkcast       Ljava/lang/Throwable;
        //   210: athrow         
        //   211: aload           parameter
        //   213: invokeinterface kotlin/reflect/KParameter.getKind:()Lkotlin/reflect/KParameter$Kind;
        //   218: getstatic       kotlin/reflect/KParameter$Kind.VALUE:Lkotlin/reflect/KParameter$Kind;
        //   221: if_acmpne       227
        //   224: iinc            index, 1
        //   227: goto            53
        //   230: aload_2         /* continuationArgument */
        //   231: ifnull          241
        //   234: aload           arguments
        //   236: aload_2         /* continuationArgument */
        //   237: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: iload           anyOptional
        //   243: ifne            304
        //   246: aload_0         /* this */
        //   247: aload           arguments
        //   249: checkcast       Ljava/util/Collection;
        //   252: astore          9
        //   254: astore          19
        //   256: iconst_0       
        //   257: istore          $i$f$toTypedArray
        //   259: aload           $this$toTypedArray$iv
        //   261: astore          thisCollection$iv
        //   263: aload           thisCollection$iv
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   274: dup            
        //   275: ifnonnull       289
        //   278: new             Lkotlin/TypeCastException;
        //   281: dup            
        //   282: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   285: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   288: athrow         
        //   289: astore          20
        //   291: aload           19
        //   293: aload           20
        //   295: dup            
        //   296: arraylength    
        //   297: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   300: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   303: areturn        
        //   304: aload           masks
        //   306: iload           mask
        //   308: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   311: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   314: pop            
        //   315: aload_0         /* this */
        //   316: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDefaultCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   319: dup            
        //   320: ifnull          326
        //   323: goto            361
        //   326: pop            
        //   327: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   330: dup            
        //   331: new             Ljava/lang/StringBuilder;
        //   334: dup            
        //   335: invokespecial   java/lang/StringBuilder.<init>:()V
        //   338: ldc_w           "This callable does not support a default call: "
        //   341: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   344: aload_0         /* this */
        //   345: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   348: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   351: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   354: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   357: checkcast       Ljava/lang/Throwable;
        //   360: athrow         
        //   361: astore          caller
        //   363: aload           arguments
        //   365: aload           masks
        //   367: checkcast       Ljava/util/Collection;
        //   370: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   373: pop            
        //   374: aload           arguments
        //   376: aconst_null    
        //   377: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   380: pop            
        //   381: iconst_0       
        //   382: istore          $i$f$reflectionCall
        //   384: nop            
        //   385: iconst_0       
        //   386: istore          $i$a$-reflectionCall-KCallableImpl$callDefaultMethod$1
        //   388: aload           caller
        //   390: aload           arguments
        //   392: checkcast       Ljava/util/Collection;
        //   395: astore          12
        //   397: astore          13
        //   399: iconst_0       
        //   400: istore          $i$f$toTypedArray
        //   402: aload           $this$toTypedArray$iv
        //   404: astore          thisCollection$iv
        //   406: aload           thisCollection$iv
        //   408: iconst_0       
        //   409: anewarray       Ljava/lang/Object;
        //   412: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   417: dup            
        //   418: ifnonnull       432
        //   421: new             Lkotlin/TypeCastException;
        //   424: dup            
        //   425: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   428: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   431: athrow         
        //   432: astore          16
        //   434: aload           13
        //   436: aload           16
        //   438: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   443: astore          17
        //   445: goto            463
        //   448: astore          e$iv
        //   450: new             Lkotlin/reflect/full/IllegalCallableAccessException;
        //   453: dup            
        //   454: aload           e$iv
        //   456: invokespecial   kotlin/reflect/full/IllegalCallableAccessException.<init>:(Ljava/lang/IllegalAccessException;)V
        //   459: checkcast       Ljava/lang/Throwable;
        //   462: athrow         
        //   463: aload           17
        //   465: areturn        
        //    Signature:
        //  (Ljava/util/Map<Lkotlin/reflect/KParameter;*>;Lkotlin/coroutines/Continuation<*>;)TR; [from metadata: (Ljava/util/Map<Lkotlin/reflect/KParameter;+Ljava/lang/Object;>;Lkotlin/coroutines/Continuation<*>;)TR;]
        //  
        //    StackMapTable: 00 0F FF 00 35 00 0B 07 00 02 07 00 ED 07 00 EF 00 07 00 E0 01 07 00 E0 01 01 00 07 00 F1 00 00 FF 00 30 00 0B 07 00 02 07 00 ED 07 00 EF 00 07 00 E0 01 07 00 E0 01 01 07 00 F9 07 00 F1 00 00 FF 00 1C 00 0B 07 00 02 07 00 ED 07 00 EF 00 07 00 E0 01 07 00 E0 01 00 07 00 F9 07 00 F1 00 00 FF 00 2F 00 0A 00 00 00 00 00 00 00 00 00 07 00 F9 00 00 FF 00 1F 00 0B 07 00 02 07 00 ED 07 00 EF 00 07 00 E0 01 07 00 E0 01 01 07 00 F9 07 00 F1 00 00 FF 00 0F 00 0B 07 00 02 07 00 ED 07 00 EF 00 07 00 E0 01 07 00 E0 01 01 00 07 00 F1 00 00 FF 00 02 00 09 07 00 02 00 07 00 EF 00 07 00 E0 01 07 00 E0 00 01 00 00 FF 00 0A 00 09 07 00 02 00 00 00 07 00 E0 01 07 00 E0 00 01 00 00 FF 00 2F 00 14 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 01 44 FF 00 0E 00 07 07 00 02 00 00 00 07 00 E0 01 07 00 E0 00 00 FF 00 15 00 01 07 00 02 00 01 07 00 C6 FF 00 22 00 07 00 00 00 00 07 00 E0 00 07 00 E0 00 01 07 00 C6 FF 00 46 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 C6 00 01 07 01 44 FF 00 0F 00 00 00 01 07 00 BE FF 00 0E 00 12 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 05 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  384    445    448    463    Ljava/lang/IllegalAccessException;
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
    
    private final R callAnnotationConstructor(final Map<KParameter, ?> args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getParameters:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_3        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$map
        //    11: aload_3         /* $this$map$iv */
        //    12: astore          5
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: aload_3         /* $this$map$iv */
        //    19: bipush          10
        //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          8
        //    44: aload           8
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            203
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lkotlin/reflect/KParameter;
        //    70: astore          10
        //    72: astore          13
        //    74: iconst_0       
        //    75: istore          $i$a$-map-KCallableImpl$callAnnotationConstructor$arguments$1
        //    77: nop            
        //    78: aload_1         /* args */
        //    79: aload           parameter
        //    81: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    86: ifeq            142
        //    89: aload_1         /* args */
        //    90: aload           parameter
        //    92: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    97: dup            
        //    98: ifnull          104
        //   101: goto            188
        //   104: pop            
        //   105: new             Ljava/lang/IllegalArgumentException;
        //   108: dup            
        //   109: new             Ljava/lang/StringBuilder;
        //   112: dup            
        //   113: invokespecial   java/lang/StringBuilder.<init>:()V
        //   116: ldc_w           "Annotation argument value cannot be null ("
        //   119: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   122: aload           parameter
        //   124: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   127: bipush          41
        //   129: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   132: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   135: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   138: checkcast       Ljava/lang/Throwable;
        //   141: athrow         
        //   142: aload           parameter
        //   144: invokeinterface kotlin/reflect/KParameter.isOptional:()Z
        //   149: ifeq            156
        //   152: aconst_null    
        //   153: goto            188
        //   156: new             Ljava/lang/IllegalArgumentException;
        //   159: dup            
        //   160: new             Ljava/lang/StringBuilder;
        //   163: dup            
        //   164: invokespecial   java/lang/StringBuilder.<init>:()V
        //   167: ldc_w           "No argument provided for a required parameter: "
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: aload           parameter
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   181: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   184: checkcast       Ljava/lang/Throwable;
        //   187: athrow         
        //   188: astore          14
        //   190: aload           13
        //   192: aload           14
        //   194: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   199: pop            
        //   200: goto            44
        //   203: aload           destination$iv$iv
        //   205: checkcast       Ljava/util/List;
        //   208: astore_2        /* arguments */
        //   209: aload_0         /* this */
        //   210: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDefaultCaller:()Lkotlin/reflect/jvm/internal/calls/Caller;
        //   213: dup            
        //   214: ifnull          220
        //   217: goto            255
        //   220: pop            
        //   221: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   224: dup            
        //   225: new             Ljava/lang/StringBuilder;
        //   228: dup            
        //   229: invokespecial   java/lang/StringBuilder.<init>:()V
        //   232: ldc_w           "This callable does not support a default call: "
        //   235: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   238: aload_0         /* this */
        //   239: invokevirtual   kotlin/reflect/jvm/internal/KCallableImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   245: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   248: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   251: checkcast       Ljava/lang/Throwable;
        //   254: athrow         
        //   255: astore_3        /* caller */
        //   256: iconst_0       
        //   257: istore          $i$f$reflectionCall
        //   259: nop            
        //   260: iconst_0       
        //   261: istore          $i$a$-reflectionCall-KCallableImpl$callAnnotationConstructor$1
        //   263: aload_3         /* caller */
        //   264: aload_2         /* arguments */
        //   265: checkcast       Ljava/util/Collection;
        //   268: astore          6
        //   270: astore          7
        //   272: iconst_0       
        //   273: istore          $i$f$toTypedArray
        //   275: aload           $this$toTypedArray$iv
        //   277: astore          thisCollection$iv
        //   279: aload           thisCollection$iv
        //   281: iconst_0       
        //   282: anewarray       Ljava/lang/Object;
        //   285: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   290: dup            
        //   291: ifnonnull       305
        //   294: new             Lkotlin/TypeCastException;
        //   297: dup            
        //   298: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   301: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   304: athrow         
        //   305: astore          10
        //   307: aload           7
        //   309: aload           10
        //   311: invokeinterface kotlin/reflect/jvm/internal/calls/Caller.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   316: astore          11
        //   318: goto            336
        //   321: astore          e$iv
        //   323: new             Lkotlin/reflect/full/IllegalCallableAccessException;
        //   326: dup            
        //   327: aload           e$iv
        //   329: invokespecial   kotlin/reflect/full/IllegalCallableAccessException.<init>:(Ljava/lang/IllegalAccessException;)V
        //   332: checkcast       Ljava/lang/Throwable;
        //   335: athrow         
        //   336: aload           11
        //   338: areturn        
        //    Signature:
        //  (Ljava/util/Map<Lkotlin/reflect/KParameter;*>;)TR; [from metadata: (Ljava/util/Map<Lkotlin/reflect/KParameter;+Ljava/lang/Object;>;)TR;]
        //  
        //    StackMapTable: 00 0B FF 00 2C 00 09 07 00 02 07 00 ED 00 00 00 00 07 01 3A 00 07 00 F1 00 00 FF 00 3B 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 F9 00 01 07 00 05 FF 00 25 00 0E 07 00 02 07 00 ED 00 00 00 00 07 01 3A 00 07 00 F1 00 07 00 F9 00 00 07 01 3A 00 00 FF 00 0D 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 F9 00 00 FF 00 1F 00 0E 07 00 02 07 00 ED 00 00 00 00 07 01 3A 00 07 00 F1 00 00 00 00 07 01 3A 00 01 07 00 05 FF 00 0E 00 07 07 00 02 00 00 00 00 00 07 01 3A 00 00 FF 00 10 00 01 07 00 02 00 01 07 00 C6 FF 00 22 00 03 00 00 07 00 77 00 01 07 00 C6 FF 00 31 00 08 00 00 00 00 00 00 00 07 00 C6 00 01 07 01 44 FF 00 0F 00 00 00 01 07 00 BE FF 00 0E 00 0C 00 00 00 00 00 00 00 00 00 00 00 07 00 05 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  259    318    321    336    Ljava/lang/IllegalAccessException;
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
    
    private final Object defaultPrimitiveValue(final Type type) {
        Object o;
        if (type instanceof Class && ((Class)type).isPrimitive()) {
            if (Intrinsics.areEqual(type, Boolean.TYPE)) {
                o = false;
            }
            else if (Intrinsics.areEqual(type, Character.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(type, Byte.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(type, Short.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(type, Integer.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(type, Float.TYPE)) {
                o = 0.0f;
            }
            else if (Intrinsics.areEqual(type, Long.TYPE)) {
                o = 0L;
            }
            else if (Intrinsics.areEqual(type, Double.TYPE)) {
                o = 0.0;
            }
            else {
                if (Intrinsics.areEqual(type, Void.TYPE)) {
                    throw new IllegalStateException("Parameter with void type is illegal");
                }
                throw new UnsupportedOperationException("Unknown primitive: " + type);
            }
        }
        else {
            o = null;
        }
        return o;
    }
    
    private final Type extractContinuationArgument() {
        CallableMemberDescriptor descriptor;
        if (!((descriptor = this.getDescriptor()) instanceof FunctionDescriptor)) {
            descriptor = null;
        }
        final FunctionDescriptor functionDescriptor = (FunctionDescriptor)descriptor;
        if (functionDescriptor != null) {
            if (functionDescriptor.isSuspend()) {
                ParameterizedType lastOrNull;
                if (!((lastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends ParameterizedType>)this.getCaller().getParameterTypes())) instanceof ParameterizedType)) {
                    lastOrNull = null;
                }
                final ParameterizedType parameterizedType;
                final ParameterizedType continuationType = parameterizedType = lastOrNull;
                if (Intrinsics.areEqual((parameterizedType != null) ? parameterizedType.getRawType() : null, Continuation.class)) {
                    final Type[] actualTypeArguments = continuationType.getActualTypeArguments();
                    Intrinsics.checkExpressionValueIsNotNull(actualTypeArguments, "continuationType.actualTypeArguments");
                    WildcardType single;
                    if (!((single = ArraysKt___ArraysKt.single(actualTypeArguments)) instanceof WildcardType)) {
                        single = null;
                    }
                    final WildcardType wildcardType;
                    final WildcardType wildcard = wildcardType = single;
                    if (wildcardType != null) {
                        final Type[] lowerBounds = wildcardType.getLowerBounds();
                        if (lowerBounds != null) {
                            return ArraysKt___ArraysKt.first(lowerBounds);
                        }
                    }
                    return null;
                }
            }
        }
        return null;
    }
    
    public KCallableImpl() {
        final ReflectProperties.LazySoftVal<List<Annotation>> lazySoft = ReflectProperties.lazySoft((Function0<List<Annotation>>)new KCallableImpl$_annotations.KCallableImpl$_annotations$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazySoft, "ReflectProperties.lazySo\u2026or.computeAnnotations() }");
        this._annotations = lazySoft;
        final ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoft2 = ReflectProperties.lazySoft((Function0<ArrayList<KParameter>>)new KCallableImpl$_parameters.KCallableImpl$_parameters$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazySoft2, "ReflectProperties.lazySo\u2026ze()\n        result\n    }");
        this._parameters = lazySoft2;
        final ReflectProperties.LazySoftVal<KTypeImpl> lazySoft3 = ReflectProperties.lazySoft((Function0<KTypeImpl>)new KCallableImpl$_returnType.KCallableImpl$_returnType$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazySoft3, "ReflectProperties.lazySo\u2026eturnType\n        }\n    }");
        this._returnType = lazySoft3;
        final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> lazySoft4 = ReflectProperties.lazySoft((Function0<List<KTypeParameterImpl>>)new KCallableImpl$_typeParameters.KCallableImpl$_typeParameters$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazySoft4, "ReflectProperties.lazySo\u2026KTypeParameterImpl)\n    }");
        this._typeParameters = lazySoft4;
    }
}
