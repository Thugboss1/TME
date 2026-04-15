// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.Intrinsics;
import kotlin.collections.CollectionsKt;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0017J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0017JH\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020 H\u0017¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/ISelfRenderingBlock;", "", "getBakeries", "", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "layer", "Lnet/minecraft/util/BlockRenderLayer;", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "Lnet/minecraft/util/EnumFacing;", "rand", "", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "getParticleTexture", "Lnet/minecraft/util/ResourceLocation;", "getRegistryName", "getTextures", "renderTESR", "", "proxy", "Lnet/ndrei/teslacorelib/render/selfrendering/TESRProxy;", "te", "Lnet/minecraft/tileentity/TileEntity;", "x", "", "y", "z", "partialTicks", "", "destroyStage", "", "alpha", "tesla-core-lib" })
public interface ISelfRenderingBlock
{
    @Nullable
    ResourceLocation getRegistryName();
    
    @SideOnly(Side.CLIENT)
    @NotNull
    List<ResourceLocation> getTextures();
    
    @SideOnly(Side.CLIENT)
    @NotNull
    List<IBakery> getBakeries(@Nullable final BlockRenderLayer p0, @Nullable final IBlockState p1, @Nullable final ItemStack p2, @Nullable final EnumFacing p3, final long p4, @NotNull final TRSRTransformation p5);
    
    @SideOnly(Side.CLIENT)
    @Nullable
    ResourceLocation getParticleTexture();
    
    @SideOnly(Side.CLIENT)
    void renderTESR(@NotNull final TESRProxy p0, @NotNull final TileEntity p1, final double p2, final double p3, final double p4, final float p5, final int p6, final float p7);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        @SideOnly(Side.CLIENT)
        @NotNull
        public static List<ResourceLocation> getTextures(final ISelfRenderingBlock $this) {
            return CollectionsKt.emptyList();
        }
        
        @SideOnly(Side.CLIENT)
        @NotNull
        public static List<IBakery> getBakeries(final ISelfRenderingBlock $this, @Nullable final BlockRenderLayer layer, @Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, final long rand, @NotNull final TRSRTransformation transform) {
            Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
            return CollectionsKt.emptyList();
        }
        
        @SideOnly(Side.CLIENT)
        @Nullable
        public static ResourceLocation getParticleTexture(final ISelfRenderingBlock $this) {
            return (ResourceLocation)CollectionsKt.firstOrNull((List)$this.getTextures());
        }
        
        @SideOnly(Side.CLIENT)
        public static void renderTESR(final ISelfRenderingBlock $this, @NotNull final TESRProxy proxy, @NotNull final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
            Intrinsics.checkParameterIsNotNull((Object)proxy, "proxy");
            Intrinsics.checkParameterIsNotNull((Object)te, "te");
        }
    }
}
