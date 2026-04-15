// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import com.zuxelus.energycontrol.tileentities.Screen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TEAdvancedInfoPanelRenderer extends TileEntitySpecialRenderer<TileEntityAdvancedInfoPanel>
{
    private static final ResourceLocation TEXTURE;
    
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
    
    public void render(final TileEntityAdvancedInfoPanel te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeRenderer.rotateBlock(te.getFacing(), te.getRotation());
        final int color = te.getColored() ? te.getColorBackground() : -12171706;
        if (destroyStage > -1) {
            this.func_147499_a(TEAdvancedInfoPanelRenderer.field_178460_a[destroyStage]);
        }
        else {
            this.func_147499_a(TEAdvancedInfoPanelRenderer.TEXTURE);
        }
        final int textureId = te.findTexture();
        byte thickness = te.thickness;
        if (thickness < 1 || thickness > 16) {
            thickness = 16;
        }
        final int rotateHor = te.rotateHor / 7;
        final int rotateVert = te.rotateVert / 7;
        final RotationOffset offset = new RotationOffset(thickness * 2, rotateHor, rotateVert);
        final Screen screen = te.getScreen();
        if (screen != null) {
            final RotationOffset offsetScreen = offset.addOffset(screen, te.func_174877_v(), te.getFacing(), te.getRotation());
            if (thickness == 16 && rotateHor == 0 && rotateVert == 0) {
                if (destroyStage > -1) {
                    CubeRenderer.DESTROY.render(0.03125f);
                }
                else {
                    CubeRenderer.MODEL.render(0.03125f);
                    this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
                    TileEntityInfoPanelRenderer.drawFace(te.findTexture(), color, te.getPowered());
                }
            }
            else if (destroyStage > -1) {
                new CubeRenderer(0.0f, 0.0f, 0.0f, 32, 32, 32, 32.0f, 32.0f, 0, 0, offsetScreen, false).render(0.03125f);
            }
            else {
                CubeRenderer.getModel(offsetScreen).render(0.03125f);
                this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
                CubeRenderer.getFaceModel(offsetScreen, textureId).render(0.03125f, color);
            }
            CubeRenderer.rotateBlockText(te.getFacing(), te.getRotation());
            if (te.powered && destroyStage == -1) {
                final List<PanelString> joinedData = te.getPanelStringList(false, te.getShowLabels());
                if (joinedData != null) {
                    this.drawText(te, joinedData, thickness, offset);
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    private void drawText(final TileEntityAdvancedInfoPanel panel, final List<PanelString> joinedData, final byte thickness, final RotationOffset offset) {
        final Screen screen = panel.getScreen();
        final BlockPos pos = panel.func_174877_v();
        float displayWidth = 1.0f;
        float displayHeight = 1.0f;
        float dx = 0.0f;
        final float dy = 0.0f;
        float dz = 0.0f;
        if (screen != null) {
            switch (panel.getFacing()) {
                case UP: {
                    switch (panel.getRotation()) {
                        case NORTH: {
                            dx = (float)(pos.func_177958_n() - screen.maxX);
                            dz = (float)(screen.minZ - pos.func_177952_p());
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case SOUTH: {
                            dx = (float)(screen.minX - pos.func_177958_n());
                            dz = (float)(pos.func_177952_p() - screen.maxZ);
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case EAST: {
                            dx = (float)(pos.func_177958_n() - screen.maxX);
                            dz = (float)(pos.func_177952_p() - screen.maxZ);
                            displayWidth += screen.maxZ - screen.minZ;
                            displayHeight += screen.maxX - screen.minX;
                            break;
                        }
                        case WEST: {
                            dx = (float)(screen.minX - pos.func_177958_n());
                            dz = (float)(screen.minZ - pos.func_177952_p());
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
                            dx = (float)(screen.minX - pos.func_177958_n());
                            dz = (float)(screen.minZ - pos.func_177952_p());
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case SOUTH: {
                            dx = (float)(pos.func_177958_n() - screen.maxX);
                            dz = (float)(pos.func_177952_p() - screen.maxZ);
                            displayWidth += screen.maxX - screen.minX;
                            displayHeight += screen.maxZ - screen.minZ;
                            break;
                        }
                        case EAST: {
                            dx = (float)(pos.func_177958_n() - screen.maxX);
                            dz = (float)(screen.minZ - pos.func_177952_p());
                            displayWidth += screen.maxZ - screen.minZ;
                            displayHeight += screen.maxX - screen.minX;
                            break;
                        }
                        case WEST: {
                            dx = (float)(screen.minX - pos.func_177958_n());
                            dz = (float)(pos.func_177952_p() - screen.maxZ);
                            displayWidth += screen.maxZ - screen.minZ;
                            displayHeight += screen.maxX - screen.minX;
                            break;
                        }
                    }
                    break;
                }
                case NORTH: {
                    dx = (float)(pos.func_177958_n() - screen.maxX);
                    dz = (float)(screen.minY - pos.func_177956_o());
                    displayWidth += screen.maxX - screen.minX;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case SOUTH: {
                    dx = (float)(screen.minX - pos.func_177958_n());
                    dz = (float)(screen.minY - pos.func_177956_o());
                    displayWidth += screen.maxX - screen.minX;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case WEST: {
                    dz = (float)(screen.minZ - pos.func_177952_p());
                    dx = (float)(screen.minY - pos.func_177956_o());
                    displayWidth += screen.maxZ - screen.minZ;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
                case EAST: {
                    dz = (float)(pos.func_177952_p() - screen.maxZ);
                    dx = (float)(screen.minY - pos.func_177956_o());
                    displayWidth += screen.maxZ - screen.minZ;
                    displayHeight += screen.maxY - screen.minY;
                    break;
                }
            }
        }
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        switch (panel.getFacing()) {
            case NORTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dx - 1.0f, dz, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179109_b(dx, dz - 1.0f, 0.0f);
            }
            case WEST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dz, dx, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dz - 1.0f, dx - 1.0f, 0.0f);
                break;
            }
        }
        switch (panel.getRotation()) {
            case DOWN: {}
            case NORTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dx - 1.0f, dz, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179109_b(dx, dz - 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dz, dx, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(dz - 1.0f, dx - 1.0f, 0.0f);
                break;
            }
        }
        final double h = (offset.leftBottom - offset.rightBottom) / 32.0f;
        final double v = (offset.leftTop - offset.leftBottom) / 32.0f;
        final double b = Math.atan(h / displayWidth);
        final double a = Math.atan(Math.cos(b) * v / displayHeight);
        final int i = Integer.compare(0, offset.rotateVert);
        final int j = Integer.compare(0, offset.rotateHor);
        GlStateManager.func_179137_b((double)(displayWidth / 2.0f), (double)(displayHeight / 2.0f), 1.0 + (32.0 * h - offset.leftTop - offset.leftBottom) / 64.0);
        GlStateManager.func_179114_b((float)Math.toDegrees(b), 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b((float)Math.toDegrees(a), -1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f - (float)Math.toDegrees(Math.acos((h * h + v * v) / 2.0 / Math.sqrt(displayWidth * displayWidth + h * h) / Math.sqrt(displayHeight * displayHeight + v * v))), 0.0f, 0.0f, (float)(i * j));
        GlStateManager.func_179109_b(0.0f, 0.001f * i, 0.001f);
        displayHeight = (float)((displayHeight - 0.125f) / Math.cos(a));
        displayWidth = (float)((displayWidth - 0.125f) / Math.cos(b));
        final FontRenderer fontRenderer = this.func_147498_b();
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
        int colorHex = -1;
        if (panel.getColored()) {
            colorHex = panel.getColorText();
        }
        for (final PanelString panelString2 : joinedData) {
            if (panelString2.textLeft != null) {
                fontRenderer.func_78276_b(panelString2.textLeft, offsetX - realWidth / 2, 1 + offsetY - realHeight / 2 + row * lineHeight, (panelString2.colorLeft != 0) ? panelString2.colorLeft : colorHex);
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
        TEXTURE = new ResourceLocation("energycontrol:textures/blocks/info_panel/panel_advanced_all.png");
    }
}
