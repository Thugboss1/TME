// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import vazkii.botania.client.gui.box.GuiBaubleBox;
import vazkii.botania.client.gui.bag.GuiFlowerBag;
import net.minecraft.client.gui.inventory.GuiCrafting;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.gui.box.ContainerBaubleBox;
import vazkii.botania.client.gui.box.InventoryBaubleBox;
import vazkii.botania.client.gui.bag.ContainerFlowerBag;
import vazkii.botania.client.gui.bag.InventoryFlowerBag;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.client.gui.crafting.ContainerCraftingHalo;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int handId, final int unused1, final int unused2) {
        final EnumHand hand = (handId == 1) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
        final ItemStack stack = player.func_184586_b(hand);
        switch (ID) {
            case 1: {
                return new ContainerCraftingHalo(player.field_71071_by, world);
            }
            case 2: {
                if (stack.func_77973_b() == ModItems.flowerBag) {
                    return new ContainerFlowerBag(player.field_71071_by, new InventoryFlowerBag(stack));
                }
            }
            case 3: {
                if (stack.func_77973_b() == ModItems.baubleBox) {
                    return new ContainerBaubleBox(player, new InventoryBaubleBox(stack));
                }
                break;
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int handId, final int unused1, final int unused2) {
        final EnumHand hand = (handId == 1) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
        final ItemStack stack = player.func_184586_b(hand);
        switch (ID) {
            case 0: {
                return GuiLexicon.currentOpenLexicon;
            }
            case 1: {
                return new GuiCrafting(player.field_71071_by, world);
            }
            case 2: {
                if (stack.func_77973_b() == ModItems.flowerBag) {
                    return new GuiFlowerBag(player.field_71071_by, new InventoryFlowerBag(stack));
                }
            }
            case 3: {
                if (stack.func_77973_b() == ModItems.baubleBox) {
                    return new GuiBaubleBox(player, new InventoryBaubleBox(stack));
                }
                break;
            }
        }
        return null;
    }
}
