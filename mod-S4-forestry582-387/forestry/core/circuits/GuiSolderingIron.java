// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.api.core.IErrorSource;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import forestry.api.circuits.ICircuitSocketType;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ICircuitLayout;
import java.util.Locale;
import forestry.api.farming.FarmDirection;
import forestry.api.circuits.CircuitSocketType;
import forestry.core.utils.Translator;
import forestry.core.render.ColourProperties;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.ItemInventorySolderingIron;
import forestry.core.gui.GuiForestry;

public class GuiSolderingIron extends GuiForestry<ContainerSolderingIron>
{
    private final ItemInventorySolderingIron itemInventory;
    
    public GuiSolderingIron(final EntityPlayer player, final ItemInventorySolderingIron itemInventory) {
        super("textures/gui/solder.png", new ContainerSolderingIron(player, itemInventory));
        this.itemInventory = itemInventory;
        this.field_146999_f = 176;
        this.field_147000_g = 205;
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final ICircuitLayout layout = ((ContainerSolderingIron)this.field_147002_h).getLayout();
        final String title = layout.getName();
        this.field_146289_q.func_78276_b(title, this.field_147003_i + 8 + this.textLayout.getCenteredOffset(title, 138), this.field_147009_r + 16, ColourProperties.INSTANCE.get("gui.screen"));
        for (int i = 0; i < 4; ++i) {
            final ItemStack tube = this.itemInventory.func_70301_a(i + 2);
            final CircuitRecipe recipe = SolderManager.getMatchingRecipe(layout, tube);
            String description;
            if (recipe == null) {
                description = "(" + Translator.translateToLocal("for.gui.noeffect") + ")";
            }
            else {
                description = recipe.getCircuit().getLocalizedName();
            }
            final int row = i * 20;
            this.field_146289_q.func_78276_b(description, this.field_147003_i + 32, this.field_147009_r + 36 + row, ColourProperties.INSTANCE.get("gui.screen"));
            if (tube.func_190926_b()) {
                final ICircuitSocketType socketType = layout.getSocketType();
                if (CircuitSocketType.FARM.equals(socketType)) {
                    final FarmDirection farmDirection = FarmDirection.values()[i];
                    final String farmDirectionString = farmDirection.toString().toLowerCase(Locale.ENGLISH);
                    final String localizedDirection = Translator.translateToLocal("for.gui.solder." + farmDirectionString);
                    this.field_146289_q.func_78276_b(localizedDirection, this.field_147003_i + 17, this.field_147009_r + 36 + row, ColourProperties.INSTANCE.get("gui.screen"));
                }
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(new GuiButton(1, this.field_147003_i + 12, this.field_147009_r + 10, 12, 18, "<"));
        this.field_146292_n.add(new GuiButton(2, this.field_147003_i + 130, this.field_147009_r + 10, 12, 18, ">"));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 1) {
            ContainerSolderingIron.regressSelection(0);
        }
        else if (guibutton.field_146127_k == 2) {
            ContainerSolderingIron.advanceSelection(0);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.itemInventory);
        this.addHintLedger("soldering.iron");
    }
}
