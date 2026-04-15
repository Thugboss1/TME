// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.client;

import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerAugments;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiAugments extends GuiContainerCore
{
    public static final ResourceLocation TEXTURE;
    
    public GuiAugments(final InventoryPlayer inventory) {
        super(new ContainerAugments(inventory), GuiAugments.TEXTURE);
        this.field_147000_g = 197;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
    }
    
    static {
        TEXTURE = new ResourceLocation("cofh:textures/gui/augments.png");
    }
}
