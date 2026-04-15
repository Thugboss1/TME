// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.util.LangUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityBin;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderBin extends TileEntitySpecialRenderer<TileEntityBin>
{
    private final RenderItem renderItem;
    
    public RenderBin() {
        this.renderItem = Minecraft.func_71410_x().func_175599_af();
    }
    
    public void render(final TileEntityBin tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        final Coord4D obj = Coord4D.get(tileEntity).offset(tileEntity.facing);
        if (!obj.getBlockState((IBlockAccess)tileEntity.func_145831_w()).isSideSolid((IBlockAccess)tileEntity.func_145831_w(), obj.getPos(), tileEntity.facing.func_176734_d())) {
            this.render(tileEntity.facing, tileEntity.itemType, tileEntity.clientAmount, true, x, y, z);
        }
    }
    
    public void render(final EnumFacing facing, final ItemStack itemType, final int clientAmount, final boolean text, final double x, final double y, final double z) {
        if (!itemType.func_190926_b()) {
            String amount = Integer.toString(clientAmount);
            if (clientAmount == Integer.MAX_VALUE) {
                amount = LangUtils.localize("gui.infinite");
            }
            this.func_190053_a(true);
            GlStateManager.func_179094_E();
            switch (facing) {
                case NORTH: {
                    GlStateManager.func_179109_b((float)x + 0.73f, (float)y + 0.83f, (float)z - 1.0E-4f);
                    break;
                }
                case SOUTH: {
                    GlStateManager.func_179109_b((float)x + 0.27f, (float)y + 0.83f, (float)z + 1.0001f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case WEST: {
                    GlStateManager.func_179109_b((float)x - 1.0E-4f, (float)y + 0.83f, (float)z + 0.27f);
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case EAST: {
                    GlStateManager.func_179109_b((float)x + 1.0001f, (float)y + 0.83f, (float)z + 0.73f);
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
            }
            final float scale = 0.03125f;
            final float scaler = 0.9f;
            GlStateManager.func_179152_a(scale * scaler, scale * scaler, -1.0E-4f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            this.renderItem.func_180450_b(itemType, 0, 0);
            GlStateManager.func_179121_F();
            if (text) {
                this.renderText(amount, facing, 0.02f, x, y - 0.3725000023841858, z);
            }
            this.func_190053_a(false);
        }
    }
    
    private void renderText(final String text, final EnumFacing side, final float maxScale, final double x, final double y, final double z) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179136_a(-10.0f, -10.0f);
        GlStateManager.func_179088_q();
        final float displayWidth = 1.0f;
        final float displayHeight = 1.0f;
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        switch (side) {
            case SOUTH: {
                GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(0.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case NORTH: {
                GlStateManager.func_179109_b(1.0f, 1.0f, 1.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179109_b(0.0f, 1.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179109_b(1.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179109_b(displayWidth / 2.0f, 1.0f, displayHeight / 2.0f);
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        final FontRenderer fontRenderer = this.func_147498_b();
        final int requiredWidth = Math.max(fontRenderer.func_78256_a(text), 1);
        final int requiredHeight = fontRenderer.field_78288_b + 2;
        final float scaler = 0.4f;
        final float scaleX = displayWidth / requiredWidth;
        float scale = scaleX * scaler;
        if (maxScale > 0.0f) {
            scale = Math.min(scale, maxScale);
        }
        GlStateManager.func_179152_a(scale, -scale, scale);
        GlStateManager.func_179132_a(false);
        final int realHeight = (int)Math.floor(displayHeight / scale);
        final int realWidth = (int)Math.floor(displayWidth / scale);
        final int offsetX = (realWidth - requiredWidth) / 2;
        final int offsetY = (realHeight - requiredHeight) / 2;
        GlStateManager.func_179140_f();
        fontRenderer.func_78276_b("§f" + text, offsetX - realWidth / 2, 1 + offsetY - realHeight / 2, 1);
        GlStateManager.func_179145_e();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179113_r();
        GlStateManager.func_179121_F();
    }
}
