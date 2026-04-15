// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom.components;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.ICustomGuiComponent;
import java.util.Arrays;
import noppes.npcs.api.wrapper.gui.CustomGuiScrollWrapper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import noppes.npcs.client.gui.custom.GuiCustom;
import noppes.npcs.client.gui.custom.interfaces.IClickListener;
import noppes.npcs.client.gui.custom.interfaces.IDataHolder;
import noppes.npcs.client.gui.util.GuiCustomScroll;

public class CustomGuiScrollComponent extends GuiCustomScroll implements IDataHolder, IClickListener
{
    GuiCustom parent;
    String[] hoverText;
    public boolean multiSelect;
    
    public CustomGuiScrollComponent(final Minecraft mc, final GuiScreen parent, final int id) {
        super(parent, id);
        this.multiSelect = false;
        this.field_146297_k = mc;
        this.field_146289_q = mc.field_71466_p;
    }
    
    public CustomGuiScrollComponent(final Minecraft mc, final GuiScreen parent, final int id, final boolean multiSelect) {
        super(parent, id, multiSelect);
        this.multiSelect = false;
        this.field_146297_k = mc;
        this.field_146289_q = mc.field_71466_p;
        this.multiSelect = multiSelect;
    }
    
    public void setParent(final GuiCustom parent) {
        this.parent = parent;
    }
    
    public int getID() {
        return this.id;
    }
    
    public void onRender(final Minecraft mc, final int mouseX, final int mouseY, final int mouseWheel, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, (float)this.id);
        final boolean hovered = mouseX >= this.guiLeft && mouseY >= this.guiTop && mouseX < this.guiLeft + this.getXSize() && mouseY < this.guiTop + this.getYSize();
        super.drawScreen(mouseX, mouseY, partialTicks, mouseWheel);
        if (hovered && this.hoverText != null && this.hoverText.length > 0) {
            this.parent.hoverText = this.hoverText;
        }
        GlStateManager.func_179121_F();
    }
    
    @Override
    public boolean mouseClicked(final GuiCustom gui, final int mouseX, final int mouseY, final int mouseButton) {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        return this.isMouseOver(mouseX, mouseY);
    }
    
    public void fromComponent(final CustomGuiScrollWrapper component) {
        this.guiLeft = GuiCustom.guiLeft + component.getPosX();
        this.guiTop = GuiCustom.guiTop + component.getPosY();
        this.setSize(component.getWidth(), component.getHeight());
        this.setUnsortedList(Arrays.asList(component.getList()));
        if (component.getDefaultSelection() >= 0) {
            final int defaultSelect = component.getDefaultSelection();
            if (defaultSelect < this.getList().size()) {
                this.selected = defaultSelect;
            }
        }
        if (component.hasHoverText()) {
            this.hoverText = component.getHoverText();
        }
    }
    
    public ICustomGuiComponent toComponent() {
        final CustomGuiScrollWrapper component = new CustomGuiScrollWrapper(this.id, this.guiLeft - GuiCustom.guiLeft, this.guiTop - GuiCustom.guiTop, this.field_146294_l, this.field_146295_m, this.getList().toArray(new String[0]));
        component.setHoverText(this.hoverText);
        return component;
    }
    
    @Override
    public NBTTagCompound toNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74768_a("id", this.id);
        if (!this.getSelectedList().isEmpty()) {
            final NBTTagList tagList = new NBTTagList();
            for (final String s : this.getSelectedList()) {
                tagList.func_74742_a((NBTBase)new NBTTagString(s));
            }
            nbt.func_74782_a("selectedList", (NBTBase)tagList);
        }
        else if (this.getSelected() != null && !this.getSelected().isEmpty()) {
            nbt.func_74778_a("selected", this.getSelected());
        }
        else {
            nbt.func_74778_a("selected", "Null");
        }
        return nbt;
    }
}
