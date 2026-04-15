// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.EnumMap;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import java.util.Map;
import java.util.List;
import com.google.common.cache.Cache;
import kotlin.Metadata;
import net.minecraft.client.renderer.block.model.IBakedModel;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0004J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0004J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J*\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,H\u0016J@\u0010\u0018\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020.H\u0004J\u001e\u00105\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0004\u0012\u000207062\u0006\u00108\u001a\u00020\u001cH\u0016J\b\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020:H\u0016J\b\u0010<\u001a\u00020:H\u0016J\u0018\u0010=\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0007H\u0004J\u0010\u0010>\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0004Rf\u0010\t\u001aZ\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000e \f*\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\r \f*,\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000e \f*\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\r\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel;", "Lnet/minecraft/client/renderer/block/model/IBakedModel;", "renderer", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;)V", "cache", "Lcom/google/common/cache/Cache;", "", "kotlin.jvm.PlatformType", "", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "flipX", "getFormat", "()Lnet/minecraft/client/renderer/vertex/VertexFormat;", "itemStack", "Lnet/minecraft/item/ItemStack;", "getItemStack", "()Lnet/minecraft/item/ItemStack;", "getRenderer", "()Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "getTransform", "()Lnet/minecraftforge/common/model/TRSRTransformation;", "transforms", "", "Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;", "addFirstPersonTransform", "", "addThirdPersonTransform", "getOverrides", "Lnet/minecraft/client/renderer/block/model/ItemOverrideList;", "getParticleTexture", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "getQuads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "state", "Lnet/minecraft/block/state/IBlockState;", "side", "Lnet/minecraft/util/EnumFacing;", "rand", "", "tx", "", "ty", "tz", "ax", "ay", "az", "s", "handlePerspective", "Lorg/apache/commons/lang3/tuple/Pair;", "Ljavax/vecmath/Matrix4f;", "type", "isAmbientOcclusion", "", "isBuiltInRenderer", "isGui3d", "setTransform", "toLeftHand", "tesla-core-lib" })
public class SelfRenderingBakedModel implements IBakedModel
{
    private final Cache<String, List<IBakery>> cache;
    private final Map<ItemCameraTransforms$TransformType, TRSRTransformation> transforms;
    private final TRSRTransformation flipX;
    @NotNull
    private final ISelfRenderingBlock renderer;
    @NotNull
    private final VertexFormat format;
    @Nullable
    private final TRSRTransformation transform;
    
    @NotNull
    public TextureAtlasSprite func_177554_e() {
        final ResourceLocation rl = this.renderer.getParticleTexture();
        TextureAtlasSprite textureExtry;
        TextureAtlasSprite func_174944_f;
        if (rl == null) {
            func_174944_f = (textureExtry = null);
        }
        else {
            final Minecraft func_71410_x = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
            func_174944_f = (textureExtry = func_71410_x.func_147117_R().getTextureExtry(rl.toString()));
        }
        if (textureExtry == null) {
            final Minecraft func_71410_x2 = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x2, "Minecraft.getMinecraft()");
            final TextureMap func_147117_R = func_71410_x2.func_147117_R();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_147117_R, "Minecraft.getMinecraft().textureMapBlocks");
            Intrinsics.checkExpressionValueIsNotNull((Object)(func_174944_f = func_147117_R.func_174944_f()), "Minecraft.getMinecraft()\u2026reMapBlocks.missingSprite");
        }
        return func_174944_f;
    }
    
    @NotNull
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: getfield        net/minecraft/client/Minecraft.field_71424_I:Lnet/minecraft/profiler/Profiler;
        //     6: ldc             "SelfRenderingBakedModel"
        //     8: invokevirtual   net/minecraft/profiler/Profiler.func_76320_a:(Ljava/lang/String;)V
        //    11: nop            
        //    12: invokestatic    net/minecraftforge/client/MinecraftForgeClient.getRenderLayer:()Lnet/minecraft/util/BlockRenderLayer;
        //    15: astore          layer
        //    17: aload_0         /* this */
        //    18: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel.getItemStack:()Lnet/minecraft/item/ItemStack;
        //    21: astore          stack
        //    23: aload           layer
        //    25: dup            
        //    26: ifnull          39
        //    29: invokevirtual   net/minecraft/util/BlockRenderLayer.toString:()Ljava/lang/String;
        //    32: dup            
        //    33: ifnull          39
        //    36: goto            42
        //    39: pop            
        //    40: ldc             "NO LAYER"
        //    42: astore          key
        //    44: aload_0         /* this */
        //    45: getfield        net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel.cache:Lcom/google/common/cache/Cache;
        //    48: aload           key
        //    50: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel$getQuads$1;
        //    53: dup            
        //    54: aload_0         /* this */
        //    55: aload           layer
        //    57: aload_1         /* state */
        //    58: aload           stack
        //    60: aload_2         /* side */
        //    61: lload_3         /* rand */
        //    62: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel$getQuads$1.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel;Lnet/minecraft/util/BlockRenderLayer;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/EnumFacing;J)V
        //    65: checkcast       Ljava/util/concurrent/Callable;
        //    68: invokeinterface com/google/common/cache/Cache.get:(Ljava/lang/Object;Ljava/util/concurrent/Callable;)Ljava/lang/Object;
        //    73: dup            
        //    74: ldc             "this.cache.get(key, {\n  \u2026dentity())\n            })"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore          8
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: invokespecial   java/util/ArrayList.<init>:()V
        //    91: checkcast       Ljava/util/List;
        //    94: astore          9
        //    96: nop            
        //    97: aload           initial$iv
        //    99: astore          accumulator$iv
        //   101: aload           $receiver$iv
        //   103: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   108: astore          11
        //   110: aload           11
        //   112: invokeinterface java/util/Iterator.hasNext:()Z
        //   117: ifeq            202
        //   120: aload           11
        //   122: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   127: astore          element$iv
        //   129: aload           accumulator$iv
        //   131: aload           element$iv
        //   133: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //   136: astore          13
        //   138: astore          list
        //   140: aload           list
        //   142: astore          15
        //   144: aload           15
        //   146: astore          it
        //   148: aload           it
        //   150: aload           bakery
        //   152: aload_1         /* state */
        //   153: aload           stack
        //   155: aload_2         /* side */
        //   156: aload_0         /* this */
        //   157: getfield        net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel.format:Lnet/minecraft/client/renderer/vertex/VertexFormat;
        //   160: aload_0         /* this */
        //   161: getfield        net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel.transform:Lnet/minecraftforge/common/model/TRSRTransformation;
        //   164: dup            
        //   165: ifnull          171
        //   168: goto            181
        //   171: pop            
        //   172: invokestatic    net/minecraftforge/common/model/TRSRTransformation.identity:()Lnet/minecraftforge/common/model/TRSRTransformation;
        //   175: dup            
        //   176: ldc             "TRSRTransformation.identity()"
        //   178: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   181: invokeinterface net/ndrei/teslacorelib/render/selfrendering/IBakery.getQuads:(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List;
        //   186: checkcast       Ljava/util/Collection;
        //   189: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   194: pop            
        //   195: aload           15
        //   197: astore          accumulator$iv
        //   199: goto            110
        //   202: aload           accumulator$iv
        //   204: astore          null
        //   206: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //   209: getfield        net/minecraft/client/Minecraft.field_71424_I:Lnet/minecraft/profiler/Profiler;
        //   212: invokevirtual   net/minecraft/profiler/Profiler.func_76319_b:()V
        //   215: aload           8
        //   217: areturn        
        //   218: astore          null
        //   220: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //   223: getfield        net/minecraft/client/Minecraft.field_71424_I:Lnet/minecraft/profiler/Profiler;
        //   226: invokevirtual   net/minecraft/profiler/Profiler.func_76319_b:()V
        //   229: aload           5
        //   231: athrow         
        //    Signature:
        //  (Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/EnumFacing;J)Ljava/util/List<Lnet/minecraft/client/renderer/block/model/BakedQuad;>;
        //    StackMapTable: 00 07 FF 00 27 00 06 07 00 02 07 00 A0 07 00 A2 04 07 00 9D 07 00 A4 00 01 07 00 04 42 07 00 A8 FF 00 43 00 0B 07 00 02 07 00 A0 07 00 A2 04 07 00 9D 07 00 A4 07 00 A8 07 00 BA 07 00 C1 07 00 C1 07 00 C7 00 00 FF 00 3C 00 10 07 00 02 07 00 A0 07 00 A2 04 07 00 9D 07 00 A4 07 00 A8 07 00 BA 07 00 C1 07 00 C1 07 00 C7 07 00 04 07 00 D1 07 00 C1 07 00 C1 07 00 C1 00 07 07 00 C1 07 00 D1 07 00 A0 07 00 A4 07 00 A2 07 00 D7 07 00 D9 FF 00 09 00 10 07 00 02 07 00 A0 07 00 A2 04 07 00 9D 07 00 A4 07 00 A8 07 00 BA 07 00 C1 07 00 C1 07 00 C7 07 00 04 07 00 D1 07 00 C1 07 00 C1 07 00 C1 00 07 07 00 C1 07 00 D1 07 00 A0 07 00 A4 07 00 A2 07 00 D7 07 00 D9 FF 00 14 00 0B 07 00 02 07 00 A0 07 00 A2 04 07 00 9D 07 00 A4 07 00 A8 07 00 BA 07 00 C1 07 00 C1 07 00 C7 00 00 FF 00 0F 00 04 07 00 02 07 00 A0 07 00 A2 04 00 01 07 00 EC
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     206    218    232    Any
        //  218    220    218    232    Any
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
    
    @Nullable
    protected ItemStack getItemStack() {
        return null;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    @NotNull
    public ItemOverrideList func_188617_f() {
        final ItemOverrideList field_188022_a = ItemOverrideList.field_188022_a;
        if (field_188022_a == null) {
            Intrinsics.throwNpe();
        }
        return field_188022_a;
    }
    
    @NotNull
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(@NotNull final ItemCameraTransforms$TransformType type) {
        Intrinsics.checkParameterIsNotNull((Object)type, "type");
        TRSRTransformation transform;
        if ((transform = this.transforms.get(type)) == null) {
            transform = this.getTransform(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        final Pair of = Pair.of((Object)this, (Object)transform.getMatrix());
        Intrinsics.checkExpressionValueIsNotNull((Object)of, "Pair.of<IBakedModel, Mat\u2026 0f, 0f, 0f, 1f)).matrix)");
        return (Pair<? extends IBakedModel, Matrix4f>)of;
    }
    
    protected final void setTransform(@NotNull final ItemCameraTransforms$TransformType type, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)type, "type");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        this.transforms.put(type, transform);
    }
    
    protected final void addThirdPersonTransform(@NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        this.setTransform(ItemCameraTransforms$TransformType.THIRD_PERSON_RIGHT_HAND, transform);
        this.setTransform(ItemCameraTransforms$TransformType.THIRD_PERSON_LEFT_HAND, this.toLeftHand(transform));
    }
    
    protected final void addFirstPersonTransform(@NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        this.setTransform(ItemCameraTransforms$TransformType.FIRST_PERSON_RIGHT_HAND, transform);
        this.setTransform(ItemCameraTransforms$TransformType.FIRST_PERSON_LEFT_HAND, this.toLeftHand(transform));
    }
    
    @NotNull
    protected final TRSRTransformation toLeftHand(@NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final TRSRTransformation blockCenterToCorner = TRSRTransformation.blockCenterToCorner(this.flipX.compose(TRSRTransformation.blockCornerToCenter(transform)).compose(this.flipX));
        Intrinsics.checkExpressionValueIsNotNull((Object)blockCenterToCorner, "TRSRTransformation.block\u2026rm)).compose(this.flipX))");
        return blockCenterToCorner;
    }
    
    @NotNull
    protected final TRSRTransformation getTransform(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        final TRSRTransformation blockCenterToCorner = TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(tx / 16, ty / 16, tz / 16), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null));
        Intrinsics.checkExpressionValueIsNotNull((Object)blockCenterToCorner, "TRSRTransformation.block\u2026),\n                null))");
        return blockCenterToCorner;
    }
    
    @NotNull
    public final ISelfRenderingBlock getRenderer() {
        return this.renderer;
    }
    
    @NotNull
    public final VertexFormat getFormat() {
        return this.format;
    }
    
    @Nullable
    public final TRSRTransformation getTransform() {
        return this.transform;
    }
    
    public SelfRenderingBakedModel(@NotNull final ISelfRenderingBlock renderer, @NotNull final VertexFormat format, @Nullable final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)renderer, "renderer");
        Intrinsics.checkParameterIsNotNull((Object)format, "format");
        this.renderer = renderer;
        this.format = format;
        this.transform = transform;
        this.cache = (Cache<String, List<IBakery>>)CacheBuilder.newBuilder().expireAfterAccess(42L, TimeUnit.SECONDS).build();
        this.transforms = new EnumMap<ItemCameraTransforms$TransformType, TRSRTransformation>(ItemCameraTransforms$TransformType.class);
        this.flipX = new TRSRTransformation((Vector3f)null, (Quat4f)null, new Vector3f(-1.0f, 1.0f, 1.0f), (Quat4f)null);
    }
}
