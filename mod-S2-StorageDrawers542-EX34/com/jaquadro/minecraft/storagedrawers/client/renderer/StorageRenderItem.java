// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.renderer;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.jaquadro.minecraft.storagedrawers.inventory.ItemStackHelper;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.block.model.ModelManager;
import net.minecraft.client.renderer.texture.TextureManager;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderItem;

@SideOnly(Side.CLIENT)
public class StorageRenderItem extends RenderItem
{
    private RenderItem parent;
    @Nonnull
    public ItemStack overrideStack;
    
    public StorageRenderItem(final TextureManager texManager, final ModelManager modelManager, final ItemColors colors) {
        super(texManager, modelManager, colors);
        this.parent = Minecraft.func_71410_x().func_175599_af();
        this.overrideStack = ItemStack.field_190927_a;
    }
    
    public ItemModelMesher func_175037_a() {
        return this.parent.func_175037_a();
    }
    
    public void func_180454_a(@Nonnull final ItemStack stack, final IBakedModel model) {
        this.parent.func_180454_a(stack, model);
    }
    
    public boolean func_175050_a(@Nonnull final ItemStack stack) {
        return this.parent.func_175050_a(stack);
    }
    
    public void func_181564_a(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        this.parent.func_181564_a(stack, transformType);
    }
    
    public void func_184392_a(@Nonnull final ItemStack stack, final EntityLivingBase entity, final ItemCameraTransforms.TransformType transform, final boolean flag) {
        this.parent.func_184392_a(stack, entity, transform, flag);
    }
    
    public IBakedModel func_184393_a(@Nonnull final ItemStack stack, final World world, final EntityLivingBase entity) {
        return this.parent.func_184393_a(stack, world, entity);
    }
    
    public void func_175042_a(@Nonnull final ItemStack stack, final int x, final int y) {
        this.parent.func_175042_a(stack, x, y);
    }
    
    public void func_180450_b(@Nonnull final ItemStack stack, final int xPosition, final int yPosition) {
        this.parent.func_180450_b(stack, xPosition, yPosition);
    }
    
    public void func_175030_a(final FontRenderer fr, @Nonnull final ItemStack stack, final int xPosition, final int yPosition) {
        this.parent.func_175030_a(fr, stack, xPosition, yPosition);
    }
    
    public void func_180453_a(final FontRenderer font, @Nonnull ItemStack item, final int x, final int y, String text) {
        if (item != this.overrideStack) {
            super.func_180453_a(font, item, x, y, text);
            return;
        }
        item = ItemStackHelper.decodeItemStack(item);
        if (!item.func_190926_b()) {
            float scale = 0.5f;
            float xoff = 0.0f;
            if (font.func_82883_a()) {
                scale = 1.0f;
                xoff = 1.0f;
            }
            int stackSize = item.func_190916_E();
            if (ItemStackHelper.isStackEncoded(item)) {
                stackSize = 0;
            }
            if (stackSize >= 0 || text != null) {
                if (stackSize >= 100000000 || (stackSize >= 1000000 && font.func_82883_a())) {
                    text = ((text == null) ? String.format("%.0fM", stackSize / 1000000.0f) : text);
                }
                else if (stackSize >= 1000000) {
                    text = ((text == null) ? String.format("%.1fM", stackSize / 1000000.0f) : text);
                }
                else if (stackSize >= 100000 || (stackSize >= 10000 && font.func_82883_a())) {
                    text = ((text == null) ? String.format("%.0fK", stackSize / 1000.0f) : text);
                }
                else if (stackSize >= 10000) {
                    text = ((text == null) ? String.format("%.1fK", stackSize / 1000.0f) : text);
                }
                else {
                    text = ((text == null) ? String.valueOf(stackSize) : text);
                }
                final int textX = (int)((x + 16 + xoff - font.func_78256_a(text) * scale) / scale) - 1;
                final int textY = (int)((y + 16 - 7.0f * scale) / scale) - 1;
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                GlStateManager.func_179084_k();
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(scale, scale, scale);
                if (stackSize > 0) {
                    font.func_175063_a(text, (float)textX, (float)textY, 16777215);
                }
                else {
                    font.func_175063_a(text, (float)textX, (float)textY, 16736352);
                }
                GlStateManager.func_179121_F();
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
            }
            if (item.func_77973_b().showDurabilityBar(item)) {
                final double health = item.func_77973_b().getDurabilityForDisplay(item);
                final int j1 = (int)Math.round(13.0 - health * 13.0);
                final int k = (int)Math.round(255.0 - health * 255.0);
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                GlStateManager.func_179090_x();
                GlStateManager.func_179118_c();
                GlStateManager.func_179084_k();
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder worldrenderer = tessellator.func_178180_c();
                final int l = 255 - k << 16 | k << 8;
                final int i1 = (255 - k) / 4 << 16 | 0x3F00;
                this.renderQuad(worldrenderer, x + 2, y + 13, 13, 2, 0, 0, 0, 255);
                this.renderQuad(worldrenderer, x + 2, y + 13, 12, 1, (255 - k) / 4, 64, 0, 255);
                this.renderQuad(worldrenderer, x + 2, y + 13, j1, 1, 255 - k, k, 0, 255);
                GlStateManager.func_179141_d();
                GlStateManager.func_179098_w();
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
            }
        }
    }
    
    private void renderQuad(final BufferBuilder tessellator, final int x, final int y, final int w, final int h, final int r, final int g, final int b, final int a) {
        tessellator.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        tessellator.func_181662_b((double)(x + 0), (double)(y + 0), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + 0), (double)(y + h), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + w), (double)(y + 0), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
}
