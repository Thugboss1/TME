// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraftforge.common.model.TRSRTransformation;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingInventoryBakedModel;", "Lnet/ndrei/teslacorelib/render/selfrendering/SelfRenderingBakedModel;", "renderer", "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "currentStack", "Lnet/minecraft/item/ItemStack;", "(Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraft/item/ItemStack;)V", "getCurrentStack", "()Lnet/minecraft/item/ItemStack;", "itemStack", "getItemStack", "getOverrides", "Lnet/minecraft/client/renderer/block/model/ItemOverrideList;", "isAmbientOcclusion", "", "isGui3d", "tesla-core-lib" })
public final class SelfRenderingInventoryBakedModel extends SelfRenderingBakedModel
{
    @NotNull
    private final ItemStack currentStack;
    
    @Nullable
    @Override
    protected ItemStack getItemStack() {
        return this.currentStack;
    }
    
    @Override
    public boolean func_177555_b() {
        return true;
    }
    
    @Override
    public boolean func_177556_c() {
        return true;
    }
    
    @NotNull
    @Override
    public ItemOverrideList func_188617_f() {
        final SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1 selfRenderingInventoryBakedModel$getOverrides$1 = new(net.ndrei.teslacorelib.render.selfrendering.SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1.class)();
        final SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1 selfRenderingInventoryBakedModel$getOverrides$2 = selfRenderingInventoryBakedModel$getOverrides$1;
        final SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1 selfRenderingInventoryBakedModel$getOverrides$3 = selfRenderingInventoryBakedModel$getOverrides$1;
        final List list = new ArrayList();
        final SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1 selfRenderingInventoryBakedModel$getOverrides$4 = selfRenderingInventoryBakedModel$getOverrides$3;
        new SelfRenderingInventoryBakedModel$getOverrides.SelfRenderingInventoryBakedModel$getOverrides$1(list);
        return (ItemOverrideList)selfRenderingInventoryBakedModel$getOverrides$4;
    }
    
    @NotNull
    public final ItemStack getCurrentStack() {
        return this.currentStack;
    }
    
    public SelfRenderingInventoryBakedModel(@NotNull final ISelfRenderingBlock renderer, @NotNull final VertexFormat format, @NotNull final ItemStack currentStack) {
        Intrinsics.checkParameterIsNotNull((Object)renderer, "renderer");
        Intrinsics.checkParameterIsNotNull((Object)format, "format");
        Intrinsics.checkParameterIsNotNull((Object)currentStack, "currentStack");
        super(renderer, format, null, 4, null);
        this.currentStack = currentStack;
        super.setTransform(ItemCameraTransforms$TransformType.GUI, super.getTransform(-15.0f, -3.5f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f));
        super.setTransform(ItemCameraTransforms$TransformType.GROUND, super.getTransform(-6.0f, -4.0f, -6.0f, 0.0f, 0.0f, 0.0f, 0.25f));
        super.setTransform(ItemCameraTransforms$TransformType.FIXED, super.getTransform(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        super.addThirdPersonTransform(super.getTransform(-4.0f, -4.0f, -6.0f, 75.0f, 45.0f, 0.0f, 0.375f));
        super.addFirstPersonTransform(super.getTransform(-6.0f, -4.0f, -6.0f, 0.0f, 45.0f, 0.0f, 0.4f));
    }
}
