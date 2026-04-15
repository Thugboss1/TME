// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.client.model.ModelHunterHat;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemHunterHat extends VampirismHunterArmor
{
    private static final String baseRegName = "hunter_hat";
    private final int type;
    
    public ItemHunterHat(final int type) {
        super(ItemArmor.ArmorMaterial.IRON, EntityEquipmentSlot.HEAD, "hunter_hat" + type);
        this.type = type;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return (this.type == 0) ? ModelHunterHat.hat0 : ModelHunterHat.hat1;
    }
    
    @SideOnly(Side.CLIENT)
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "vampirism:textures/entity/vampire_hunter_extra.png";
    }
    
    @Override
    protected int getDamageReduction(final int slot, final ItemStack stack) {
        return 2;
    }
}
