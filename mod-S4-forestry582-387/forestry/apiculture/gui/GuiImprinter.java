// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import java.io.IOException;
import forestry.core.gui.GuiUtil;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.Iterator;
import forestry.apiculture.genetics.BeeGenome;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.apiculture.inventory.ItemInventoryImprinter;
import forestry.core.gui.GuiForestry;

public class GuiImprinter extends GuiForestry<ContainerImprinter>
{
    private final ItemInventoryImprinter itemInventory;
    private int startX;
    private int startY;
    private final Map<String, ItemStack> iconStacks;
    
    public GuiImprinter(final InventoryPlayer inventoryplayer, final ItemInventoryImprinter itemInventory) {
        super("textures/gui/imprinter.png", new ContainerImprinter(inventoryplayer, itemInventory));
        this.iconStacks = new HashMap<String, ItemStack>();
        this.itemInventory = itemInventory;
        this.field_146999_f = 176;
        this.field_147000_g = 185;
        final NonNullList<ItemStack> beeList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleApiculture.getItems().beeDroneGE.addCreativeItems(beeList, false);
        for (final ItemStack beeStack : beeList) {
            final IAlleleBeeSpecies species = BeeGenome.getSpecies(beeStack);
            if (species != null) {
                this.iconStacks.put(species.getUID(), beeStack);
            }
        }
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        int offset = (138 - this.field_146289_q.func_78256_a(Translator.translateToLocal("for.gui.imprinter.name"))) / 2;
        this.field_146289_q.func_78276_b(Translator.translateToLocal("for.gui.imprinter.name"), this.startX + 8 + offset, this.startY + 16, ColourProperties.INSTANCE.get("gui.screen"));
        final IAlleleBeeSpecies primary = this.itemInventory.getPrimary();
        this.drawBeeSpeciesIcon(primary, this.startX + 12, this.startY + 32);
        this.field_146289_q.func_78276_b(primary.getAlleleName(), this.startX + 32, this.startY + 36, ColourProperties.INSTANCE.get("gui.screen"));
        final IAlleleBeeSpecies secondary = this.itemInventory.getSecondary();
        this.drawBeeSpeciesIcon(secondary, this.startX + 12, this.startY + 52);
        this.field_146289_q.func_78276_b(secondary.getAlleleName(), this.startX + 32, this.startY + 56, ColourProperties.INSTANCE.get("gui.screen"));
        final String youCheater = Translator.translateToLocal("for.gui.imprinter.cheater");
        offset = (138 - this.field_146289_q.func_78256_a(youCheater)) / 2;
        this.field_146289_q.func_78276_b(youCheater, this.startX + 8 + offset, this.startY + 76, ColourProperties.INSTANCE.get("gui.screen"));
    }
    
    private void drawBeeSpeciesIcon(final IAlleleBeeSpecies bee, final int x, final int y) {
        GuiUtil.drawItemStack(this, this.iconStacks.get(bee.getUID()), x, y);
    }
    
    private static int getHabitatSlotAtPosition(final int i, final int j) {
        final int[] xPos = { 12, 12 };
        final int[] yPos = { 32, 52 };
        for (int l = 0; l < xPos.length; ++l) {
            if (i >= xPos[l] && i <= xPos[l] + 16 && j >= yPos[l] && j <= yPos[l] + 16) {
                return l;
            }
        }
        return -1;
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int k) throws IOException {
        super.func_73864_a(mouseX, mouseY, k);
        final int cornerX = (this.field_146294_l - this.field_146999_f) / 2;
        final int cornerY = (this.field_146295_m - this.field_147000_g) / 2;
        final int slot = getHabitatSlotAtPosition(mouseX - cornerX, mouseY - cornerY);
        if (slot < 0) {
            return;
        }
        if (k == 0) {
            advanceSelection(slot);
        }
        else {
            regressSelection(slot);
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.startX = (this.field_146294_l - this.field_146999_f) / 2;
        this.startY = (this.field_146295_m - this.field_147000_g) / 2;
    }
    
    private static void advanceSelection(final int index) {
        sendSelectionChange(index, 0);
    }
    
    private static void regressSelection(final int index) {
        sendSelectionChange(index, 1);
    }
    
    private static void sendSelectionChange(final int index, final int advance) {
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(index, advance));
    }
    
    @Override
    protected void addLedgers() {
    }
}
