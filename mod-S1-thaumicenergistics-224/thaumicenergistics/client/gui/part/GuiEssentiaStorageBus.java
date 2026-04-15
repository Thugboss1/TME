// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.part;

import net.minecraft.util.ResourceLocation;
import thaumicenergistics.api.ThEApi;
import thaumicenergistics.container.part.ContainerSharedEssentiaBus;
import thaumicenergistics.container.part.ContainerEssentiaStorageBus;

public class GuiEssentiaStorageBus extends GuiSharedEssentiaBus
{
    public GuiEssentiaStorageBus(final ContainerEssentiaStorageBus container) {
        super(container);
        this.field_147000_g = 251;
        this.mainBackgroundHeight = 251;
        this.upgradeBackgroundHeight += 18;
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiEssentiaStorageBus().getLocalizedKey(new Object[0]), 8, 6, 4210752);
    }
    
    @Override
    protected int getSlotBackgroundX() {
        return 7;
    }
    
    @Override
    protected int getSlotBackgroundY() {
        return 28;
    }
    
    @Override
    protected ResourceLocation getGuiBackground() {
        return new ResourceLocation("appliedenergistics2", "textures/guis/storagebus.png");
    }
}
