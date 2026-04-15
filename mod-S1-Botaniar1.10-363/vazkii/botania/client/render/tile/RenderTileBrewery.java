// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import vazkii.botania.client.model.ModelBrewery;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileBrewery;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileBrewery extends TileEntitySpecialRenderer<TileBrewery>
{
    private static final ResourceLocation texture;
    final ModelBrewery model;
    public TileBrewery brewery;
    
    public RenderTileBrewery() {
        this.model = new ModelBrewery();
    }
    
    public void render(@Nullable final TileBrewery brewery, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        this.brewery = brewery;
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTileBrewery.texture);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.5f, -1.5f, -0.5f);
        final double time = ClientTickHandler.ticksInGame + f;
        this.model.render(this, time);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    public void renderItemStack(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            final Minecraft mc = Minecraft.func_71410_x();
            GlStateManager.func_179094_E();
            mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final float s = 0.25f;
            GlStateManager.func_179152_a(s, s, s);
            mc.func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179152_a(1.0f / s, 1.0f / s, 1.0f / s);
            GlStateManager.func_179121_F();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTileBrewery.texture);
        }
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/brewery.png");
    }
}
