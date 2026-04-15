// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.render.ModelCustomArmor;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemArmor;

public class ItemGasMask extends ItemArmor
{
    public ItemGasMask() {
        super(EnumHelper.addArmorMaterial("GASMASK", "gasmask", 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187719_p, 0.0f), 0, EntityEquipmentSlot.HEAD);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.HEAD;
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "mekanism:render/NullArmor.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        final ModelCustomArmor model = ModelCustomArmor.INSTANCE;
        model.modelType = ModelCustomArmor.ArmorModel.GASMASK;
        return model;
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingAttackEvent event) {
        final EntityLivingBase base = event.getEntityLiving();
        final ItemStack headStack = base.func_184582_a(EntityEquipmentSlot.HEAD);
        final ItemStack chestStack = base.func_184582_a(EntityEquipmentSlot.CHEST);
        if (!headStack.func_190926_b() && headStack.func_77973_b() instanceof ItemGasMask) {
            final ItemGasMask mask = (ItemGasMask)headStack.func_77973_b();
            if (!chestStack.func_190926_b() && chestStack.func_77973_b() instanceof ItemScubaTank) {
                final ItemScubaTank tank = (ItemScubaTank)chestStack.func_77973_b();
                if (tank.getFlowing(chestStack) && tank.getGas(chestStack) != null && event.getSource() == DamageSource.field_76376_m) {
                    event.setCanceled(true);
                }
            }
        }
    }
}
