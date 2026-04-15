// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.armor.jetpack;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

@SideOnly(Side.CLIENT)
public class LayerJetpackOverride extends LayerBipedArmor
{
    private final RenderLivingBase<?> renderer;
    
    public LayerJetpackOverride(final RenderLivingBase<?> renderer) {
        super((RenderLivingBase)null);
        this.renderer = renderer;
    }
    
    public void func_177141_a(final EntityLivingBase entity, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final ModelBiped model = this.getArmorModelHook(entity, JetpackHandler.jetpack, EntityEquipmentSlot.CHEST, (ModelBiped)this.func_188360_a(EntityEquipmentSlot.CHEST));
        model.func_178686_a(this.renderer.func_177087_b());
        model.func_78086_a(entity, limbSwing, limbSwingAmount, partialTicks);
        this.func_188359_a(model, EntityEquipmentSlot.CHEST);
        this.renderer.func_110776_a(this.getArmorResource((Entity)entity, JetpackHandler.jetpack, EntityEquipmentSlot.CHEST, (String)null));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        model.func_78088_a((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
}
