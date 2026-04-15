// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model.layer;

import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;

public class LayerShirt extends LayerBauble
{
    public final ResourceLocation TEXTURES;
    
    public LayerShirt(final RenderPlayer renderPlayer, final boolean smallArms) {
        super(renderPlayer, new ModelPlayer(0.2f, smallArms));
        this.TEXTURES = new ResourceLocation("artifacts", "textures/entity/layer/tiny_shirt_" + (smallArms ? "slim" : "normal") + ".png");
        this.model.func_178719_a(false);
        this.model.field_178724_i.field_78806_j = true;
        this.model.field_178723_h.field_78806_j = true;
        this.model.field_78115_e.field_78806_j = true;
    }
    
    @Override
    protected void renderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (BaublesApi.isBaubleEquipped(player, (Item)ModItems.TINY_SHIRT) != -1) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.TEXTURES);
            this.model.func_78088_a((Entity)player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }
    }
}
