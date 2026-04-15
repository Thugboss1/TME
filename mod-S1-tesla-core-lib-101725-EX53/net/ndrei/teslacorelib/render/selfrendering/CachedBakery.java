// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.functions.Function5;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.Callable;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import kotlin.jvm.functions.Function3;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.google.common.cache.Cache;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u008b\u0001\b\u0016\u0012\u0081\u0001\u0010\u0002\u001a}\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0003¢\u0006\u0002\u0010\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0013J<\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Rf\u0010\u0016\u001aZ\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u0018\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0011 \u0019*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0010 \u0019*,\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u0018\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0011 \u0019*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0010\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000Re\u0010\u001a\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00180\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/CachedBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "bakery", "Lkotlin/Function5;", "Lnet/minecraft/block/state/IBlockState;", "Lkotlin/ParameterName;", "name", "state", "Lnet/minecraft/item/ItemStack;", "stack", "Lnet/minecraft/util/EnumFacing;", "side", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "vertexFormat", "Lnet/minecraftforge/common/model/TRSRTransformation;", "transform", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "(Lkotlin/jvm/functions/Function5;)V", "(Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;)V", "getBakery", "()Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "cache", "Lcom/google/common/cache/Cache;", "", "kotlin.jvm.PlatformType", "keyGetter", "Lkotlin/Function3;", "getKeyGetter", "()Lkotlin/jvm/functions/Function3;", "setKeyGetter", "(Lkotlin/jvm/functions/Function3;)V", "getQuads", "tesla-core-lib" })
public final class CachedBakery implements IBakery
{
    private final Cache<String, List<BakedQuad>> cache;
    @NotNull
    private Function3<? super IBlockState, ? super ItemStack, ? super EnumFacing, String> keyGetter;
    @NotNull
    private final IBakery bakery;
    
    @NotNull
    public final Function3<IBlockState, ItemStack, EnumFacing, String> getKeyGetter() {
        return (Function3<IBlockState, ItemStack, EnumFacing, String>)this.keyGetter;
    }
    
    public final void setKeyGetter(@NotNull final Function3<? super IBlockState, ? super ItemStack, ? super EnumFacing, String> <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.keyGetter = <set-?>;
    }
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final String key = (String)this.keyGetter.invoke((Object)state, (Object)stack, (Object)side);
        final Object value = this.cache.get((Object)key, (Callable)new CachedBakery$getQuads.CachedBakery$getQuads$1(this, state, stack, side, vertexFormat, transform));
        Intrinsics.checkExpressionValueIsNotNull(value, "cache.get(key) {\n       \u2026mat, transform)\n        }");
        return (List<BakedQuad>)value;
    }
    
    @NotNull
    public final IBakery getBakery() {
        return this.bakery;
    }
    
    public CachedBakery(@NotNull final IBakery bakery) {
        Intrinsics.checkParameterIsNotNull((Object)bakery, "bakery");
        this.bakery = bakery;
        this.cache = (Cache<String, List<BakedQuad>>)CacheBuilder.newBuilder().expireAfterAccess(42L, TimeUnit.SECONDS).build();
        this.keyGetter = (Function3<? super IBlockState, ? super ItemStack, ? super EnumFacing, String>)CachedBakery$keyGetter.CachedBakery$keyGetter$1.INSTANCE;
    }
    
    public CachedBakery(@NotNull final Function5<? super IBlockState, ? super ItemStack, ? super EnumFacing, ? super VertexFormat, ? super TRSRTransformation, ? extends List<BakedQuad>> bakery) {
        Intrinsics.checkParameterIsNotNull((Object)bakery, "bakery");
        this(new IBakery() {
            @NotNull
            @Override
            public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
                Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
                Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
                return (List)bakery.invoke((Object)state, (Object)stack, (Object)side, (Object)vertexFormat, (Object)transform);
            }
        });
    }
}
