// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render;

import net.minecraft.item.ItemStack;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.client.model.ModelElytra;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerBloodElytra implements LayerRenderer<AbstractClientPlayer>
{
    private static final ResourceLocation TEXTURE_BLOOD_ELYTRA;
    private final RenderPlayer renderPlayer;
    private final ModelElytra modelElytra;
    
    public LayerBloodElytra(final RenderPlayer renderPlayer) {
        this.modelElytra = new ModelElytra();
        this.renderPlayer = renderPlayer;
    }
    
    public void doRenderLayer(final AbstractClientPlayer clientPlayer, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (LivingArmour.hasFullSet((EntityPlayer)clientPlayer)) {
            final ItemStack chestStack = clientPlayer.func_184582_a(EntityEquipmentSlot.CHEST);
            if (ItemLivingArmour.hasUpgrade("bloodmagic.upgrade.elytra", chestStack)) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179147_l();
                this.renderPlayer.func_110776_a(LayerBloodElytra.TEXTURE_BLOOD_ELYTRA);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 0.125f);
                this.modelElytra.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)clientPlayer);
                this.modelElytra.func_78088_a((Entity)clientPlayer, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
                if (chestStack.func_77948_v()) {
                    LayerArmorBase.func_188364_a((RenderLivingBase)this.renderPlayer, (EntityLivingBase)clientPlayer, (ModelBase)this.modelElytra, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                }
                GlStateManager.func_179121_F();
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        TEXTURE_BLOOD_ELYTRA = new ResourceLocation("bloodmagic", "textures/entities/bloodElytra.png");
    }
}
