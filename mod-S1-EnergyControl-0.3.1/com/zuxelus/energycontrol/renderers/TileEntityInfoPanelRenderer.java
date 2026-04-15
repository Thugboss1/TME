// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.tileentities.Screen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityInfoPanelRenderer extends TileEntitySpecialRenderer<TileEntityInfoPanel>
{
    private static final ResourceLocation TEXTURE;
    public static final ResourceLocation SCREEN;
    
    private static String implodeArray(final String[] inputArray, final String glueString) {
        String output = "";
        if (inputArray.length > 0) {
            final StringBuilder sb = new StringBuilder();
            for (final String s : inputArray) {
                if (s != null) {
                    if (!s.isEmpty()) {
                        sb.append(glueString);
                        sb.append(s);
                    }
                }
            }
            output = sb.toString();
            if (output.length() > 1) {
                output = output.substring(1);
            }
        }
        return output;
    }
    
    public void render(final TileEntityInfoPanel te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeRenderer.rotateBlock(te.getFacing(), te.getRotation());
        final int color = te.getColored() ? te.getColorBackground() : -16724992;
        if (destroyStage > -1) {
            this.func_147499_a(TileEntityInfoPanelRenderer.field_178460_a[destroyStage]);
            CubeRenderer.DESTROY.render(0.03125f);
        }
        else {
            this.func_147499_a(TileEntityInfoPanelRenderer.TEXTURE);
            CubeRenderer.MODEL.render(0.03125f);
            this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
            drawFace(te.findTexture(), color, te.getPowered());
            CubeRenderer.rotateBlockText(te.getFacing(), te.getRotation());
            if (te.getPowered()) {
                final List<PanelString> joinedData = te.getPanelStringList(false, te.getShowLabels());
                this.drawText(te, joinedData);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static void drawFace(final int texture, final int color, final boolean isPowered) {
        if (isPowered) {
            GlStateManager.func_179140_f();
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        final double x = texture / 4 * 0.25;
        final double y = texture % 4 * 0.25;
        drawPositionColor(bufferbuilder, x, y, x + 0.25, y + 0.25, color);
        tessellator.func_78381_a();
        if (isPowered) {
            GlStateManager.func_179145_e();
        }
    }
    
    static void drawPositionColor(final BufferBuilder builder, final double uMin, final double vMin, final double uMax, final double vMax, final long color) {
        final float f = (color >> 24 & 0xFFL) / 255.0f;
        final float f2 = (color >> 16 & 0xFFL) / 255.0f;
        final float f3 = (color >> 8 & 0xFFL) / 255.0f;
        final float f4 = (color & 0xFFL) / 255.0f;
        builder.func_181662_b(1.0, 0.0, 0.0).func_187315_a(uMin, vMax).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(uMax, vMax).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(0.0, 1.0, 0.0).func_187315_a(uMax, vMin).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(1.0, 1.0, 0.0).func_187315_a(uMin, vMin).func_181666_a(f2, f3, f4, f).func_181675_d();
    }
    
    private void drawText(final TileEntityInfoPanel panel, final List<PanelString> joinedData) {
        final Screen screen = panel.getScreen();
        final BlockPos pos = panel.func_174877_v();
        float displayWidth = 0.875f;
        float displayHeight = 0.875f;
        final float dx = 0.0f;
        float dy = 0.0f;
        float dz = 0.0f;
        if (screen != null) {
            switch (panel.getFacing()) {
                case UP: {
                    switch (panel.getRotation()) {
                        case NORTH:
                        case SOUTH: {
                            dz = (float)(pos.func_177952_p() - screen.maxZ - screen.minZ + pos.func_177952_p());
                            dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case EAST:
                        case WEST: {
                            dz = (float)(pos.func_177952_p() - screen.maxZ - screen.minZ + pos.func_177952_p());
                            dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                            displayWidth += screen.maxZ - screen.minZ;
                            displayHeight += screen.maxX - screen.minX;
                            break;
                        }
                    }
                    break;
                }
                case DOWN: {
                    switch (panel.getRotation()) {
                        case NORTH: {
                            dz = (float)(pos.func_177952_p() - screen.maxZ + screen.minZ - pos.func_177952_p());
                            dy = (float)(-pos.func_177958_n() + screen.maxX + screen.minX - pos.func_177958_n());
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case SOUTH: {
                            dz = (float)(pos.func_177952_p() - screen.maxZ - screen.minZ + pos.func_177952_p());
                            dy = (float)(-pos.func_177958_n() + screen.maxX + screen.minX - pos.func_177958_n());
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case EAST:
                        case WEST: {
                            dz = (float)(-(pos.func_177952_p() - screen.maxZ - screen.minZ + pos.func_177952_p()));
                            dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                            displayWidth += screen.maxZ - screen.minZ;
                            displayHeight += screen.maxX - screen.minX;
                            break;
                        }
                    }
                    break;
                }
                case NORTH: {
                    dz = (float)(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o());
                    dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                    displayWidth += screen.maxX - screen.minX;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case SOUTH: {
                    dz = (float)(-(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o()));
                    dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                    displayWidth += screen.maxX - screen.minX;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case WEST: {
                    dz = (float)(pos.func_177952_p() - screen.maxZ + pos.func_177952_p() - screen.minZ);
                    dy = (float)(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o());
                    displayWidth += screen.maxZ - screen.minZ;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case EAST: {
                    dz = (float)(pos.func_177952_p() - screen.maxZ + pos.func_177952_p() - screen.minZ);
                    dy = (float)(-(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o()));
                    displayWidth += screen.maxZ - screen.minZ;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
            }
        }
        GlStateManager.func_179109_b(0.5f - dy / 2.0f, 1.01f - dx / 2.0f, 0.5f - dz / 2.0f);
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        switch (panel.getFacing()) {
            case DOWN: {}
            case NORTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            }
            case WEST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
        }
        switch (panel.getRotation()) {
            case DOWN: {}
            case NORTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
        }
        if (panel.isTouchCard() || panel.hasBars()) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179140_f();
            panel.renderImage(this.field_147501_a.field_147553_e, displayWidth, displayHeight);
            GlStateManager.func_179145_e();
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        if (joinedData != null) {
            GlStateManager.func_179109_b(0.0f, 0.0f, 2.0E-4f);
            int colorHex = 0;
            if (panel.getColored()) {
                colorHex = panel.getColorText();
            }
            renderText(joinedData, displayWidth, displayHeight, colorHex, this.func_147498_b());
        }
    }
    
    public static void renderText(final List<PanelString> joinedData, final float displayWidth, final float displayHeight, final int colorHex, final FontRenderer fontRenderer) {
        int maxWidth = 1;
        for (final PanelString panelString : joinedData) {
            final String currentString = implodeArray(new String[] { panelString.textLeft, panelString.textCenter, panelString.textRight }, " ");
            maxWidth = Math.max(fontRenderer.func_78256_a(currentString), maxWidth);
        }
        maxWidth += 4;
        final int lineHeight = fontRenderer.field_78288_b + 2;
        final int requiredHeight = lineHeight * joinedData.size();
        final float scaleX = displayWidth / maxWidth;
        final float scaleY = displayHeight / requiredHeight;
        final float scale = Math.min(scaleX, scaleY);
        GlStateManager.func_179152_a(scale, -scale, scale);
        final int realHeight = (int)Math.floor(displayHeight / scale);
        final int realWidth = (int)Math.floor(displayWidth / scale);
        int offsetX;
        int offsetY;
        if (scaleX < scaleY) {
            offsetX = 2;
            offsetY = (realHeight - requiredHeight) / 2;
        }
        else {
            offsetX = (realWidth - maxWidth) / 2 + 2;
            offsetY = 0;
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179140_f();
        int row = 0;
        for (final PanelString panelString2 : joinedData) {
            if (panelString2.textLeft != null) {
                fontRenderer.func_78276_b(panelString2.textLeft, offsetX - realWidth / 2, offsetY - realHeight / 2 + row * lineHeight, (panelString2.colorLeft != 0) ? panelString2.colorLeft : colorHex);
            }
            if (panelString2.textCenter != null) {
                fontRenderer.func_78276_b(panelString2.textCenter, -fontRenderer.func_78256_a(panelString2.textCenter) / 2, offsetY - realHeight / 2 + row * lineHeight, (panelString2.colorCenter != 0) ? panelString2.colorCenter : colorHex);
            }
            if (panelString2.textRight != null) {
                fontRenderer.func_78276_b(panelString2.textRight, realWidth / 2 - fontRenderer.func_78256_a(panelString2.textRight), offsetY - realHeight / 2 + row * lineHeight, (panelString2.colorRight != 0) ? panelString2.colorRight : colorHex);
            }
            ++row;
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/blocks/info_panel/panel_all.png");
        SCREEN = new ResourceLocation("energycontrol:textures/blocks/info_panel/panel_screen.png");
    }
}
