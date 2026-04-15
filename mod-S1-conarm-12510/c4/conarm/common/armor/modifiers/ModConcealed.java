// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModConcealed extends ArmorModifierTrait
{
    public ModConcealed() {
        super("concealed", 16774604);
        this.aspects.clear();
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this), (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this) });
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return otherModifier != ArmorModifiers.modTravelSneak;
    }
    
    @Override
    public boolean disableRendering(final ItemStack armor, final EntityLivingBase entityLivingBase) {
        return true;
    }
}
