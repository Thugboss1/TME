// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.MinecraftForge;
import java.util.UUID;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSteady extends AbstractArmorTrait
{
    protected static final UUID[] KNOCKBACK_MODIFIERS;
    private static final double KNOCKBACK_RESIST_PER_LEVEL = 0.1;
    
    public TraitSteady() {
        super("steady", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(TraitSteady.KNOCKBACK_MODIFIERS[slot.func_188454_b()], "Steady trait modifier", 0.1, 0));
        }
    }
    
    @SubscribeEvent
    public void onLivingHurt(final LivingHurtEvent evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer && evt.getSource().func_76364_f() instanceof EntityLivingBase) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            final EntityLivingBase entity = (EntityLivingBase)evt.getSource().func_76364_f();
            final int level = (int)ArmorHelper.getArmorAbilityLevel(player, this.identifier);
            if (level > 0) {
                entity.func_70653_a((Entity)entity, 0.2f * level, (double)MathHelper.func_76126_a(player.field_70177_z * 0.017453292f), (double)(-MathHelper.func_76134_b(player.field_70177_z * 0.017453292f)));
            }
        }
    }
    
    static {
        KNOCKBACK_MODIFIERS = new UUID[] { UUID.fromString("e2b8e0eb-7f25-4d61-aa05-e944b0ef405e"), UUID.fromString("5386d00f-8016-46c7-85fd-d3327e6b28fd"), UUID.fromString("d1d85377-7d7f-4918-be58-6ab27f41be3d"), UUID.fromString("7cb4787d-9060-4274-ba90-03227daae664") };
    }
}
