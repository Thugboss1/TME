// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.IStringSerializable;
import javax.annotation.Nonnull;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import knightminer.ceramics.blocks.IBlockEnum;
import net.minecraft.block.Block;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.item.ItemColored;

public class ItemBlockEnum extends ItemColored
{
    private PropertyEnum<?> prop;
    
    public <T extends Block & IBlockEnum<?>> ItemBlockEnum(final T block) {
        super((Block)block, true);
        this.prop = block.getMappingProperty();
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (I18n.func_94522_b(this.func_77667_c(stack) + ".tooltip")) {
            tooltip.add(TextFormatting.GRAY.toString() + I18n.func_74838_a(this.func_77667_c(stack) + ".tooltip"));
        }
        else if (I18n.func_94522_b(super.func_77667_c(stack) + ".tooltip")) {
            tooltip.add(TextFormatting.GRAY.toString() + I18n.func_74838_a(super.func_77667_c(stack) + ".tooltip"));
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    @Nonnull
    public String func_77667_c(@Nonnull final ItemStack stack) {
        if (this.prop == null) {
            return super.func_77667_c(stack);
        }
        final IBlockState state = this.field_150939_a.func_176203_a(stack.func_77960_j());
        final String name = ((IStringSerializable)state.func_177229_b((IProperty)this.prop)).func_176610_l();
        return super.func_77667_c(stack) + "." + name;
    }
}
