// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model.layer;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;

public class LayerSnorkel extends LayerBauble
{
    public static final ResourceLocation TEXTURES;
    protected ModelRenderer snorkelMouthPiece;
    protected ModelRenderer snorkelTubeThing;
    protected ModelRenderer snorkelGoggles;
    protected ModelRenderer snorkelGogglesOverlay;
    
    public LayerSnorkel(final RenderPlayer renderPlayer) {
        super(renderPlayer);
        this.snorkelMouthPiece = new ModelRenderer((ModelBase)this.model, 0, 46);
        this.snorkelGoggles = new ModelRenderer((ModelBase)this.model, 28, 32);
        this.snorkelGogglesOverlay = new ModelRenderer((ModelBase)this.model, 28, 48);
        this.snorkelTubeThing = new ModelRenderer((ModelBase)this.model, 0, 32);
        this.snorkelMouthPiece.func_78790_a(-2.0f, -1.5f, -6.0f, 8, 2, 2, 0.0f);
        this.snorkelGoggles.func_78790_a(-4.0f, -7.0f, -4.0f, 8, 8, 8, 1.0f);
        this.snorkelGogglesOverlay.func_78790_a(-4.0f, -7.0f, -4.0f, 8, 8, 8, 1.0f);
        this.snorkelTubeThing.func_78790_a(4.0f, -5.0f, -3.0f, 2, 2, 12, 0.0f);
        this.snorkelTubeThing.field_78795_f = 0.7853f;
        this.model.field_78116_c.func_78792_a(this.snorkelMouthPiece);
        this.model.field_78116_c.func_78792_a(this.snorkelTubeThing);
        this.model.field_78116_c.func_78792_a(this.snorkelGoggles);
        this.model.field_78116_c.func_78792_a(this.snorkelGogglesOverlay);
        this.model.field_78116_c.field_78806_j = true;
        this.snorkelMouthPiece.field_78806_j = false;
        this.snorkelTubeThing.field_78806_j = false;
        this.snorkelGoggles.field_78806_j = false;
        this.snorkelGogglesOverlay.field_78806_j = false;
    }
    
    @Override
    protected void renderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (BaublesApi.isBaubleEquipped(player, (Item)ModItems.SNORKEL) == -1) {
            return;
        }
        if (player.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(LayerSnorkel.TEXTURES);
        this.snorkelMouthPiece.field_78806_j = true;
        this.snorkelTubeThing.field_78806_j = true;
        this.model.field_78116_c.func_78785_a(scale);
        this.snorkelMouthPiece.field_78806_j = false;
        this.snorkelTubeThing.field_78806_j = false;
        if (player.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b()) {
            this.snorkelGoggles.field_78806_j = true;
            this.model.field_78116_c.func_78785_a(scale);
            this.snorkelGoggles.field_78806_j = false;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.3f);
            this.snorkelGogglesOverlay.field_78806_j = true;
            this.model.field_78116_c.func_78785_a(scale);
            this.snorkelGogglesOverlay.field_78806_j = false;
            GlStateManager.func_179084_k();
        }
    }
    
    static {
        TEXTURES = new ResourceLocation("artifacts", "textures/entity/layer/snorkel.png");
    }
}
