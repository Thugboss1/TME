// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.common.entity.EntityCorporeaSpark;

public class RenderCorporeaSpark extends RenderSparkBase<EntityCorporeaSpark>
{
    public RenderCorporeaSpark(final RenderManager manager) {
        super(manager);
    }
    
    public TextureAtlasSprite getBaseIcon(final EntityCorporeaSpark entity) {
        return entity.isMaster() ? MiscellaneousIcons.INSTANCE.corporeaWorldIconMaster : MiscellaneousIcons.INSTANCE.corporeaWorldIcon;
    }
    
    public void colorSpinningIcon(final EntityCorporeaSpark entity, final float a) {
        final int hex = entity.getNetwork().func_193350_e();
        final int r = (hex & 0xFF0000) >> 16;
        final int g = (hex & 0xFF00) >> 8;
        final int b = hex & 0xFF;
        GlStateManager.func_179131_c(r / 255.0f, g / 255.0f, b / 255.0f, a);
    }
    
    public TextureAtlasSprite getSpinningIcon(final EntityCorporeaSpark entity) {
        return MiscellaneousIcons.INSTANCE.corporeaIconStar;
    }
    
    public void renderCallback(final EntityCorporeaSpark entity, final float pticks) {
        final int time = entity.getItemDisplayTicks();
        if (time == 0) {
            return;
        }
        final float absTime = Math.abs(time) - pticks;
        final ItemStack stack = entity.getDisplayedItem();
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        final float scalef = 0.16666667f;
        GlStateManager.func_179152_a(scalef, scalef, scalef);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, absTime / 10.0f);
        GlStateManager.func_179109_b(0.0f, 0.0f, -2.0f + ((time < 0) ? (-absTime) : absTime) / 6.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final TextureAtlasSprite icon = Minecraft.func_71410_x().func_175599_af().func_184393_a(stack, entity.field_70170_p, (EntityLivingBase)null).func_177554_e();
        if (icon != null) {
            final float minU = icon.func_94209_e();
            final float maxU = icon.func_94212_f();
            final float minV = icon.func_94206_g();
            final float maxV = icon.func_94210_h();
            final int pieces = 8;
            final float stepU = (maxU - minU) / pieces;
            final float stepV = (maxV - minV) / pieces;
            final float gap = 1.0f + ((time > 0) ? (10.0f - absTime) : absTime) * 0.2f;
            final int shift = pieces / 2;
            final float scale = 1.0f / pieces * 3.0f;
            GlStateManager.func_179152_a(scale, scale, 1.0f);
            for (int i = -shift; i < shift; ++i) {
                GlStateManager.func_179109_b(gap * i, 0.0f, 0.0f);
                for (int j = -shift; j < shift; ++j) {
                    GlStateManager.func_179109_b(0.0f, gap * j, 0.0f);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), minU + stepU * (i + shift), minV + stepV * (j + shift + 1), minU + stepU * (i + shift + 1), minV + stepV * (j + shift), icon.func_94211_a() / pieces, icon.func_94216_b() / pieces, 0.125f);
                    GlStateManager.func_179109_b(0.0f, -gap * j, 0.0f);
                }
                GlStateManager.func_179109_b(-gap * i, 0.0f, 0.0f);
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
}
