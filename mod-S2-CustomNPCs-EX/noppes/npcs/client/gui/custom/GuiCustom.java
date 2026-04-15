// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import net.minecraft.inventory.Slot;
import java.io.IOException;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.custom.components.CustomGuiScrollComponent;
import noppes.npcs.api.wrapper.gui.CustomGuiScrollWrapper;
import noppes.npcs.client.gui.custom.components.CustomGuiTexturedRect;
import noppes.npcs.api.wrapper.gui.CustomGuiTexturedRectWrapper;
import noppes.npcs.client.gui.custom.components.CustomGuiTextField;
import noppes.npcs.api.wrapper.gui.CustomGuiTextFieldWrapper;
import noppes.npcs.client.gui.custom.components.CustomGuiLabel;
import noppes.npcs.api.wrapper.gui.CustomGuiLabelWrapper;
import noppes.npcs.client.gui.custom.components.CustomGuiButton;
import noppes.npcs.api.wrapper.gui.CustomGuiButtonWrapper;
import noppes.npcs.api.wrapper.gui.CustomGuiComponentWrapper;
import java.util.Arrays;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiTextField;
import java.util.Iterator;
import noppes.npcs.api.gui.ICustomGuiComponent;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.inventory.Container;
import noppes.npcs.containers.ContainerCustomGui;
import noppes.npcs.client.gui.custom.interfaces.IDataHolder;
import noppes.npcs.client.gui.custom.interfaces.IKeyListener;
import noppes.npcs.client.gui.custom.interfaces.IClickListener;
import java.util.List;
import noppes.npcs.client.gui.custom.interfaces.IGuiComponent;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiCustom extends GuiContainer implements ICustomScrollListener, IGuiData
{
    CustomGuiWrapper gui;
    int field_146999_f;
    int field_147000_g;
    public static int guiLeft;
    public static int guiTop;
    ResourceLocation background;
    public String[] hoverText;
    Map<Integer, IGuiComponent> components;
    List<IClickListener> clickListeners;
    List<IKeyListener> keyListeners;
    List<IDataHolder> dataHolders;
    
    public GuiCustom(final ContainerCustomGui container) {
        super((Container)container);
        this.components = new HashMap<Integer, IGuiComponent>();
        this.clickListeners = new ArrayList<IClickListener>();
        this.keyListeners = new ArrayList<IKeyListener>();
        this.dataHolders = new ArrayList<IDataHolder>();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.gui != null) {
            GuiCustom.guiLeft = (this.field_146294_l - this.field_146999_f) / 2;
            GuiCustom.guiTop = (this.field_146295_m - this.field_147000_g) / 2;
            this.components.clear();
            this.clickListeners.clear();
            this.keyListeners.clear();
            this.dataHolders.clear();
            for (final ICustomGuiComponent c : this.gui.getComponents()) {
                this.addComponent(c);
            }
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        for (final IDataHolder component : this.dataHolders) {
            if (component instanceof GuiTextField) {
                ((GuiTextField)component).func_146178_a();
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.hoverText = null;
        this.func_146276_q_();
        if (this.background != null) {
            this.drawBackgroundTexture();
        }
        for (final IGuiComponent component : this.components.values()) {
            component.onRender(this.field_146297_k, mouseX, mouseY, Mouse.getDWheel(), partialTicks);
        }
        if (this.hoverText != null) {
            this.func_146283_a((List)Arrays.asList(this.hoverText), mouseX, mouseY);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
    }
    
    void drawBackgroundTexture() {
        this.field_146297_k.func_110434_K().func_110577_a(this.background);
        this.func_73729_b(GuiCustom.guiLeft, GuiCustom.guiTop, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    private void addComponent(final ICustomGuiComponent component) {
        final CustomGuiComponentWrapper c = (CustomGuiComponentWrapper)component;
        switch (c.getType()) {
            case 0: {
                final CustomGuiButton button = CustomGuiButton.fromComponent((CustomGuiButtonWrapper)component);
                button.setParent(this);
                this.components.put(button.getID(), button);
                this.addClickListener(button);
                break;
            }
            case 1: {
                final CustomGuiLabel lbl = CustomGuiLabel.fromComponent((CustomGuiLabelWrapper)component);
                lbl.setParent(this);
                this.components.put(lbl.getID(), lbl);
                break;
            }
            case 3: {
                final CustomGuiTextField textField = CustomGuiTextField.fromComponent((CustomGuiTextFieldWrapper)component);
                textField.setParent(this);
                this.components.put(textField.field_175208_g, textField);
                this.addDataHolder(textField);
                this.addClickListener(textField);
                this.addKeyListener(textField);
                break;
            }
            case 2: {
                final CustomGuiTexturedRect rect = CustomGuiTexturedRect.fromComponent((CustomGuiTexturedRectWrapper)component);
                rect.setParent(this);
                this.components.put(rect.getID(), rect);
                break;
            }
            case 4: {
                final CustomGuiScrollComponent scroll = new CustomGuiScrollComponent(this.field_146297_k, (GuiScreen)this, component.getID(), ((CustomGuiScrollWrapper)component).isMultiSelect());
                scroll.fromComponent((CustomGuiScrollWrapper)component);
                scroll.setParent(this);
                this.components.put(scroll.getID(), scroll);
                this.addDataHolder(scroll);
                this.addClickListener(scroll);
                break;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        Client.sendData(EnumPacketServer.CustomGuiButton, this.updateGui().toNBT(), button.field_146127_k);
    }
    
    public void buttonClick(final CustomGuiButton button) {
        Client.sendData(EnumPacketServer.CustomGuiButton, this.updateGui().toNBT(), button.field_146127_k);
    }
    
    public void slotChange(final Slot slot) {
        Client.sendData(EnumPacketServer.CustomGuiSlotChange, this.updateGui().toNBT(), slot.field_75222_d);
    }
    
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        Client.sendData(EnumPacketServer.CustomGuiScrollClick, this.updateGui().toNBT(), scroll.id, scroll.selected, this.getScrollSelection((CustomGuiScrollComponent)scroll), false);
    }
    
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
        Client.sendData(EnumPacketServer.CustomGuiScrollClick, this.updateGui().toNBT(), scroll.id, scroll.selected, this.getScrollSelection((CustomGuiScrollComponent)scroll), true);
    }
    
    public void func_146281_b() {
        if (this.gui != null) {
            Client.sendData(EnumPacketServer.CustomGuiClose, this.updateGui().toNBT());
        }
        super.func_146281_b();
    }
    
    CustomGuiWrapper updateGui() {
        for (final IDataHolder component : this.dataHolders) {
            this.gui.updateComponent(component.toComponent());
        }
        return this.gui;
    }
    
    NBTTagCompound getScrollSelection(final CustomGuiScrollComponent scroll) {
        final NBTTagList list = new NBTTagList();
        if (scroll.multiSelect) {
            for (final String s : scroll.getSelectedList()) {
                list.func_74742_a((NBTBase)new NBTTagString(s));
            }
        }
        else {
            list.func_74742_a((NBTBase)new NBTTagString(scroll.getSelected()));
        }
        final NBTTagCompound selection = new NBTTagCompound();
        selection.func_74782_a("selection", (NBTBase)list);
        return selection;
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        for (final IKeyListener listener : this.keyListeners) {
            listener.keyTyped(typedChar, keyCode);
        }
        if (this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyCode)) {
            return;
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        for (final IClickListener listener : this.clickListeners) {
            listener.mouseClicked(this, mouseX, mouseY, mouseButton);
        }
    }
    
    public boolean func_73868_f() {
        return this.gui == null || this.gui.getDoesPauseGame();
    }
    
    public void addDataHolder(final IDataHolder component) {
        this.dataHolders.add(component);
    }
    
    public void addKeyListener(final IKeyListener component) {
        this.keyListeners.add(component);
    }
    
    public void addClickListener(final IClickListener component) {
        this.clickListeners.add(component);
    }
    
    public void setGuiData(final NBTTagCompound compound) {
        final Minecraft mc = Minecraft.func_71410_x();
        final CustomGuiWrapper gui = (CustomGuiWrapper)new CustomGuiWrapper().fromNBT(compound);
        ((ContainerCustomGui)this.field_147002_h).setGui(gui, (EntityPlayer)mc.field_71439_g);
        this.gui = gui;
        this.field_146999_f = gui.getWidth();
        this.field_147000_g = gui.getHeight();
        if (!gui.getBackgroundTexture().isEmpty()) {
            this.background = new ResourceLocation(gui.getBackgroundTexture());
        }
        this.func_73866_w_();
    }
}
