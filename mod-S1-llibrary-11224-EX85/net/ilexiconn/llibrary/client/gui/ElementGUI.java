// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui;

import com.google.common.collect.Lists;
import net.minecraft.client.gui.ScaledResolution;
import net.ilexiconn.llibrary.client.ClientProxy;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.Gui;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import net.ilexiconn.llibrary.client.gui.element.Element;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.client.gui.element.IElementGUI;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public abstract class ElementGUI extends GuiScreen implements IElementGUI
{
    private final Object elementLock;
    private final List<Element> elements;
    private Element currentlyClicking;
    
    public ElementGUI() {
        this.elementLock = new Object();
        this.elements = new ArrayList<Element>();
    }
    
    protected abstract void initElements();
    
    public void addElement(final Element element) {
        synchronized (this.elementLock) {
            this.elements.add(element);
        }
        element.init();
    }
    
    public void addElements(final Collection<Element> elements) {
        elements.forEach(this::addElement);
    }
    
    public void removeElement(final Element element) {
        synchronized (this.elementLock) {
            this.elements.remove(element);
            element.dispose();
        }
    }
    
    public void clearElements() {
        synchronized (this.elementLock) {
            this.elements.forEach(Element::dispose);
            this.elements.clear();
        }
    }
    
    public void sendElementToFront(final Element element) {
        if (this.elements.contains(element)) {
            synchronized (this.elementLock) {
                this.elements.remove(element);
                this.elements.add(element);
            }
        }
    }
    
    public void sendElementToBack(final Element element) {
        if (this.elements.contains(element)) {
            synchronized (this.elementLock) {
                this.elements.remove(element);
                this.elements.add(0, element);
            }
        }
    }
    
    public boolean isElementOnTop(final Element element) {
        final float mouseX = this.getPreciseMouseX();
        final float mouseY = this.getPreciseMouseY();
        synchronized (this.elementLock) {
            final List<Element> elements = this.getPostOrderElements();
            for (final Element e : elements) {
                if (e.isVisible() && mouseX >= e.getPosX() && mouseY >= e.getPosY() && mouseX < e.getPosX() + e.getWidth() && mouseY < e.getPosY() + e.getHeight()) {
                    return element == e || (element.getParent() != null && element.getParent() == e);
                }
            }
        }
        return false;
    }
    
    public void playClickSound() {
        this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146297_k.field_71466_p;
    }
    
    public TextureManager getTextureManager() {
        return this.field_146297_k.func_110434_K();
    }
    
    public int getHeight() {
        return this.field_146295_m;
    }
    
    public int getWidth() {
        return this.field_146294_l;
    }
    
    public void func_73866_w_() {
        this.initElements();
    }
    
    public void func_73876_c() {
        this.getPostOrderElements().forEach(Element::update);
    }
    
    public abstract void drawScreen(final float p0, final float p1, final float p2);
    
    public final void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, LLibrary.CONFIG.getTertiaryColor());
        final float preciseMouseX = this.getPreciseMouseX();
        final float preciseMouseY = this.getPreciseMouseY();
        this.drawScreen(preciseMouseX, preciseMouseY, partialTicks);
        synchronized (this.elementLock) {
            final Element element;
            this.elements.forEach(element -> this.renderElement(element, preciseMouseX, preciseMouseY, partialTicks));
        }
        final int scrollAmount = Mouse.getDWheel();
        if (scrollAmount != 0) {
            for (final Element element : this.getPostOrderElements()) {
                if (element.isVisible() && element.isEnabled() && element.mouseScrolled(preciseMouseX, preciseMouseY, scrollAmount)) {
                    return;
                }
            }
        }
    }
    
    protected void renderElement(final Element element, final float mouseX, final float mouseY, final float partialTicks) {
        if (element.isVisible()) {
            element.renderChildren(mouseX, mouseY, partialTicks);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final float preciseMouseX = this.getPreciseMouseX();
        final float preciseMouseY = this.getPreciseMouseY();
        synchronized (this.elementLock) {
            final List<Element> elements = this.getPostOrderElements();
            for (final Element element : elements) {
                if (element.isVisible() && element.isEnabled() && element.mouseClicked(preciseMouseX, preciseMouseY, mouseButton)) {
                    this.currentlyClicking = element;
                    break;
                }
            }
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        final float preciseMouseX = this.getPreciseMouseX();
        final float preciseMouseY = this.getPreciseMouseY();
        synchronized (this.elementLock) {
            final List<Element> elements = this.getPostOrderElements();
            for (final Element element : elements) {
                if (element.isVisible() && element.isEnabled() && this.currentlyClicking == element && element.mouseDragged(preciseMouseX, preciseMouseY, clickedMouseButton, timeSinceLastClick)) {
                    break;
                }
            }
        }
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        final float preciseMouseX = this.getPreciseMouseX();
        final float preciseMouseY = this.getPreciseMouseY();
        synchronized (this.elementLock) {
            final List<Element> elements = this.getPostOrderElements();
            for (final Element element : elements) {
                if (element.isVisible() && element.isEnabled() && this.currentlyClicking == element && element.mouseReleased(preciseMouseX, preciseMouseY, state)) {
                    break;
                }
            }
        }
        super.func_146286_b(mouseX, mouseY, state);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        synchronized (this.elementLock) {
            final List<Element> elements = this.getPostOrderElements();
            for (final Element element : elements) {
                if (element.isVisible() && element.isEnabled() && element.keyPressed(typedChar, keyCode)) {
                    break;
                }
            }
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    public void func_146281_b() {
        this.clearElements();
    }
    
    public float getPreciseMouseX() {
        final ScaledResolution scaledResolution = new ScaledResolution(ClientProxy.MINECRAFT);
        return Mouse.getX() / (float)scaledResolution.func_78325_e();
    }
    
    public float getPreciseMouseY() {
        return this.field_146295_m - Mouse.getY() * (float)this.field_146295_m / this.field_146297_k.field_71440_d - 1.0f;
    }
    
    public Object getElementLock() {
        return this.elementLock;
    }
    
    public List<Element> getPostOrderElements() {
        final List<Element> result = new ArrayList<Element>();
        this.traverseRecursively(this.elements, result);
        return Lists.reverse((List)result);
    }
    
    public List<Element> getPreOrderElements() {
        final List<Element> result = new ArrayList<Element>();
        this.traverseRecursively(this.elements, result);
        return result;
    }
    
    private void traverseRecursively(final List<Element> in, final List<Element> out) {
        for (final Element element : in) {
            out.add(element);
            this.traverseRecursively(element.getChildren(), out);
        }
    }
}
