// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import net.minecraft.client.renderer.texture.ITextureObject;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBanner;
import blusunrize.immersiveengineering.common.blocks.cloth.TileEntityShaderBanner;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderShaderBanner extends TileEntitySpecialRenderer<TileEntityShaderBanner>
{
    private final ModelBanner bannerModel;
    private static final ResourceLocation BASE_TEXTURE;
    private static final HashMap<String, ResourceLocation> CACHE;
    
    public TileRenderShaderBanner() {
        this.bannerModel = new ModelBanner();
    }
    
    public void render(final TileEntityShaderBanner te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final boolean flag = te.func_145831_w() != null;
        final int orientation = flag ? te.orientation : 0;
        final long time = flag ? te.func_145831_w().func_82737_E() : 0L;
        GlStateManager.func_179094_E();
        final float f = 0.6666667f;
        if (!te.wall) {
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 0.5f, (float)z + 0.5f);
            final float f2 = orientation * 360 / 16.0f;
            GlStateManager.func_179114_b(-f2, 0.0f, 1.0f, 0.0f);
            this.bannerModel.field_178688_b.field_78806_j = true;
        }
        else {
            final float rotation = (orientation == 2) ? 180.0f : ((orientation == 3) ? 0.0f : ((orientation == 4) ? 90.0f : -90.0f));
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y - 0.16666667f, (float)z + 0.5f);
            GlStateManager.func_179114_b(-rotation, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.3125f, -0.4375f);
            this.bannerModel.field_178688_b.field_78806_j = false;
        }
        final BlockPos blockpos = te.func_174877_v();
        final float f3 = blockpos.func_177958_n() * 7 + blockpos.func_177956_o() * 9 + blockpos.func_177952_p() * 13 + (float)time + partialTicks;
        this.bannerModel.field_178690_a.field_78795_f = (-0.0125f + 0.01f * MathHelper.func_76134_b(f3 * 3.1415927f * 0.02f)) * 3.1415927f;
        GlStateManager.func_179091_B();
        final ResourceLocation resourcelocation = this.getBannerResourceLocation(te);
        if (resourcelocation != null) {
            this.func_147499_a(resourcelocation);
            GlStateManager.func_179094_E();
            GlStateManager.func_179141_d();
            GlStateManager.func_179147_l();
            GlStateManager.func_179152_a(0.6666667f, -0.6666667f, -0.6666667f);
            this.bannerModel.func_178687_a();
            GlStateManager.func_179084_k();
            GlStateManager.func_179118_c();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    private ResourceLocation getBannerResourceLocation(final TileEntityShaderBanner bannerObj) {
        String name = null;
        ShaderCase sCase = null;
        final ItemStack shader = bannerObj.shader.getShaderItem();
        if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
            final IShaderItem iShaderItem = (IShaderItem)shader.func_77973_b();
            name = iShaderItem.getShaderName(shader);
            if (TileRenderShaderBanner.CACHE.containsKey(name)) {
                return TileRenderShaderBanner.CACHE.get(name);
            }
            sCase = iShaderItem.getShaderCase(shader, null, bannerObj.shader.getShaderType());
        }
        if (sCase != null) {
            final ShaderCase.ShaderLayer[] layers = sCase.getLayers();
            final ResourceLocation textureLocation = new ResourceLocation("immersiveengineering", "bannershader/" + name);
            ClientUtils.mc().func_110434_K().func_110579_a(textureLocation, (ITextureObject)new IEShaderLayerCompositeTexture(TileRenderShaderBanner.BASE_TEXTURE, layers));
            TileRenderShaderBanner.CACHE.put(name, textureLocation);
            return textureLocation;
        }
        return null;
    }
    
    static {
        BASE_TEXTURE = new ResourceLocation("textures/entity/banner_base.png");
        CACHE = new HashMap<String, ResourceLocation>();
    }
}
