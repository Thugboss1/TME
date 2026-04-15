// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.content;

import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.lib.ArmoryRegistry;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.mantle.util.ItemStackList;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContentArmorModifierPolished extends ContentArmorModifier
{
    public static final transient String ID = "armormodifier_polished";
    
    public ContentArmorModifierPolished() {
    }
    
    public ContentArmorModifierPolished(final IModifier modifier) {
        super(modifier);
    }
    
    @Override
    protected ItemStackList getDemoArmor(final ItemStack[][] inputItems) {
        if (inputItems.length == 0) {
            return ItemStackList.create();
        }
        final ItemStackList demo = super.getDemoArmor(inputItems);
        final ItemStackList out = ItemStackList.create();
        for (int i = 0; i < inputItems[0].length; ++i) {
            if (inputItems[0][i].func_77973_b() == ConstructsRegistry.polishingKit) {
                final Material material = ConstructsRegistry.polishingKit.getMaterial(inputItems[0][i]);
                final IModifier modifier = ArmoryRegistry.getArmorModifier("polished_armor" + material.getIdentifier());
                if (modifier != null) {
                    final ItemStack stack = ((ItemStack)demo.get(i % demo.size())).func_77946_l();
                    modifier.apply(stack);
                    out.add((Object)stack);
                }
            }
        }
        return out;
    }
}
