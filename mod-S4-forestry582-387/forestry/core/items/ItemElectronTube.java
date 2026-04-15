// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import java.util.Collection;
import forestry.core.circuits.SolderManager;
import forestry.api.circuits.ChipsetManager;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.item.Item;
import forestry.core.config.Config;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import com.google.common.collect.Multimap;
import forestry.core.utils.Translator;
import forestry.core.utils.ItemTooltipUtil;
import forestry.api.circuits.ICircuit;
import net.minecraft.util.text.TextFormatting;
import forestry.api.circuits.ICircuitLayout;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.core.CreativeTabForestry;

public class ItemElectronTube extends ItemOverlay
{
    public ItemElectronTube() {
        super(CreativeTabForestry.tabForestry, EnumElectronTube.VALUES);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final Multimap<ICircuitLayout, ICircuit> circuits = getCircuits(itemstack);
        if (!circuits.isEmpty()) {
            if (GuiScreen.func_146272_n()) {
                for (final ICircuitLayout circuitLayout : circuits.keys()) {
                    final String circuitLayoutName = circuitLayout.getUsage();
                    list.add(TextFormatting.WHITE.toString() + TextFormatting.UNDERLINE + circuitLayoutName);
                    for (final ICircuit circuit : circuits.get((Object)circuitLayout)) {
                        circuit.addTooltip(list);
                    }
                }
            }
            else {
                ItemTooltipUtil.addShiftInformation(itemstack, world, list, flag);
            }
        }
        else {
            list.add("<" + Translator.translateToLocal("for.gui.noeffect") + ">");
        }
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.overlays.length; ++i) {
                if (Config.isDebug || !this.overlays[i].isSecret()) {
                    final ItemStack itemStack = new ItemStack((Item)this, 1, i);
                    if (Config.isDebug || !getCircuits(itemStack).isEmpty()) {
                        subItems.add((Object)itemStack);
                    }
                }
            }
        }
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
    
    public ItemStack get(final EnumElectronTube type, final int amount) {
        return new ItemStack((Item)this, amount, type.ordinal());
    }
}
