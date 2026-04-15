// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import appeng.hooks.CompassResult;
import appeng.hooks.CompassManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import javax.vecmath.AxisAngle4f;
import javax.vecmath.Matrix4f;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.misc.BlockSkyCompass;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class SkyCompassBakedModel implements IBakedModel
{
    private final IBakedModel base;
    private final IBakedModel pointer;
    private float fallbackRotation;
    
    public SkyCompassBakedModel(final IBakedModel base, final IBakedModel pointer) {
        this.fallbackRotation = 0.0f;
        this.base = base;
        this.pointer = pointer;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        float rotation = 0.0f;
        if (state instanceof IExtendedBlockState) {
            final Float rotationOpt = (Float)((IExtendedBlockState)state).getValue((IUnlistedProperty)BlockSkyCompass.ROTATION);
            if (rotationOpt != null) {
                rotation = rotationOpt;
            }
        }
        else if (state == null) {
            rotation = this.fallbackRotation;
        }
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        quads.addAll(this.base.func_188616_a(state, side, rand));
        if (side == null) {
            final Matrix4f matrix = new Matrix4f();
            matrix.setIdentity();
            matrix.setRotation(new AxisAngle4f(0.0f, 1.0f, 0.0f, rotation));
            final MatrixVertexTransformer transformer = new MatrixVertexTransformer(matrix);
            for (final BakedQuad bakedQuad : this.pointer.func_188616_a(state, side, rand)) {
                final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(bakedQuad.getFormat());
                transformer.setParent((IVertexConsumer)builder);
                transformer.setVertexFormat(builder.getVertexFormat());
                bakedQuad.pipe((IVertexConsumer)transformer);
                builder.setQuadOrientation((EnumFacing)null);
                final BakedQuad q = (BakedQuad)builder.build();
                quads.add(q);
            }
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return this.base.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.base.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.base.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return new ItemOverrideList(Collections.emptyList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                if (world != null && entity instanceof EntityPlayerSP) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    final float offRads = (float)(player.field_70177_z / 180.0f * 3.1415927f + 3.141592653589793);
                    SkyCompassBakedModel.this.fallbackRotation = offRads + SkyCompassBakedModel.getAnimatedRotation(player.func_180425_c(), true);
                }
                else {
                    SkyCompassBakedModel.this.fallbackRotation = SkyCompassBakedModel.getAnimatedRotation(null, false);
                }
                return originalModel;
            }
        };
    }
    
    public static float getAnimatedRotation(@Nullable final BlockPos pos, final boolean prefetch) {
        if (pos != null) {
            final CompassResult cr = CompassManager.INSTANCE.getCompassDirection(0L, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            if (prefetch) {
                for (int i = 0; i < 3; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        CompassManager.INSTANCE.getCompassDirection(0L, pos.func_177958_n() + i - 1, pos.func_177956_o(), pos.func_177952_p() + j - 1);
                    }
                }
            }
            if (cr.isValidResult()) {
                if (cr.isSpin()) {
                    long timeMillis = System.currentTimeMillis();
                    timeMillis %= 500L;
                    return timeMillis / 500.0f * 3.1415927f * 2.0f;
                }
                return (float)cr.getRad();
            }
        }
        long timeMillis2 = System.currentTimeMillis();
        timeMillis2 %= 3000L;
        return timeMillis2 / 3000.0f * 3.1415927f * 2.0f;
    }
}
