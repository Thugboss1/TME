// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import java.util.Collection;
import forestry.core.circuits.SolderManager;
import forestry.api.circuits.ChipsetManager;
import com.google.common.collect.ArrayListMultimap;
import forestry.api.circuits.ICircuit;
import forestry.api.circuits.ICircuitLayout;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import binnie.botany.CreativeTabBotany;
import forestry.core.items.IColoredItem;
import binnie.core.item.ItemCore;

public class ItemInsulatedTube extends ItemCore implements IColoredItem
{
    public ItemInsulatedTube() {
        super("insulated_tube");
        this.func_77655_b("botany.insulated_tube");
        this.func_77637_a(CreativeTabBotany.INSTANCE);
        this.func_77627_a(true);
    }
    
    private static Multimap<ICircuitLayout, ICircuit> getCircuits(final ItemStack itemStack) {
        final Multimap<ICircuitLayout, ICircuit> circuits = (Multimap<ICircuitLayout, ICircuit>)ArrayListMultimap.create();
        final Collection<ICircuitLayout> allLayouts = ChipsetManager.circuitRegistry.getRegisteredLayouts().values();
        for (final ICircuitLayout circuitLayout : allLayouts) {
            final ICircuit circuit = SolderManager.getCircuit(circuitLayout, itemStack);
            if (circuit != null) {
                circuits.put((Object)circuitLayout, (Object)circuit);
            }
        }
        return circuits;
    }
    
    public static String getInsulate(final ItemStack stack) {
        return EnumTubeInsulate.get(stack.func_77952_i()).getDisplayName();
    }
    
    public static ItemStack getInsulateStack(final ItemStack stack) {
        return EnumTubeInsulate.get(stack.func_77952_i()).getStack();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final EnumTubeMaterial mat : EnumTubeMaterial.values()) {
                for (final EnumTubeInsulate ins : EnumTubeInsulate.values()) {
                    items.add((Object)new ItemStack((Item)this, 1, mat.ordinal() + ins.ordinal() * 128));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumTubeMaterial mat : EnumTubeMaterial.values()) {
            for (final EnumTubeInsulate ins : EnumTubeInsulate.values()) {
                manager.registerItemModel(item, mat.ordinal() + ins.ordinal() * 128);
            }
        }
    }
    
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        if (tintIndex == 0) {
            return 16777215;
        }
        if (tintIndex == 1) {
            return EnumTubeMaterial.get(stack.func_77952_i()).getColor();
        }
        return EnumTubeInsulate.get(stack.func_77952_i()).getColor();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, @Nullable final World worldIn, final List<String> list, final ITooltipFlag flagIn) {
        super.func_77624_a(itemstack, worldIn, (List)list, flagIn);
        final Multimap<ICircuitLayout, ICircuit> circuits = getCircuits(itemstack);
        if (!circuits.isEmpty()) {
            if (GuiScreen.func_146272_n()) {
                for (final ICircuitLayout circuitLayout : circuits.keys()) {
                    final String circuitLayoutName = circuitLayout.getUsage();
                    list.add(TextFormatting.WHITE.toString() + TextFormatting.UNDERLINE + circuitLayoutName);
                    for (final ICircuit circuit : circuits.get((Object)circuitLayout)) {
                        circuit.addTooltip((List)list);
                    }
                }
            }
            else {
                list.add(TextFormatting.ITALIC + "<" + I18N.localise("for.gui.tooltip.tmi") + '>');
            }
        }
        else {
            list.add('<' + I18N.localise("for.gui.noeffect") + '>');
        }
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        final int meta = itemStack.func_77960_j();
        return I18N.localise("item.botany.insulated_tube.name", EnumTubeMaterial.get(meta).getDisplayName(), EnumTubeInsulate.get(meta).getDisplayName());
    }
}
