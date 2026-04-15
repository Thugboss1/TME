// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.controllers.CustomGuiController;
import noppes.npcs.api.wrapper.PlayerWrapper;
import noppes.npcs.api.entity.IPlayer;
import java.util.Iterator;
import noppes.npcs.api.gui.IScroll;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.gui.ITexturedRect;
import noppes.npcs.api.gui.ITextField;
import noppes.npcs.api.gui.ILabel;
import noppes.npcs.api.gui.IButton;
import java.util.ArrayList;
import noppes.npcs.api.gui.IItemSlot;
import noppes.npcs.api.gui.ICustomGuiComponent;
import java.util.List;
import noppes.npcs.controllers.ScriptContainer;
import noppes.npcs.api.gui.ICustomGui;

public class CustomGuiWrapper implements ICustomGui
{
    int id;
    int width;
    int height;
    int playerInvX;
    int playerInvY;
    boolean pauseGame;
    boolean showPlayerInv;
    String backgroundTexture;
    ScriptContainer scriptHandler;
    List<ICustomGuiComponent> components;
    List<IItemSlot> slots;
    
    public CustomGuiWrapper() {
        this.backgroundTexture = "";
        this.components = new ArrayList<ICustomGuiComponent>();
        this.slots = new ArrayList<IItemSlot>();
    }
    
    public CustomGuiWrapper(final int id, final int width, final int height, final boolean pauseGame) {
        this.backgroundTexture = "";
        this.components = new ArrayList<ICustomGuiComponent>();
        this.slots = new ArrayList<IItemSlot>();
        this.id = id;
        this.width = width;
        this.height = height;
        this.pauseGame = pauseGame;
        this.scriptHandler = ScriptContainer.Current;
    }
    
    @Override
    public int getID() {
        return this.id;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public List<ICustomGuiComponent> getComponents() {
        return this.components;
    }
    
    @Override
    public List<IItemSlot> getSlots() {
        return this.slots;
    }
    
    public ScriptContainer getScriptHandler() {
        return this.scriptHandler;
    }
    
    @Override
    public void setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void setDoesPauseGame(final boolean pauseGame) {
        this.pauseGame = pauseGame;
    }
    
    public boolean getDoesPauseGame() {
        return this.pauseGame;
    }
    
    @Override
    public void setBackgroundTexture(final String resourceLocation) {
        this.backgroundTexture = resourceLocation;
    }
    
    public String getBackgroundTexture() {
        return this.backgroundTexture;
    }
    
    @Override
    public IButton addButton(final int id, final String label, final int x, final int y) {
        final CustomGuiButtonWrapper component = new CustomGuiButtonWrapper(id, label, x, y);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public IButton addButton(final int id, final String label, final int x, final int y, final int width, final int height) {
        final CustomGuiButtonWrapper component = new CustomGuiButtonWrapper(id, label, x, y, width, height);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public IButton addTexturedButton(final int id, final String label, final int x, final int y, final int width, final int height, final String texture) {
        final CustomGuiButtonWrapper component = new CustomGuiButtonWrapper(id, label, x, y, width, height, texture);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public IButton addTexturedButton(final int id, final String label, final int x, final int y, final int width, final int height, final String texture, final int textureX, final int textureY) {
        final CustomGuiButtonWrapper component = new CustomGuiButtonWrapper(id, label, x, y, width, height, texture, textureX, textureY);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public ILabel addLabel(final int id, final String label, final int x, final int y, final int width, final int height) {
        final CustomGuiLabelWrapper component = new CustomGuiLabelWrapper(id, label, x, y, width, height);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public ILabel addLabel(final int id, final String label, final int x, final int y, final int width, final int height, final int color) {
        final CustomGuiLabelWrapper component = new CustomGuiLabelWrapper(id, label, x, y, width, height, color);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public ITextField addTextField(final int id, final int x, final int y, final int width, final int height) {
        final CustomGuiTextFieldWrapper component = new CustomGuiTextFieldWrapper(id, x, y, width, height);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public ITexturedRect addTexturedRect(final int id, final String texture, final int x, final int y, final int width, final int height) {
        final CustomGuiTexturedRectWrapper component = new CustomGuiTexturedRectWrapper(id, texture, x, y, width, height);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public ITexturedRect addTexturedRect(final int id, final String texture, final int x, final int y, final int width, final int height, final int textureX, final int textureY) {
        final CustomGuiTexturedRectWrapper component = new CustomGuiTexturedRectWrapper(id, texture, x, y, width, height, textureX, textureY);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public IItemSlot addItemSlot(final int x, final int y) {
        final CustomGuiItemSlotWrapper slot = new CustomGuiItemSlotWrapper(x, y);
        this.slots.add(slot);
        return this.slots.get(this.slots.size() - 1);
    }
    
    @Override
    public IItemSlot addItemSlot(final int x, final int y, final IItemStack stack) {
        final CustomGuiItemSlotWrapper slot = new CustomGuiItemSlotWrapper(x, y, stack);
        this.slots.add(slot);
        return this.slots.get(this.slots.size() - 1);
    }
    
    @Override
    public IScroll addScroll(final int id, final int x, final int y, final int width, final int height, final String[] list) {
        final CustomGuiScrollWrapper component = new CustomGuiScrollWrapper(id, x, y, width, height, list);
        this.components.add(component);
        return this.components.get(this.components.size() - 1);
    }
    
    @Override
    public void showPlayerInventory(final int x, final int y) {
        this.showPlayerInv = true;
        this.playerInvX = x;
        this.playerInvY = y;
    }
    
    @Override
    public ICustomGuiComponent getComponent(final int componentID) {
        for (final ICustomGuiComponent component : this.components) {
            if (component.getID() == componentID) {
                return component;
            }
        }
        return null;
    }
    
    @Override
    public void removeComponent(final int componentID) {
        for (int i = 0; i < this.components.size(); ++i) {
            if (this.components.get(i).getID() == componentID) {
                this.components.remove(i);
                return;
            }
        }
    }
    
    @Override
    public void updateComponent(final ICustomGuiComponent component) {
        for (int i = 0; i < this.components.size(); ++i) {
            final ICustomGuiComponent c = this.components.get(i);
            if (c.getID() == component.getID()) {
                this.components.set(i, component);
                return;
            }
        }
    }
    
    @Override
    public void update(final IPlayer player) {
        CustomGuiController.updateGui((PlayerWrapper)player, this);
    }
    
    public boolean getShowPlayerInv() {
        return this.showPlayerInv;
    }
    
    public int getPlayerInvX() {
        return this.playerInvX;
    }
    
    public int getPlayerInvY() {
        return this.playerInvY;
    }
    
    public ICustomGui fromNBT(final NBTTagCompound tag) {
        this.id = tag.func_74762_e("id");
        this.width = tag.func_74759_k("size")[0];
        this.height = tag.func_74759_k("size")[1];
        this.pauseGame = tag.func_74767_n("pause");
        this.backgroundTexture = tag.func_74779_i("bgTexture");
        final List<ICustomGuiComponent> components = new ArrayList<ICustomGuiComponent>();
        NBTTagList list = tag.func_150295_c("components", 10);
        for (final NBTBase b : list) {
            final CustomGuiComponentWrapper component = CustomGuiComponentWrapper.createFromNBT((NBTTagCompound)b);
            components.add(component);
        }
        this.components = components;
        final List<IItemSlot> slots = new ArrayList<IItemSlot>();
        list = tag.func_150295_c("slots", 10);
        for (final NBTBase b2 : list) {
            final CustomGuiItemSlotWrapper component2 = (CustomGuiItemSlotWrapper)CustomGuiComponentWrapper.createFromNBT((NBTTagCompound)b2);
            slots.add(component2);
        }
        this.slots = slots;
        this.showPlayerInv = tag.func_74767_n("showPlayerInv");
        if (this.showPlayerInv) {
            this.playerInvX = tag.func_74759_k("pInvPos")[0];
            this.playerInvY = tag.func_74759_k("pInvPos")[1];
        }
        return this;
    }
    
    public NBTTagCompound toNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("id", this.id);
        tag.func_74783_a("size", new int[] { this.width, this.height });
        tag.func_74757_a("pause", this.pauseGame);
        tag.func_74778_a("bgTexture", this.backgroundTexture);
        NBTTagList list = new NBTTagList();
        for (final ICustomGuiComponent c : this.components) {
            list.func_74742_a((NBTBase)((CustomGuiComponentWrapper)c).toNBT(new NBTTagCompound()));
        }
        tag.func_74782_a("components", (NBTBase)list);
        list = new NBTTagList();
        for (final ICustomGuiComponent c : this.slots) {
            list.func_74742_a((NBTBase)((CustomGuiComponentWrapper)c).toNBT(new NBTTagCompound()));
        }
        tag.func_74782_a("slots", (NBTBase)list);
        tag.func_74757_a("showPlayerInv", this.showPlayerInv);
        if (this.showPlayerInv) {
            tag.func_74783_a("pInvPos", new int[] { this.playerInvX, this.playerInvY });
        }
        return tag;
    }
}
