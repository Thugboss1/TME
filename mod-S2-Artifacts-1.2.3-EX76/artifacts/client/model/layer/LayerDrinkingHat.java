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

public class LayerDrinkingHat extends LayerBauble
{
    public static final ResourceLocation TEXTURES;
    public static final ResourceLocation SPECIAL_TEXTURES;
    protected ModelRenderer hat;
    protected ModelRenderer canLeft;
    protected ModelRenderer canRight;
    protected ModelRenderer strawLeft;
    protected ModelRenderer strawRight;
    protected ModelRenderer strawMiddle;
    protected ModelRenderer hatShade;
    
    public LayerDrinkingHat(final RenderPlayer renderPlayer) {
        super(renderPlayer);
        this.hat = new ModelRenderer((ModelBase)this.model, 26, 41);
        this.hatShade = new ModelRenderer((ModelBase)this.model, 0, 52);
        this.canLeft = new ModelRenderer((ModelBase)this.model, 0, 41);
        this.canRight = new ModelRenderer((ModelBase)this.model, 12, 41);
        this.strawLeft = new ModelRenderer((ModelBase)this.model, 0, 32);
        this.strawRight = new ModelRenderer((ModelBase)this.model, 17, 32);
        this.strawMiddle = new ModelRenderer((ModelBase)this.model, 0, 50);
        this.hat.func_78790_a(-4.0f, -8.0f, -4.0f, 8, 8, 8, 1.0f);
        this.hatShade.func_78790_a(-4.0f, -6.0f, -8.0f, 8, 1, 4, 0.0f);
        this.canLeft.func_78789_a(4.0f, -11.0f, -1.0f, 3, 6, 3);
        this.canRight.func_78789_a(-7.0f, -11.0f, -1.0f, 3, 6, 3);
        this.strawLeft.func_78789_a(5.0f, -4.0f, -3.0f, 1, 1, 8);
        this.strawRight.func_78789_a(-6.0f, -4.0f, -3.0f, 1, 1, 8);
        this.strawMiddle.func_78789_a(-6.0f, -1.0f, -5.0f, 12, 1, 1);
        this.strawLeft.field_78795_f = 0.7853f;
        this.strawRight.field_78795_f = 0.7853f;
        this.model.field_78116_c.func_78792_a(this.hat);
        this.model.field_78116_c.func_78792_a(this.strawRight);
        this.model.field_78116_c.func_78792_a(this.canLeft);
        this.model.field_78116_c.func_78792_a(this.canRight);
        this.model.field_78116_c.func_78792_a(this.strawLeft);
        this.model.field_78116_c.func_78792_a(this.strawMiddle);
        this.model.field_78116_c.func_78792_a(this.hatShade);
        this.model.field_78116_c.field_78806_j = true;
    }
    
    @Override
    protected void renderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (BaublesApi.isBaubleEquipped(player, (Item)ModItems.DRINKING_HAT) == -1) {
            return;
        }
        if (player.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        if (player.func_70005_c_().equals("wouterke")) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(LayerDrinkingHat.SPECIAL_TEXTURES);
            this.hatShade.field_78806_j = player.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b();
        }
        else {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(LayerDrinkingHat.TEXTURES);
            this.hatShade.field_78806_j = false;
        }
        this.hat.field_78806_j = player.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b();
        this.model.field_78116_c.func_78785_a(scale);
    }
    
    static {
        TEXTURES = new ResourceLocation("artifacts", "textures/entity/layer/drinking_hat.png");
        SPECIAL_TEXTURES = new ResourceLocation("artifacts", "textures/entity/layer/drinking_hat_special.png");
    }
}
