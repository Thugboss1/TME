// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.block.tile.TileGaiaHead;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import vazkii.botania.client.render.tile.RenderTileGaiaHead;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.item.ModItems;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerGaiaHead implements LayerRenderer<EntityPlayer>
{
    private final ModelRenderer modelRenderer;
    
    public LayerGaiaHead(final ModelRenderer modelRenderer) {
        this.modelRenderer = modelRenderer;
    }
    
    public void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final ItemStack itemstack = player.func_184582_a(EntityEquipmentSlot.HEAD);
        if (!itemstack.func_190926_b() && itemstack.func_77973_b() == ModItems.gaiaHead) {
            GlStateManager.func_179094_E();
            if (player.func_70093_af()) {
                GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            }
            this.modelRenderer.func_78794_c(0.0625f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final float f2 = 1.1875f;
            GlStateManager.func_179152_a(f2, -f2, -f2);
            ShaderHelper.useShader(ShaderHelper.doppleganger, RenderDoppleganger.defaultCallback);
            ((RenderTileGaiaHead)TileEntityRendererDispatcher.field_147556_a.func_147546_a((Class)TileGaiaHead.class)).func_188190_a(-0.5f, 0.0f, -0.5f, EnumFacing.UP, 180.0f, itemstack.func_77960_j(), null, -1, limbSwing);
            ShaderHelper.releaseShader();
            GlStateManager.func_179121_F();
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
