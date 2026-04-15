// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.armor;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumHandSide;
import net.minecraft.item.EnumAction;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;

public class CustomArmorHelper
{
    @SideOnly(Side.CLIENT)
    public static ModelBiped getCustomArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped model) {
        if (model != null) {
            model.field_78116_c.field_78806_j = (armorSlot == EntityEquipmentSlot.HEAD);
            model.field_178720_f.field_78806_j = (armorSlot == EntityEquipmentSlot.HEAD);
            model.field_78115_e.field_78806_j = (armorSlot == EntityEquipmentSlot.CHEST || armorSlot == EntityEquipmentSlot.LEGS);
            model.field_178723_h.field_78806_j = (armorSlot == EntityEquipmentSlot.CHEST);
            model.field_178724_i.field_78806_j = (armorSlot == EntityEquipmentSlot.CHEST);
            model.field_178721_j.field_78806_j = (armorSlot == EntityEquipmentSlot.LEGS);
            model.field_178722_k.field_78806_j = (armorSlot == EntityEquipmentSlot.LEGS);
            model.field_78117_n = entityLiving.func_70093_af();
            model.field_78093_q = entityLiving.func_184218_aH();
            model.field_78091_s = entityLiving.func_70631_g_();
            final ItemStack stackMain = entityLiving.func_184614_ca();
            ModelBiped.ArmPose armPoseMain = ModelBiped.ArmPose.EMPTY;
            if (stackMain != null && !stackMain.func_190926_b()) {
                armPoseMain = ModelBiped.ArmPose.ITEM;
                if (entityLiving.func_184605_cv() > 0) {
                    final EnumAction actionMain = stackMain.func_77975_n();
                    if (actionMain == EnumAction.BLOCK) {
                        armPoseMain = ModelBiped.ArmPose.BLOCK;
                    }
                    else if (actionMain == EnumAction.BOW) {
                        armPoseMain = ModelBiped.ArmPose.BOW_AND_ARROW;
                    }
                }
            }
            final ItemStack stackOff = entityLiving.func_184592_cb();
            ModelBiped.ArmPose armPoseOff = ModelBiped.ArmPose.EMPTY;
            if (stackOff != null && !stackOff.func_190926_b()) {
                armPoseOff = ModelBiped.ArmPose.ITEM;
                if (entityLiving.func_184605_cv() > 0) {
                    final EnumAction actionOff = stackOff.func_77975_n();
                    if (actionOff == EnumAction.BLOCK) {
                        armPoseOff = ModelBiped.ArmPose.BLOCK;
                    }
                }
            }
            model.field_187076_m = ((entityLiving.func_184591_cq() == EnumHandSide.RIGHT) ? armPoseMain : armPoseOff);
            model.field_187075_l = ((entityLiving.func_184591_cq() == EnumHandSide.RIGHT) ? armPoseOff : armPoseMain);
        }
        return model;
    }
}
