// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.mutator.window;

import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import org.apache.commons.lang3.tuple.Pair;
import java.text.NumberFormat;
import net.minecraftforge.client.MinecraftForgeClient;
import binnie.extrabees.utils.AlvearyMutationHandler;
import binnie.core.api.gui.IArea;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.machines.Machine;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.Window;

public class WindowAlvearyMutator extends Window
{
    public WindowAlvearyMutator(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(176, 176, player, inventory, side);
    }
    
    @Nullable
    public static Window create(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        if (inventory == null) {
            return null;
        }
        return new WindowAlvearyMutator(player, inventory, side);
    }
    
    @Override
    public void initialiseClient() {
        this.setTitle(Machine.getMachine(this.getInventory()).getPackage().getDisplayName());
        new ControlPlayerInventory(this);
        new ControlSlot.Builder(this, 79, 30).assign(0);
        new ControlText(this, new Area(0, 52, this.getWidth(), 16), "Possible Mutagens:", TextJustification.MIDDLE_CENTER).setColor(5592405);
        final int size = AlvearyMutationHandler.getMutagens().size();
        final int w = size * 18;
        final NumberFormat numberFormat = NumberFormat.getNumberInstance(MinecraftForgeClient.getLocale());
        if (size > 0) {
            int x = (this.getWidth() - w) / 2;
            for (final Pair<ItemStack, Float> mutagen : AlvearyMutationHandler.getMutagens()) {
                final ControlItemDisplay display = new ControlItemDisplay(this, x, 66);
                display.setItemStack((ItemStack)mutagen.getKey());
                display.setTooltip();
                final Float multiplier = (Float)mutagen.getValue();
                final String format = numberFormat.format(multiplier);
                display.addTooltip(TextFormatting.GRAY + "Multiplier: " + format + "x");
                x += 18;
            }
        }
    }
    
    @Override
    protected String getModId() {
        return "extrabees";
    }
    
    public String getBackgroundTextureName() {
        return "AlvearyMutator";
    }
}
