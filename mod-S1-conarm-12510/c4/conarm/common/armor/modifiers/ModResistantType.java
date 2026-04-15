// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.ListIterator;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import net.minecraft.enchantment.EnchantmentProtection;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModResistantType extends ArmorModifierTrait
{
    private static final float BASE_REDUCTION = 0.02f;
    private final EnchantmentProtection.Type type;
    
    public ModResistantType(final String identifier, final int color, final EnchantmentProtection.Type type) {
        super(identifier, color, 8, 0);
        this.type = type;
        final ListIterator<ModifierAspect> iter = this.aspects.listIterator();
        while (iter.hasNext()) {
            if (iter.next() == ModifierAspect.freeModifier) {
                iter.set((ModifierAspect)new ModifierAspect.FreeFirstModifierAspect((IModifier)this, 1));
            }
        }
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, float newDamage, final LivingHurtEvent evt) {
        float reduction = 0.0f;
        final NBTTagCompound tag = TinkerUtil.getModifierTag(armor, this.identifier);
        final ModifierNBT.IntegerNBT data = ModifierNBT.readInteger(tag);
        if (this.type == EnchantmentProtection.Type.EXPLOSION && source.func_94541_c()) {
            reduction = 0.04f;
        }
        else if (this.type == EnchantmentProtection.Type.FIRE && source.func_76347_k()) {
            reduction = 0.04f;
        }
        else if (this.type == EnchantmentProtection.Type.PROJECTILE && source.func_76352_a()) {
            reduction = 0.04f;
        }
        else if (this.type == EnchantmentProtection.Type.ALL) {
            reduction = 0.02f;
        }
        newDamage -= damage * reduction * data.level;
        return newDamage;
    }
    
    public boolean canApplyTogether(final IToolMod mod) {
        return this == mod || !(mod instanceof ModResistantType);
    }
}
