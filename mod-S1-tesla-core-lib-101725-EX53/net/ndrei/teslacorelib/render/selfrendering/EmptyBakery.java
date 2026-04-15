// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.model.TRSRTransformation;
import org.jetbrains.annotations.NotNull;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import net.minecraft.block.state.IBlockState;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/EmptyBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "()V", "getQuads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "Lnet/minecraft/util/EnumFacing;", "vertexFormat", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tesla-core-lib" })
public final class EmptyBakery implements IBakery
{
    public static final EmptyBakery INSTANCE;
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        return new ArrayList<BakedQuad>();
    }
    
    private EmptyBakery() {
    }
    
    static {
        INSTANCE = new EmptyBakery();
    }
}
