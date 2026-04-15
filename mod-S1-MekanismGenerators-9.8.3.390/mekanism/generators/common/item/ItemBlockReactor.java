// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import mekanism.common.util.MekanismUtils;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import mekanism.generators.common.block.states.BlockStateReactor;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockReactor extends ItemBlock
{
    public Block metaBlock;
    
    public ItemBlockReactor(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack itemstack) {
        return this.func_77658_a() + "." + BlockStateReactor.ReactorBlockType.get(itemstack).name;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        final BlockStateReactor.ReactorBlockType type = BlockStateReactor.ReactorBlockType.get(itemstack);
        if (!Keyboard.isKeyDown(42)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + "shift" + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(type.getDescription(), itemstack));
        }
    }
}
