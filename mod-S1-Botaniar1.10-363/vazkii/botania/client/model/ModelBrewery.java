// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.render.tile.RenderTileBrewery;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBrewery extends ModelBase
{
    final ModelRenderer top;
    final ModelRenderer pole;
    final ModelRenderer bottom;
    final ModelRenderer plate;
    
    public ModelBrewery() {
        this.field_78090_t = 32;
        this.field_78089_u = 16;
        (this.top = new ModelRenderer((ModelBase)this, 8, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.top.func_78790_a(-2.0f, -7.0f, -2.0f, 4, 1, 4, 0.0f);
        (this.pole = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.pole.func_78790_a(-1.0f, -6.0f, -1.0f, 2, 10, 2, 0.0f);
        (this.bottom = new ModelRenderer((ModelBase)this, 8, 5)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.bottom.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 1, 4, 0.0f);
        (this.plate = new ModelRenderer((ModelBase)this, 8, 5)).func_78793_a(0.0f, 17.0f, 0.0f);
        this.plate.func_78790_a(5.0f, 0.0f, -2.0f, 4, 1, 4, 0.0f);
    }
    
    public void render(final RenderTileBrewery render, final double time) {
        final float f = 0.0625f;
        final float offset = (float)Math.sin(time / 40.0) * 0.1f + 0.05f;
        final boolean hasTile = render.brewery != null;
        final int plates = hasTile ? (render.brewery.getSizeInventory() - 1) : 7;
        float deg = (float)time / 16.0f;
        final float polerot = -deg * 25.0f;
        GlStateManager.func_179109_b(0.0f, offset, 0.0f);
        GlStateManager.func_179114_b(polerot, 0.0f, 1.0f, 0.0f);
        if (hasTile && !render.brewery.getItemHandler().getStackInSlot(0).func_190926_b()) {
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, -0.45, 0.0);
            render.renderItemStack(render.brewery.getItemHandler().getStackInSlot(0));
            GlStateManager.func_179137_b(0.0, 0.45, 0.0);
            GlStateManager.func_179114_b(-180.0f, 1.0f, 0.0f, 0.0f);
        }
        this.pole.func_78785_a(f);
        this.top.func_78785_a(f);
        this.bottom.func_78785_a(f);
        GlStateManager.func_179114_b(-polerot, 0.0f, 1.0f, 0.0f);
        final float degper = 6.2831855f / plates;
        for (int i = 0; i < plates; ++i) {
            this.plate.field_78796_g = deg;
            float offset2 = (float)Math.sin(time / 20.0 + i * 40.0f) * 0.2f - 0.2f;
            if (time == -1.0) {
                offset2 = 0.0f;
            }
            GlStateManager.func_179109_b(0.0f, offset2, 0.0f);
            if (hasTile && !render.brewery.getItemHandler().getStackInSlot(i + 1).func_190926_b()) {
                final float rot = this.plate.field_78796_g * 180.0f / 3.1415927f;
                final float transX = 0.3125f;
                final float transY = 1.06f;
                final float transZ = 0.1245f;
                GlStateManager.func_179114_b(rot, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(transX, transY, transZ);
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179137_b(0.125, 0.125, 0.0);
                render.renderItemStack(render.brewery.getItemHandler().getStackInSlot(i + 1));
                GlStateManager.func_179137_b(-0.125, -0.125, 0.0);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(-transX, -transY, -transZ);
                GlStateManager.func_179114_b(-rot, 0.0f, 1.0f, 0.0f);
            }
            this.plate.func_78785_a(f);
            GlStateManager.func_179109_b(0.0f, -offset2, 0.0f);
            deg += degper;
        }
        GlStateManager.func_179109_b(0.0f, -offset, 0.0f);
    }
}
