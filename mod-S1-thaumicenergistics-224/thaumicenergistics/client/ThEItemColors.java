// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client;

import thaumicenergistics.item.ItemDummyAspect;
import net.minecraft.item.ItemStack;
import appeng.api.util.AEColor;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.item.Item;
import net.minecraft.client.Minecraft;
import thaumicenergistics.api.ThEApi;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ThEItemColors
{
    public static void registerItemColors() {
        final IItemColor dummyItemColor = (IItemColor)new DummyAspectItemColors();
        ThEApi.instance().items().dummyAspect().maybeItem().ifPresent(item -> Minecraft.func_71410_x().getItemColors().func_186730_a(dummyItemColor, new Item[] { item }));
        final IItemColor terminalItemColor = (IItemColor)new TerminalItemColor();
        ThEApi.instance().items().arcaneTerminal().maybeItem().ifPresent(item -> Minecraft.func_71410_x().getItemColors().func_186730_a(terminalItemColor, new Item[] { item }));
        ThEApi.instance().items().essentiaTerminal().maybeItem().ifPresent(item -> Minecraft.func_71410_x().getItemColors().func_186730_a(terminalItemColor, new Item[] { item }));
    }
    
    @SideOnly(Side.CLIENT)
    public static class TerminalBlockColor implements IBlockColor
    {
        public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
            if (tintIndex == 10) {
                return AEColor.LIME.blackVariant;
            }
            return AEColor.TRANSPARENT.getVariantByTintIndex(tintIndex);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class TerminalItemColor implements IItemColor
    {
        public int func_186726_a(final ItemStack stack, final int tintIndex) {
            return AEColor.TRANSPARENT.getVariantByTintIndex(tintIndex);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class DummyAspectItemColors implements IItemColor
    {
        public int func_186726_a(final ItemStack stack, final int tintIndex) {
            final ItemDummyAspect item = (ItemDummyAspect)stack.func_77973_b();
            return item.getAspect(stack).getColor();
        }
    }
}
