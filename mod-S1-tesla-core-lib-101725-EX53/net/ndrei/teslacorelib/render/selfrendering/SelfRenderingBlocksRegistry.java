// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.MinecraftForge;
import java.util.LinkedHashMap;
import net.minecraft.client.resources.IResourceManager;
import java.util.Collection;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraftforge.client.event.TextureStitchEvent;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import net.minecraftforge.client.model.IModel;
import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fml.common.ModContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry;", "", "()V", "addBlock", "", "block", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "initialize", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "container", "Lnet/minecraftforge/fml/common/ModContainer;", "SelfRenderingInventoryModel", "SelfRenderingModel", "SelfRenderingModelLoader", "tesla-core-lib" })
public final class SelfRenderingBlocksRegistry
{
    public static final SelfRenderingBlocksRegistry INSTANCE;
    
    public final void initialize(@NotNull final ASMDataTable asm, @Nullable final ModContainer container) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        if (TeslaCoreLib.INSTANCE.isClientSide()) {
            SelfRenderingModelLoader.INSTANCE.initialize(asm, container);
        }
    }
    
    public final void addBlock(@NotNull final ISelfRenderingBlock block) {
        Intrinsics.checkParameterIsNotNull((Object)block, "block");
        if (TeslaCoreLib.INSTANCE.isClientSide()) {
            SelfRenderingModelLoader.INSTANCE.addBlock(block);
        }
    }
    
    private SelfRenderingBlocksRegistry() {
    }
    
    static {
        INSTANCE = new SelfRenderingBlocksRegistry();
    }
    
    @SideOnly(Side.CLIENT)
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010\u001b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\"" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader;", "Lnet/minecraftforge/client/model/ICustomModelLoader;", "()V", "blocks", "", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "models", "", "", "Lnet/minecraftforge/client/model/IModel;", "accepts", "", "modelLocation", "Lnet/minecraft/util/ResourceLocation;", "addBlock", "", "block", "getTransform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "xRot", "", "yRot", "initialize", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "container", "Lnet/minecraftforge/fml/common/ModContainer;", "loadModel", "onResourceManagerReload", "resourceManager", "Lnet/minecraft/client/resources/IResourceManager;", "stitchEvent", "ev", "Lnet/minecraftforge/client/event/TextureStitchEvent;", "tesla-core-lib" })
    public static final class SelfRenderingModelLoader implements ICustomModelLoader
    {
        private static final List<ISelfRenderingBlock> blocks;
        private static final Map<String, IModel> models;
        public static final SelfRenderingModelLoader INSTANCE;
        
        public final void initialize(@NotNull final ASMDataTable asm, @Nullable final ModContainer container) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
            new SelfRenderingBlocksRegistry$SelfRenderingModelLoader$initialize.SelfRenderingBlocksRegistry$SelfRenderingModelLoader$initialize$1(this, (Function3)SelfRenderingBlocksRegistry$SelfRenderingModelLoader$initialize.SelfRenderingBlocksRegistry$SelfRenderingModelLoader$initialize$2.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)SelfRenderingBlock.class) }).process(asm, container);
        }
        
        public final void addBlock(@NotNull final ISelfRenderingBlock block) {
            Intrinsics.checkParameterIsNotNull((Object)block, "block");
            SelfRenderingModelLoader.blocks.add(block);
        }
        
        @SubscribeEvent
        public final void stitchEvent(@NotNull final TextureStitchEvent ev) {
            Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
            final List stuff = new ArrayList();
            final TextureMap map = ev.getMap();
            final Minecraft func_71410_x = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
            if (Intrinsics.areEqual((Object)map, (Object)func_71410_x.func_147117_R())) {
                final Iterable $receiver$iv = SelfRenderingModelLoader.blocks;
                for (final Object element$iv : $receiver$iv) {
                    final ISelfRenderingBlock it = (ISelfRenderingBlock)element$iv;
                    final Iterable $receiver$iv2 = it.getTextures();
                    for (final Object element$iv2 : $receiver$iv2) {
                        final ResourceLocation it2 = (ResourceLocation)element$iv2;
                        if (!stuff.contains(it2.toString())) {
                            ev.getMap().func_174942_a(it2);
                            final List list = stuff;
                            final String string = it2.toString();
                            Intrinsics.checkExpressionValueIsNotNull((Object)string, "it.toString()");
                            list.add(string);
                        }
                    }
                }
            }
        }
        
        @NotNull
        public IModel loadModel(@Nullable final ResourceLocation modelLocation) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: checkcast       Ljava/lang/Iterable;
            //     6: astore_3        /* $receiver$iv */
            //     7: aload_3         /* $receiver$iv */
            //     8: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    13: astore          4
            //    15: aload           4
            //    17: invokeinterface java/util/Iterator.hasNext:()Z
            //    22: ifeq            60
            //    25: aload           4
            //    27: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    32: astore          element$iv
            //    34: aload           element$iv
            //    36: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;
            //    39: astore          it
            //    41: aload           it
            //    43: invokeinterface net/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock.getRegistryName:()Lnet/minecraft/util/ResourceLocation;
            //    48: aload_1         /* modelLocation */
            //    49: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    52: ifeq            15
            //    55: aload           element$iv
            //    57: goto            73
            //    60: new             Ljava/util/NoSuchElementException;
            //    63: dup            
            //    64: ldc             "Collection contains no element matching the predicate."
            //    66: invokespecial   java/util/NoSuchElementException.<init>:(Ljava/lang/String;)V
            //    69: checkcast       Ljava/lang/Throwable;
            //    72: athrow         
            //    73: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;
            //    76: astore_2        /* block */
            //    77: getstatic       net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.models:Ljava/util/Map;
            //    80: astore_3       
            //    81: aload_1         /* modelLocation */
            //    82: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
            //    85: astore          key$iv
            //    87: aload_3         /* $receiver$iv */
            //    88: aload           key$iv
            //    90: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //    95: astore          value$iv
            //    97: aload           value$iv
            //    99: ifnonnull       468
            //   102: nop            
            //   103: aload_1         /* modelLocation */
            //   104: instanceof      Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   107: ifeq            456
            //   110: aload_1         /* modelLocation */
            //   111: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   114: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   117: dup            
            //   118: ifnonnull       125
            //   121: pop            
            //   122: goto            176
            //   125: astore          6
            //   127: aload           6
            //   129: invokevirtual   java/lang/String.hashCode:()I
            //   132: tableswitch {
            //          253768376: 152
            //          default: 176
            //        }
            //   152: aload           6
            //   154: ldc             "inventory"
            //   156: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
            //   159: ifeq            176
            //   162: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingInventoryModel;
            //   165: dup            
            //   166: aload_2         /* block */
            //   167: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingInventoryModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;)V
            //   170: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   173: goto            455
            //   176: aload_2         /* block */
            //   177: instanceof      Lnet/ndrei/teslacorelib/render/selfrendering/IProvideVariantTransform;
            //   180: ifeq            217
            //   183: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   186: dup            
            //   187: aload_2         /* block */
            //   188: aload_2         /* block */
            //   189: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/IProvideVariantTransform;
            //   192: aload_1         /* modelLocation */
            //   193: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   196: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   199: dup            
            //   200: ldc             "modelLocation.variant"
            //   202: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   205: invokeinterface net/ndrei/teslacorelib/render/selfrendering/IProvideVariantTransform.getTransform:(Ljava/lang/String;)Lnet/minecraftforge/common/model/TRSRTransformation;
            //   210: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   213: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   216: areturn        
            //   217: aload_1         /* modelLocation */
            //   218: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   221: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   224: dup            
            //   225: ldc             "modelLocation.variant"
            //   227: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   230: checkcast       Ljava/lang/CharSequence;
            //   233: ldc             "facing=north"
            //   235: checkcast       Ljava/lang/CharSequence;
            //   238: iconst_0       
            //   239: iconst_2       
            //   240: aconst_null    
            //   241: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
            //   244: ifeq            269
            //   247: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   250: dup            
            //   251: aload_2         /* block */
            //   252: getstatic       net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.INSTANCE:Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader;
            //   255: iconst_0       
            //   256: iconst_0       
            //   257: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.getTransform:(II)Lnet/minecraftforge/common/model/TRSRTransformation;
            //   260: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   263: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   266: goto            454
            //   269: aload_1         /* modelLocation */
            //   270: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   273: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   276: dup            
            //   277: ldc             "modelLocation.variant"
            //   279: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   282: checkcast       Ljava/lang/CharSequence;
            //   285: ldc_w           "facing=south"
            //   288: checkcast       Ljava/lang/CharSequence;
            //   291: iconst_0       
            //   292: iconst_2       
            //   293: aconst_null    
            //   294: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
            //   297: ifeq            324
            //   300: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   303: dup            
            //   304: aload_2         /* block */
            //   305: getstatic       net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.INSTANCE:Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader;
            //   308: iconst_0       
            //   309: sipush          180
            //   312: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.getTransform:(II)Lnet/minecraftforge/common/model/TRSRTransformation;
            //   315: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   318: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   321: goto            454
            //   324: aload_1         /* modelLocation */
            //   325: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   328: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   331: dup            
            //   332: ldc             "modelLocation.variant"
            //   334: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   337: checkcast       Ljava/lang/CharSequence;
            //   340: ldc_w           "facing=east"
            //   343: checkcast       Ljava/lang/CharSequence;
            //   346: iconst_0       
            //   347: iconst_2       
            //   348: aconst_null    
            //   349: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
            //   352: ifeq            378
            //   355: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   358: dup            
            //   359: aload_2         /* block */
            //   360: getstatic       net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.INSTANCE:Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader;
            //   363: iconst_0       
            //   364: bipush          90
            //   366: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.getTransform:(II)Lnet/minecraftforge/common/model/TRSRTransformation;
            //   369: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   372: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   375: goto            454
            //   378: aload_1         /* modelLocation */
            //   379: checkcast       Lnet/minecraft/client/renderer/block/model/ModelResourceLocation;
            //   382: invokevirtual   net/minecraft/client/renderer/block/model/ModelResourceLocation.func_177518_c:()Ljava/lang/String;
            //   385: dup            
            //   386: ldc             "modelLocation.variant"
            //   388: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   391: checkcast       Ljava/lang/CharSequence;
            //   394: ldc_w           "facing=west"
            //   397: checkcast       Ljava/lang/CharSequence;
            //   400: iconst_0       
            //   401: iconst_2       
            //   402: aconst_null    
            //   403: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
            //   406: ifeq            433
            //   409: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   412: dup            
            //   413: aload_2         /* block */
            //   414: getstatic       net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.INSTANCE:Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader;
            //   417: iconst_0       
            //   418: sipush          270
            //   421: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModelLoader.getTransform:(II)Lnet/minecraftforge/common/model/TRSRTransformation;
            //   424: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   427: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   430: goto            454
            //   433: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;
            //   436: dup            
            //   437: aload_2         /* block */
            //   438: invokestatic    net/minecraftforge/common/model/TRSRTransformation.identity:()Lnet/minecraftforge/common/model/TRSRTransformation;
            //   441: dup            
            //   442: ldc_w           "TRSRTransformation.identity()"
            //   445: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   448: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V
            //   451: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   454: areturn        
            //   455: areturn        
            //   456: new             Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingInventoryModel;
            //   459: dup            
            //   460: aload_2         /* block */
            //   461: invokespecial   net/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingInventoryModel.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;)V
            //   464: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   467: areturn        
            //   468: aload           value$iv
            //   470: checkcast       Lnet/minecraftforge/client/model/IModel;
            //   473: areturn        
            //    StackMapTable: 00 0F FE 00 0F 00 07 00 8C 07 00 92 2C FF 00 0C 00 07 07 00 02 07 00 A2 00 07 00 8C 07 00 92 07 00 04 07 00 9C 00 01 07 00 04 FF 00 33 00 07 07 00 02 07 00 A2 07 00 9C 07 00 D2 07 00 CC 07 00 04 07 00 9C 00 01 07 00 CC FF 00 1A 00 07 07 00 02 07 00 A2 07 00 9C 07 00 D2 07 00 CC 07 00 04 07 00 CC 00 00 FF 00 17 00 07 07 00 02 07 00 A2 07 00 9C 07 00 D2 07 00 CC 07 00 04 07 00 04 00 00 28 33 36 35 36 54 07 00 EA FF 00 00 00 07 07 00 02 07 00 A2 07 00 9C 07 00 D2 07 00 CC 07 00 04 07 00 CC 00 01 07 00 EA FF 00 00 00 07 07 00 02 07 00 A2 07 00 9C 07 00 D2 07 00 CC 07 00 04 07 00 9C 00 00 0B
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
        
        @NotNull
        public final TRSRTransformation getTransform(final int xRot, final int yRot) {
            return new TRSRTransformation(ModelRotation.func_177524_a(xRot, yRot));
        }
        
        public boolean accepts(@Nullable final ResourceLocation modelLocation) {
            if (modelLocation != null) {
                final ResourceLocation rl = modelLocation;
                final Iterable $receiver$iv = SelfRenderingModelLoader.blocks;
                boolean b;
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $receiver$iv) {
                        final ISelfRenderingBlock it = (ISelfRenderingBlock)element$iv;
                        if (Intrinsics.areEqual((Object)it.getRegistryName(), (Object)rl)) {
                            b = true;
                            return b;
                        }
                    }
                    b = false;
                }
                return b;
            }
            return false;
        }
        
        public void func_110549_a(@Nullable final IResourceManager resourceManager) {
        }
        
        private SelfRenderingModelLoader() {
        }
        
        static {
            final SelfRenderingModelLoader selfRenderingModelLoader = INSTANCE = new SelfRenderingModelLoader();
            blocks = new ArrayList<ISelfRenderingBlock>();
            models = new LinkedHashMap<String, IModel>();
            MinecraftForge.EVENT_BUS.register((Object)selfRenderingModelLoader);
            ModelLoaderRegistry.registerLoader((ICustomModelLoader)selfRenderingModelLoader);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingModel;", "Lnet/minecraftforge/client/model/IModel;", "block", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraftforge/common/model/TRSRTransformation;)V", "getBlock", "()Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "getTransform", "()Lnet/minecraftforge/common/model/TRSRTransformation;", "bake", "Lnet/minecraft/client/renderer/block/model/IBakedModel;", "state", "Lnet/minecraftforge/common/model/IModelState;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "bakedTextureGetter", "Ljava/util/function/Function;", "Lnet/minecraft/util/ResourceLocation;", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "tesla-core-lib" })
    public static final class SelfRenderingModel implements IModel
    {
        @NotNull
        private final ISelfRenderingBlock block;
        @NotNull
        private final TRSRTransformation transform;
        
        @NotNull
        public IBakedModel bake(@NotNull final IModelState state, @NotNull final VertexFormat format, @NotNull final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            Intrinsics.checkParameterIsNotNull((Object)state, "state");
            Intrinsics.checkParameterIsNotNull((Object)format, "format");
            Intrinsics.checkParameterIsNotNull((Object)bakedTextureGetter, "bakedTextureGetter");
            return (IBakedModel)new SelfRenderingBakedModel(this.block, format, this.transform);
        }
        
        @NotNull
        public final ISelfRenderingBlock getBlock() {
            return this.block;
        }
        
        @NotNull
        public final TRSRTransformation getTransform() {
            return this.transform;
        }
        
        public SelfRenderingModel(@NotNull final ISelfRenderingBlock block, @NotNull final TRSRTransformation transform) {
            Intrinsics.checkParameterIsNotNull((Object)block, "block");
            Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
            this.block = block;
            this.transform = transform;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBlocksRegistry$SelfRenderingInventoryModel;", "Lnet/minecraftforge/client/model/IModel;", "block", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;)V", "getBlock", "()Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "bake", "Lnet/minecraft/client/renderer/block/model/IBakedModel;", "state", "Lnet/minecraftforge/common/model/IModelState;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "bakedTextureGetter", "Ljava/util/function/Function;", "Lnet/minecraft/util/ResourceLocation;", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "tesla-core-lib" })
    public static final class SelfRenderingInventoryModel implements IModel
    {
        @NotNull
        private final ISelfRenderingBlock block;
        
        @NotNull
        public IBakedModel bake(@NotNull final IModelState state, @NotNull final VertexFormat format, @NotNull final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            Intrinsics.checkParameterIsNotNull((Object)state, "state");
            Intrinsics.checkParameterIsNotNull((Object)format, "format");
            Intrinsics.checkParameterIsNotNull((Object)bakedTextureGetter, "bakedTextureGetter");
            return (IBakedModel)new SelfRenderingInventoryBakedModel(this.block, format, (ItemStack)null, 4, null);
        }
        
        @NotNull
        public final ISelfRenderingBlock getBlock() {
            return this.block;
        }
        
        public SelfRenderingInventoryModel(@NotNull final ISelfRenderingBlock block) {
            Intrinsics.checkParameterIsNotNull((Object)block, "block");
            this.block = block;
        }
    }
}
