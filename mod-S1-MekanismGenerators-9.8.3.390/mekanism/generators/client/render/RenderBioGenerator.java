// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import java.util.EnumMap;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import mekanism.generators.client.model.ModelBioGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntityBioGenerator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderBioGenerator extends TileEntitySpecialRenderer<TileEntityBioGenerator>
{
    private static final int stages = 40;
    private ModelBioGenerator model;
    private Map<EnumFacing, MekanismRenderer.DisplayInteger[]> energyDisplays;
    
    public RenderBioGenerator() {
        this.model = new ModelBioGenerator();
        this.energyDisplays = new EnumMap<EnumFacing, MekanismRenderer.DisplayInteger[]>(EnumFacing.class);
    }
    
    public void render(final TileEntityBioGenerator tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.bioFuelSlot.fluidStored > 0) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179089_o();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            this.func_147499_a(TextureMap.field_110575_b);
            this.getDisplayList(tileEntity.facing)[tileEntity.getScaledFuelLevel(39)].render();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
            GlStateManager.func_179129_p();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "BioGenerator.png"));
        MekanismRenderer.rotate(tileEntity.facing, 180.0f, 0.0f, 270.0f, 90.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.render(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    private MekanismRenderer.DisplayInteger[] getDisplayList(final EnumFacing side) {
        if (this.energyDisplays.containsKey(side)) {
            return this.energyDisplays.get(side);
        }
        final MekanismRenderer.DisplayInteger[] displays = new MekanismRenderer.DisplayInteger[40];
        final MekanismRenderer.Model3D model3D = new MekanismRenderer.Model3D();
        model3D.baseBlock = (Block)Blocks.field_150355_j;
        model3D.setTexture(MekanismRenderer.energyIcon);
        for (int i = 0; i < 40; ++i) {
            displays[i] = MekanismRenderer.DisplayInteger.createAndStart();
            switch (side) {
                case NORTH: {
                    model3D.minZ = 0.5;
                    model3D.maxZ = 0.875;
                    model3D.minX = 0.1875;
                    model3D.maxX = 0.8215;
                    break;
                }
                case SOUTH: {
                    model3D.minZ = 0.125;
                    model3D.maxZ = 0.5;
                    model3D.minX = 0.1875;
                    model3D.maxX = 0.8215;
                    break;
                }
                case WEST: {
                    model3D.minX = 0.5;
                    model3D.maxX = 0.875;
                    model3D.minZ = 0.1875;
                    model3D.maxZ = 0.8215;
                    break;
                }
                case EAST: {
                    model3D.minX = 0.125;
                    model3D.maxX = 0.5;
                    model3D.minZ = 0.1875;
                    model3D.maxZ = 0.8215;
                    break;
                }
            }
            model3D.minY = 0.4385;
            model3D.maxY = 0.4375 + i / 40.0f * 0.4375 + 0.001;
            MekanismRenderer.renderObject(model3D);
            MekanismRenderer.DisplayInteger.endList();
        }
        this.energyDisplays.put(side, displays);
        return displays;
    }
}
