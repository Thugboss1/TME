// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import mekanism.common.MekanismFluids;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import mekanism.common.MekanismBlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.api.EnumColor;
import net.minecraft.client.renderer.GlStateManager;
import java.util.HashMap;
import mekanism.client.render.MekanismRenderer;
import java.util.Map;
import mekanism.common.tile.TileEntityTeleporter;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTeleporter extends TileEntitySpecialRenderer<TileEntityTeleporter>
{
    private Map<Integer, MekanismRenderer.DisplayInteger> cachedOverlays;
    
    public RenderTeleporter() {
        this.cachedOverlays = new HashMap<Integer, MekanismRenderer.DisplayInteger>();
    }
    
    public void render(final TileEntityTeleporter tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.shouldRender) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179089_o();
            GlStateManager.func_179140_f();
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            MekanismRenderer.color(EnumColor.PURPLE, 0.75f);
            this.func_147499_a(TextureMap.field_110575_b);
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            final Coord4D obj = Coord4D.get(tileEntity).offset(EnumFacing.WEST);
            int type = 0;
            final IBlockState s = obj.getBlockState((IBlockAccess)tileEntity.func_145831_w());
            if (s.func_177230_c() == MekanismBlocks.BasicBlock && s.func_177230_c().func_176201_c(s) == 7) {
                type = 1;
            }
            final int display = this.getOverlayDisplay(type).display;
            GlStateManager.func_179148_o(display);
            MekanismRenderer.resetColor();
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179145_e();
            GlStateManager.func_179129_p();
            GlStateManager.func_179121_F();
        }
    }
    
    private MekanismRenderer.DisplayInteger getOverlayDisplay(final Integer type) {
        if (this.cachedOverlays.containsKey(type)) {
            return this.cachedOverlays.get(type);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = Blocks.field_150348_b;
        toReturn.setTexture(MekanismFluids.Oxygen.getSprite());
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        this.cachedOverlays.put(type, display);
        switch (type) {
            case 0: {
                toReturn.minY = 1.0;
                toReturn.maxY = 3.0;
                toReturn.minX = 0.46;
                toReturn.minZ = 0.0;
                toReturn.maxX = 0.54;
                toReturn.maxZ = 1.0;
                break;
            }
            case 1: {
                toReturn.minY = 1.0;
                toReturn.maxY = 3.0;
                toReturn.minX = 0.0;
                toReturn.minZ = 0.46;
                toReturn.maxX = 1.0;
                toReturn.maxZ = 0.54;
                break;
            }
        }
        MekanismRenderer.renderObject(toReturn);
        MekanismRenderer.DisplayInteger.endList();
        return display;
    }
}
