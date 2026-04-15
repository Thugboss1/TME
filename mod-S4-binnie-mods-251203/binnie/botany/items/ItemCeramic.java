// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.core.util.I18N;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import binnie.botany.blocks.BlockCeramic;
import forestry.core.items.IColoredItem;
import net.minecraft.item.ItemBlock;

public class ItemCeramic extends ItemBlock implements IColoredItem
{
    public ItemCeramic(final BlockCeramic block) {
        super((Block)block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int metadata) {
        return metadata;
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final EnumFlowerColor color = EnumFlowerColor.get(stack.func_77952_i());
        return color.getFlowerColorAllele().getColor(false);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_77653_i(final ItemStack itemStack) {
        final EnumFlowerColor color = EnumFlowerColor.get(itemStack.func_77952_i());
        return I18N.localise("botany.ceramic.name", EnumHelper.getLocalisedName(color, false));
    }
}
