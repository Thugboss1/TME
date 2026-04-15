// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import javax.annotation.Nullable;
import net.minecraft.util.DamageSource;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import java.util.Locale;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.api.tool.IElectricEquipment;
import net.minecraft.item.ItemArmor;

public class ItemFaradaySuit extends ItemArmor implements IElectricEquipment
{
    public static ItemArmor.ArmorMaterial mat;
    
    public ItemFaradaySuit(final EntityEquipmentSlot type) {
        super(ItemFaradaySuit.mat, 0, type);
        final String name = "faraday_suit_" + type.func_188450_d().toLowerCase(Locale.ENGLISH);
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        this.func_77625_d(1);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public void onStrike(final ItemStack s, final EntityEquipmentSlot eqSlot, final EntityLivingBase p, final Map<String, Object> cache, @Nullable final DamageSource dSource, final ElectricSource eSource) {
        if (!(dSource instanceof IEDamageSources.ElectricDamageSource)) {
            return;
        }
        final IEDamageSources.ElectricDamageSource dmg = (IEDamageSources.ElectricDamageSource)dSource;
        if (dmg.source.level < 1.75) {
            if (cache.containsKey("faraday")) {
                cache.put("faraday", 1 << this.field_77881_a.func_188454_b() | cache.get("faraday"));
            }
            else {
                cache.put("faraday", 1 << this.field_77881_a.func_188454_b());
            }
            if (cache.containsKey("faraday") && cache.get("faraday") == 15) {
                dmg.dmg = 0.0f;
            }
        }
        else {
            final IEDamageSources.ElectricDamageSource electricDamageSource = dmg;
            electricDamageSource.dmg *= (float)1.2;
            if ((!(p instanceof EntityPlayer) || !((EntityPlayer)p).field_71075_bZ.field_75098_d) && s.func_96631_a(2, ItemFaradaySuit.field_77697_d, (EntityPlayerMP)((dmg.func_76346_g() instanceof EntityPlayerMP) ? dmg.func_76346_g() : null))) {
                p.func_184201_a(eqSlot, ItemStack.field_190927_a);
            }
        }
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "immersiveengineering:textures/models/armor_faraday" + ((slot == EntityEquipmentSlot.LEGS) ? "_legs" : "") + ".png";
    }
}
