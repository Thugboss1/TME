// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.content;

import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.mantle.util.ItemStackList;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContentModifierFortify extends ContentModifier
{
    public static final transient String ID = "modifier_fortify";
    
    public ContentModifierFortify() {
    }
    
    public ContentModifierFortify(final IModifier modifier) {
        super(modifier);
    }
    
    @Override
    protected ItemStackList getDemoTools(final ItemStack[][] inputItems) {
        if (inputItems.length == 0) {
            return ItemStackList.create();
        }
        final ItemStackList demo = super.getDemoTools(inputItems);
        final ItemStackList out = ItemStackList.create();
        for (int i = 0; i < inputItems[0].length; ++i) {
            if (inputItems[0][i].func_77973_b() == TinkerTools.sharpeningKit) {
                final Material material = TinkerTools.sharpeningKit.getMaterial(inputItems[0][i]);
                final IModifier modifier = TinkerRegistry.getModifier("fortify" + material.getIdentifier());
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
