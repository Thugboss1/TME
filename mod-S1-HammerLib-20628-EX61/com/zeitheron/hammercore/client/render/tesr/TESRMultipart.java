// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.api.multipart.IMultipartRender;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.zeitheron.hammercore.internal.blocks.multipart.BlockMultipart;
import java.util.List;
import com.zeitheron.hammercore.HammerCore;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.api.multipart.MultipartRenderingRegistry;
import com.zeitheron.hammercore.api.multipart.MultipartSignature;
import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.hammercore.raytracer.RayTracer;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;

@AtTESR(TileMultipart.class)
public class TESRMultipart extends TESR<TileMultipart>
{
    @Override
    public void renderTileEntityAt(final TileMultipart te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        try {
            final List<MultipartSignature> mps = te.signatures();
            if (mps == null) {
                return;
            }
            final BlockMultipart bmp = BlocksHC.MULTIPART;
            final World w = te.func_145831_w();
            final EntityPlayer p = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            final Cuboid6 cbd = bmp.getCuboidFromRTR(te.func_145831_w(), bmp.func_180636_a(w.func_180495_p(te.func_174877_v()), w, te.func_174877_v(), RayTracer.getCorrectedHeadVec((EntityLivingBase)p), RayTracer.getEndVec(p)));
            final AxisAlignedBB aabb = (cbd != null) ? cbd.aabb() : null;
            for (final MultipartSignature s : mps) {
                final IMultipartRender render = MultipartRenderingRegistry.getRender(s);
                GL11.glPushMatrix();
                if (render != null) {
                    render.renderMultipartAt(s, x, y, z, partialTicks, (aabb != null && s.getBoundingBox() != null && aabb.equals((Object)s.getBoundingBox())) ? destroyStage : null);
                }
                GL11.glPopMatrix();
            }
        }
        catch (final Throwable err) {
            HammerCore.LOG.error("Failed to render multipart at " + te.func_174877_v() + ": " + err);
        }
    }
    
    @Override
    public boolean canRenderFromNbt() {
        return false;
    }
}
