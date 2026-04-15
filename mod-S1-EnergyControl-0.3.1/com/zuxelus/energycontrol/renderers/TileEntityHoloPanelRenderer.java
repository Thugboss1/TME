// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.tileentities.Screen;
import com.zuxelus.energycontrol.api.IHasBars;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import com.zuxelus.energycontrol.ClientTickHandler;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityHoloPanelRenderer extends TileEntitySpecialRenderer<TileEntityHoloPanel>
{
    public void render(final TileEntityHoloPanel te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (partialTicks != -1.0f) {
            ClientTickHandler.holo_panels.add(te);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        switch (te.getFacing()) {
            case NORTH: {
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.5f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -0.5f, -1.0f);
                break;
            }
            case DOWN: {
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(0.0f, -1.5f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-1.0f, -0.5f, 0.0f);
                break;
            }
        }
        if (te.getPowered()) {
            final List<PanelString> joinedData = te.getPanelStringList(false, te.getShowLabels());
            this.drawText(te, partialTicks, joinedData);
        }
        GlStateManager.func_179121_F();
    }
    
    private void drawText(final TileEntityHoloPanel panel, final float partialTicks, final List<PanelString> joinedData) {
        final Screen screen = panel.getScreen();
        final BlockPos pos = panel.func_174877_v();
        final int power = panel.getPower();
        float displayWidth = 0.875f;
        final float displayHeight = power - 0.125f;
        final float dx = 0.0f;
        float dy = 0.0f;
        float dz = 0.0f;
        if (screen != null) {
            switch (panel.getFacing()) {
                case NORTH: {
                    dz = (float)(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o());
                    dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                    dz = dz - power + 1.0f;
                    displayWidth += screen.maxX - screen.minX;
                    break;
                }
                case SOUTH: {
                    dz = (float)(-(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o()));
                    dy = (float)(pos.func_177958_n() - screen.maxX - screen.minX + pos.func_177958_n());
                    dz = dz + power - 1.0f;
                    displayWidth += screen.maxX - screen.minX;
                    break;
                }
                case WEST: {
                    dz = (float)(pos.func_177952_p() - screen.maxZ + pos.func_177952_p() - screen.minZ);
                    dy = (float)(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o());
                    dy = dy - power + 1.0f;
                    displayWidth += screen.maxZ - screen.minZ;
                    break;
                }
                case EAST: {
                    dz = (float)(pos.func_177952_p() - screen.maxZ + pos.func_177952_p() - screen.minZ);
                    dy = (float)(-(pos.func_177956_o() - screen.maxY - screen.minY + pos.func_177956_o()));
                    dy = dy + power - 1.0f;
                    displayWidth += screen.maxZ - screen.minZ;
                    break;
                }
            }
        }
        GlStateManager.func_179109_b(0.5f - dy / 2.0f, 1.01f - dx / 2.0f, 0.5f - dz / 2.0f);
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        switch (panel.getFacing()) {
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
        final float imageWidth = 0.475f + (displayWidth - 0.875f) / 2.0f;
        final float imageHeight = 0.5f + (power - 1) / 2.0f;
        if (partialTicks == -1.0f) {
            IHasBars.drawTransparentRect(imageWidth, imageHeight, -imageWidth, -imageHeight, -9.999999747378752E-5, 1084939741);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            IHasBars.drawTransparentRect(imageWidth, imageHeight, -imageWidth, -imageHeight, -9.999999747378752E-5, 1084939741);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (joinedData != null) {
            GlStateManager.func_179109_b(0.0f, 0.0f, 2.0E-4f * (power + 1) / 2.0f);
            int colorHex = 0;
            if (panel.getColored()) {
                colorHex = panel.getColorText();
            }
            TileEntityInfoPanelRenderer.renderText(joinedData, displayWidth, displayHeight, colorHex, this.func_147498_b());
        }
    }
}
