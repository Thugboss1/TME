// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.modifiers;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.gadgets.TinkerGadgets;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModSpaghettiMod extends Modifier
{
    public ModSpaghettiMod(final String suffix, final int color) {
        super("spaghetti_" + suffix);
        this.addAspects(new ModifierAspect.SingleAspect(this), new ModifierAspect.DataAspect(this, color));
    }
    
    @Override
    protected boolean canApplyCustom(final ItemStack stack) throws TinkerGuiException {
        return stack.func_77973_b() == TinkerGadgets.momsSpaghetti;
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
    }
}
