// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.entity.Entity;
import slimeknights.tconstruct.common.Sounds;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.Enchantment;
import slimeknights.tconstruct.tools.TinkerModifiers;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitSqueaky extends AbstractTrait
{
    public TraitSqueaky() {
        super("squeaky", TextFormatting.YELLOW);
    }
    
    @Override
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return !otherModifier.getIdentifier().equals(TinkerModifiers.modSilktouch.getIdentifier()) && !otherModifier.getIdentifier().equals(TinkerModifiers.modLuck.getIdentifier());
    }
    
    @Override
    public boolean canApplyTogether(final Enchantment enchantment) {
        return enchantment != Enchantments.field_185304_p && enchantment != Enchantments.field_185308_t;
    }
    
    @Override
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        ToolBuilder.addEnchantment(rootCompound, Enchantments.field_185306_r);
    }
    
    @Override
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, final float newDamage, final boolean isCritical) {
        return 0.0f;
    }
    
    @Override
    public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
        Sounds.playSoundForAll((Entity)player, Sounds.toy_squeak, 1.0f, 0.8f + 0.4f * TraitSqueaky.random.nextFloat());
    }
}
