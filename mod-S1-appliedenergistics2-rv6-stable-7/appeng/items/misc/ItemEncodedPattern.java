// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.misc;

import java.util.WeakHashMap;
import appeng.core.AppEng;
import appeng.helpers.PatternHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.helpers.InvalidPatternHelper;
import net.minecraft.util.text.TextFormatting;
import appeng.core.localization.GuiText;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.AEApi;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Map;
import appeng.api.implementations.ICraftingPatternItem;
import appeng.items.AEBaseItem;

public class ItemEncodedPattern extends AEBaseItem implements ICraftingPatternItem
{
    private static final Map<ItemStack, ItemStack> SIMPLE_CACHE;
    
    public ItemEncodedPattern() {
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer player, final EnumHand hand) {
        this.clearPattern(player.func_184586_b(hand), player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return this.clearPattern(player.func_184586_b(hand), player) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    private boolean clearPattern(final ItemStack stack, final EntityPlayer player) {
        if (player.func_70093_af()) {
            if (Platform.isClient()) {
                return false;
            }
            final InventoryPlayer inv = player.field_71071_by;
            final ItemStack is = AEApi.instance().definitions().materials().blankPattern().maybeStack(stack.func_190916_E()).orElse(ItemStack.field_190927_a);
            if (!is.func_190926_b()) {
                for (int s = 0; s < player.field_71071_by.func_70302_i_(); ++s) {
                    if (inv.func_70301_a(s) == stack) {
                        inv.func_70299_a(s, is);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final ICraftingPatternDetails details = this.getPatternForItem(stack, world);
        if (details != null) {
            if (stack.func_82837_s()) {
                stack.func_190919_e("display");
            }
            final boolean isCrafting = details.isCraftable();
            final boolean substitute = details.canSubstitute();
            final IAEItemStack[] in = details.getCondensedInputs();
            final IAEItemStack[] out = details.getCondensedOutputs();
            final String label = (isCrafting ? GuiText.Crafts.getLocal() : GuiText.Creates.getLocal()) + ": ";
            final String and = ' ' + GuiText.And.getLocal() + ' ';
            final String with = GuiText.With.getLocal() + ": ";
            boolean first = true;
            for (final IAEItemStack anOut : out) {
                if (anOut != null) {
                    lines.add((first ? label : and) + anOut.getStackSize() + ' ' + Platform.getItemDisplayName(anOut));
                    first = false;
                }
            }
            first = true;
            for (final IAEItemStack anIn : in) {
                if (anIn != null) {
                    lines.add((first ? with : and) + anIn.getStackSize() + ' ' + Platform.getItemDisplayName(anIn));
                    first = false;
                }
            }
            if (isCrafting) {
                final String substitutionLabel = GuiText.Substitute.getLocal() + " ";
                final String canSubstitute = substitute ? GuiText.Yes.getLocal() : GuiText.No.getLocal();
                lines.add(substitutionLabel + canSubstitute);
            }
            return;
        }
        if (!stack.func_77942_o()) {
            return;
        }
        stack.func_151001_c(TextFormatting.RED + GuiText.InvalidPattern.getLocal());
        final InvalidPatternHelper invalid = new InvalidPatternHelper(stack);
        final String label2 = (invalid.isCraftable() ? GuiText.Crafts.getLocal() : GuiText.Creates.getLocal()) + ": ";
        final String and2 = ' ' + GuiText.And.getLocal() + ' ';
        final String with2 = GuiText.With.getLocal() + ": ";
        boolean first2 = true;
        for (final InvalidPatternHelper.PatternIngredient output : invalid.getOutputs()) {
            lines.add((first2 ? label2 : and2) + output.getFormattedToolTip());
            first2 = false;
        }
        first2 = true;
        for (final InvalidPatternHelper.PatternIngredient input : invalid.getInputs()) {
            lines.add((first2 ? with2 : and2) + input.getFormattedToolTip());
            first2 = false;
        }
        if (invalid.isCraftable()) {
            final String substitutionLabel2 = GuiText.Substitute.getLocal() + " ";
            final String canSubstitute2 = invalid.canSubstitute() ? GuiText.Yes.getLocal() : GuiText.No.getLocal();
            lines.add(substitutionLabel2 + canSubstitute2);
        }
    }
    
    @Override
    public ICraftingPatternDetails getPatternForItem(final ItemStack is, final World w) {
        try {
            return new PatternHelper(is, w);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public ItemStack getOutput(final ItemStack item) {
        ItemStack out = ItemEncodedPattern.SIMPLE_CACHE.get(item);
        if (out != null) {
            return out;
        }
        final World w = AppEng.proxy.getWorld();
        if (w == null) {
            return ItemStack.field_190927_a;
        }
        final ICraftingPatternDetails details = this.getPatternForItem(item, w);
        out = ((details != null) ? details.getOutputs()[0].createItemStack() : ItemStack.field_190927_a);
        ItemEncodedPattern.SIMPLE_CACHE.put(item, out);
        return out;
    }
    
    static {
        SIMPLE_CACHE = new WeakHashMap<ItemStack, ItemStack>();
    }
}
