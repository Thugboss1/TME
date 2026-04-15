// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.client;

import cofh.core.gui.element.ElementBase;
import cofh.core.gui.element.ElementTextField;
import net.minecraft.inventory.Container;
import cofh.thermaldynamics.gui.container.ContainerTransportConfig;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiTransportConfig extends GuiContainerCore
{
    static final String TEX_PATH = "thermaldynamics:textures/gui/transport_config.png";
    static final ResourceLocation TEXTURE;
    private final InventoryPlayer inventory;
    private final DuctUnitTransport transportDuct;
    
    public GuiTransportConfig(final InventoryPlayer inventory, final DuctUnitTransport transportDuct) {
        super((Container)new ContainerTransportConfig(inventory, transportDuct), GuiTransportConfig.TEXTURE);
        this.inventory = inventory;
        this.transportDuct = transportDuct;
        this.field_147000_g = 134;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final boolean drawBack = this.inventory != null;
        this.addElement((ElementBase)new ElementTextField(this, 32, 18, 135, 10) {
            protected void onCharacterEntered(final boolean success) {
                super.onCharacterEntered(success);
                GuiTransportConfig.this.transportDuct.setName(this.getText());
            }
            
            public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
                if (drawBack) {
                    super.drawBackground(mouseX, mouseY, gameTicks);
                }
            }
        }.setText(this.transportDuct.data.name).setBackgroundColor((Number)0, (Number)0, (Number)0));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermaldynamics:textures/gui/transport_config.png");
    }
}
