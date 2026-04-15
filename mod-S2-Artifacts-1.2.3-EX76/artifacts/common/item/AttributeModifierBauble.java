// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraft.entity.SharedMonsterAttributes;
import artifacts.common.ModConfig;
import net.minecraftforge.fml.common.Optional;
import com.artemis.artemislib.util.attributes.ArtemisLibAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.IAttribute;
import java.util.Iterator;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import baubles.api.BaublesApi;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import baubles.api.BaubleType;
import java.util.Set;

public class AttributeModifierBauble extends BaubleBase
{
    private final Set<ExtendedAttributeModifier> attributeModifiers;
    
    public AttributeModifierBauble(final String name, final BaubleType type, final ExtendedAttributeModifier... attributeModifiers) {
        super(name, type);
        this.attributeModifiers = new HashSet<ExtendedAttributeModifier>(Arrays.asList(attributeModifiers));
    }
    
    @Override
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        super.onEquipped(stack, player);
        if (player instanceof EntityPlayer) {
            this.applyModifiers(null, (EntityPlayer)player);
        }
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        super.onUnequipped(stack, player);
        if (player instanceof EntityPlayer) {
            this.applyModifiers(stack, (EntityPlayer)player);
        }
    }
    
    private void applyModifiers(@Nullable final ItemStack excludedStack, final EntityPlayer player) {
        final IBaublesItemHandler baublesHandler = BaublesApi.getBaublesHandler(player);
        final Set<ExtendedAttributeModifier> modifiers = new HashSet<ExtendedAttributeModifier>();
        for (final int slot : BaubleType.TRINKET.getValidSlots()) {
            final ItemStack stack = baublesHandler.getStackInSlot(slot);
            if (stack.func_77973_b() instanceof AttributeModifierBauble && stack != excludedStack) {
                modifiers.addAll(((AttributeModifierBauble)stack.func_77973_b()).attributeModifiers);
            }
        }
        modifiers.retainAll(this.attributeModifiers);
        for (final ExtendedAttributeModifier modifier : this.attributeModifiers) {
            for (final IAttribute attribute : modifier.affectedAttributes) {
                final IAttributeInstance instance = player.func_110140_aT().func_111151_a(attribute);
                if (instance.func_111127_a(modifier.func_111167_a()) != null) {
                    instance.func_188479_b(modifier.func_111167_a());
                }
            }
        }
        for (final ExtendedAttributeModifier modifier : modifiers) {
            for (final IAttribute attribute : modifier.affectedAttributes) {
                player.func_110140_aT().func_111151_a(attribute).func_111121_a((AttributeModifier)modifier);
            }
        }
    }
    
    public static class ExtendedAttributeModifier extends AttributeModifier
    {
        public static ExtendedAttributeModifier ATTACK_DAMAGE;
        public static ExtendedAttributeModifier ATTACK_SPEED;
        public static ExtendedAttributeModifier SHRINKING;
        public final IAttribute[] affectedAttributes;
        
        @Optional.Method(modid = "artemislib")
        public static void initShrinkingModifier() {
            ExtendedAttributeModifier.SHRINKING = new ExtendedAttributeModifier(UUID.fromString("d4203885-1dbe-42ac-8891-30efd5b2ee7e"), "shrinking", -0.5, 2, new IAttribute[] { ArtemisLibAttributes.ENTITY_HEIGHT, ArtemisLibAttributes.ENTITY_WIDTH });
        }
        
        public ExtendedAttributeModifier(final UUID id, final String nameIn, final double amountIn, final int operationIn, final IAttribute... affectedAttributes) {
            super(id, nameIn, amountIn, operationIn);
            this.affectedAttributes = affectedAttributes;
            this.func_111168_a(true);
        }
        
        static {
            ExtendedAttributeModifier.ATTACK_DAMAGE = new ExtendedAttributeModifier(UUID.fromString("15fab7b9-5916-460b-a8e8-8434849a0662"), "attack damage boost", ModConfig.general.attackDamageBoost, 0, new IAttribute[] { SharedMonsterAttributes.field_111264_e });
            ExtendedAttributeModifier.ATTACK_SPEED = new ExtendedAttributeModifier(UUID.fromString("7a3367b2-0a38-491d-b5c7-338d5d0c1dd4"), "attack speed boost", 1.0, 2, new IAttribute[] { SharedMonsterAttributes.field_188790_f });
            ExtendedAttributeModifier.SHRINKING = new ExtendedAttributeModifier(UUID.fromString("d4203885-1dbe-42ac-8891-30efd5b2ee7e"), "shrinking", 0.0, 0, new IAttribute[0]);
        }
    }
}
