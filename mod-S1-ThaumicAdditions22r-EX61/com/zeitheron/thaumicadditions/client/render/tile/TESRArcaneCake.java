// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.client.render.vertex.SimpleBlockRendering;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileArcaneCake;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileArcaneCake.class)
public class TESRArcaneCake extends TESR<TileArcaneCake>
{
    ResourceLocation cakeTop;
    
    public TESRArcaneCake() {
        this.cakeTop = new ResourceLocation("thaumadditions", "textures/blocks/cake_top_cherries.png");
    }
    
    public void renderTileEntityAt(final TileArcaneCake te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        GlStateManager.func_179112_b(771, 1);
        final SimpleBlockRendering sbr = RenderBlocks.forMod("thaumadditions").simpleRenderer;
        UtilsFX.bindTexture(this.cakeTop);
        sbr.begin();
        sbr.setBrightness(this.getBrightnessForRB((TileEntity)te, sbr.rb));
        sbr.setSprite((TextureAtlasSprite)TextureAtlasSpriteFull.sprite);
        sbr.disableFaces();
        sbr.enableFace(EnumFacing.UP);
        sbr.setColor(EnumFacing.UP, 0xFF000000 | te.getRGB());
        final AxisAlignedBB aabb = te.func_145831_w().func_180495_p(te.func_174877_v()).func_185890_d((IBlockAccess)te.func_145831_w(), te.func_174877_v());
        if (aabb != null) {
            sbr.setRenderBounds(aabb.func_72317_d(0.0, 6.25E-4, 0.0));
        }
        sbr.drawBlock(x, y, z);
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179145_e();
    }
}
