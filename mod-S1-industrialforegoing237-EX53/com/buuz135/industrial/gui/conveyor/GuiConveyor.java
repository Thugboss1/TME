// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.conveyor;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.buuz135.industrial.proxy.network.ConveyorButtonInteractMessage;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import com.buuz135.industrial.gui.component.FilterGuiComponent;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import com.buuz135.industrial.api.conveyor.gui.IGuiComponent;
import java.util.List;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiConveyor extends GuiContainer
{
    public static final ResourceLocation BG_TEXTURE;
    private ConveyorUpgrade upgrade;
    private List<IGuiComponent> componentList;
    private int x;
    private int y;
    private List<IFilter.GhostSlot> ghostSlots;
    
    public GuiConveyor(final Container inventorySlotsIn) {
        super(inventorySlotsIn);
        this.upgrade = this.getContainer().getConveyor().getUpgradeMap().get(this.getContainer().getFacing());
        this.componentList = new ArrayList<IGuiComponent>();
        this.ghostSlots = new ArrayList<IFilter.GhostSlot>();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.componentList.clear();
        this.upgrade.addComponentsToGui(this.componentList);
        for (final IGuiComponent iGuiComponent : this.componentList) {
            if (iGuiComponent instanceof FilterGuiComponent) {
                this.ghostSlots.addAll(Arrays.asList(((FilterGuiComponent)iGuiComponent).getFilter().getFilter()));
            }
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiConveyor.BG_TEXTURE);
        this.x = (this.field_146294_l - this.field_146999_f) / 2;
        this.y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(this.x, this.y, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.upgrade != null) {
            final String localized = new TextComponentTranslation(String.format("conveyor.upgrade.%s.%s.name", this.upgrade.getFactory().getRegistryName().func_110624_b(), this.upgrade.getFactory().getRegistryName().func_110623_a()), new Object[0]).func_150254_d();
            this.field_146289_q.func_78276_b(localized, this.x + this.field_146999_f / 2 - this.field_146289_q.func_78256_a(localized) / 2, this.y + 6, 4210752);
        }
        for (final IGuiComponent iGuiComponent : this.componentList) {
            iGuiComponent.drawGuiBackgroundLayer(this.x, this.y, mouseX, mouseY);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.x = (this.field_146294_l - this.field_146999_f) / 2;
        this.y = (this.field_146295_m - this.field_147000_g) / 2;
        for (final IGuiComponent iGuiComponent : this.componentList) {
            iGuiComponent.drawGuiForegroundLayer(this.x, this.y, mouseX, mouseY);
        }
        this.func_191948_b(mouseX - this.x, mouseY - this.y);
        for (final IGuiComponent iGuiComponent : this.componentList) {
            if (iGuiComponent.isInside(mouseX - this.x, mouseY - this.y)) {
                final List<String> tooltips = iGuiComponent.getTooltip(this.x, this.y, mouseX, mouseY);
                if (tooltips == null) {
                    continue;
                }
                this.func_146283_a((List)tooltips, mouseX - this.x, mouseY - this.y);
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    private ContainerConveyor getContainer() {
        return (ContainerConveyor)this.field_147002_h;
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        for (final IGuiComponent iGuiComponent : this.componentList) {
            if (iGuiComponent.isInside(mouseX - this.x, mouseY - this.y)) {
                iGuiComponent.handleClick(this, this.x, this.y, mouseX, mouseY);
            }
        }
    }
    
    public void sendMessage(final int id, final NBTTagCompound compound) {
        IndustrialForegoing.NETWORK.sendToServer((IMessage)new ConveyorButtonInteractMessage(this.upgrade.getPos(), id, this.upgrade.getSide(), compound));
    }
    
    public List<IFilter.GhostSlot> getGhostSlots() {
        return this.ghostSlots;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    static {
        BG_TEXTURE = new ResourceLocation("industrialforegoing", "textures/gui/conveyor.png");
    }
}
