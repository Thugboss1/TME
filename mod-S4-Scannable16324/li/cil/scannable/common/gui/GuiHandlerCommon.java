// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.gui;

import li.cil.scannable.client.gui.GuiScanner;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import li.cil.scannable.common.container.ContainerScanner;
import li.cil.scannable.common.init.Items;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandlerCommon implements IGuiHandler
{
    @Nullable
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (GuiId.VALUES[id]) {
            case SCANNER: {
                final EnumHand hand = EnumHand.values()[x];
                final ItemStack stack = player.func_184586_b(hand);
                if (Items.isScanner(stack)) {
                    return new ContainerScanner(player, hand);
                }
                break;
            }
        }
        return null;
    }
    
    @Nullable
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (GuiId.VALUES[id]) {
            case SCANNER: {
                final EnumHand hand = EnumHand.values()[x];
                final ItemStack stack = player.func_184586_b(hand);
                if (Items.isScanner(stack)) {
                    return new GuiScanner(new ContainerScanner(player, hand));
                }
                break;
            }
        }
        return null;
    }
}
