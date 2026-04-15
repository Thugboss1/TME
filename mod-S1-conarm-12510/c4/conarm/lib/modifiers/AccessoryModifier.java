// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.modifiers;

import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;

public abstract class AccessoryModifier extends ArmorModifierTrait
{
    public AccessoryModifier(final String identifier) {
        super(identifier, 16046914);
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this) });
    }
    
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        final NBTTagList list = TagUtil.getTraitsTagList(stack);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
            if (trait != null && trait instanceof AccessoryModifier) {
                return false;
            }
        }
        return super.canApplyCustom(stack);
    }
}
