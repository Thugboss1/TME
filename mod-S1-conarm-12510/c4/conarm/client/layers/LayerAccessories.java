// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.layers;

import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import c4.conarm.lib.modifiers.IAccessoryRender;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorHelper;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.model.ModelBase;

public class LayerAccessories<T extends ModelBase> implements LayerRenderer<EntityLivingBase>
{
    private final RenderLivingBase<?> renderer;
    
    public LayerAccessories(final RenderLivingBase<?> renderIn) {
        this.renderer = renderIn;
    }
    
    public void func_177141_a(@Nonnull final EntityLivingBase entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.renderAccessoryLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale, EntityEquipmentSlot.CHEST);
        this.renderAccessoryLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale, EntityEquipmentSlot.LEGS);
        this.renderAccessoryLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale, EntityEquipmentSlot.FEET);
        this.renderAccessoryLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale, EntityEquipmentSlot.HEAD);
    }
    
    protected void renderAccessoryLayer(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale, final EntityEquipmentSlot slotIn) {
        final ItemStack itemstack = entityLivingBaseIn.func_184582_a(slotIn);
        if (itemstack.func_77973_b() instanceof ArmorCore && !ToolHelper.isBroken(itemstack) && !ArmorHelper.disableRender(itemstack, entityLivingBaseIn)) {
            final ArmorCore armorCore = (ArmorCore)itemstack.func_77973_b();
            final NBTTagList list = TagUtil.getBaseModifiersTagList(itemstack);
            final IModifier modifier = TinkerRegistry.getModifier(list.func_150307_f(list.func_74745_c() - 1));
            if (armorCore.func_185083_B_() == slotIn && modifier != null && modifier instanceof IAccessoryRender) {
                GlStateManager.func_179094_E();
                ((IAccessoryRender)modifier).onAccessoryRender(entityLivingBaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
