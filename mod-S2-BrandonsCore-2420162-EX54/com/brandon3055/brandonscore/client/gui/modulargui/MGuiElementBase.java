// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import scala.Function1;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import javax.annotation.Nonnull;
import com.brandon3055.brandonscore.utils.DataUtils;
import java.util.Collections;
import javax.annotation.Nullable;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventDispatcher;
import java.util.Collection;
import java.security.InvalidParameterException;
import java.util.Iterator;
import java.util.ArrayList;
import codechicken.lib.vec.Vector3;
import java.util.function.BiFunction;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.HoverTextSupplier;
import java.util.function.Consumer;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.BCFontRenderer;
import net.minecraft.client.Minecraft;
import java.util.LinkedList;
import java.util.function.Supplier;
import java.util.List;
import java.awt.Rectangle;
import java.awt.Insets;
import java.awt.Point;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IMouseOver;

public class MGuiElementBase<E extends MGuiElementBase<E>> implements IMouseOver
{
    protected static final ResourceLocation WIDGETS_TEXTURES;
    private int xPos;
    private int yPos;
    private int lastTickXPos;
    private int lastTickYPos;
    private int animFrameX;
    private int animFrameY;
    private int animTranslateX;
    private int animTranslateY;
    private int animSpeed;
    private int xSize;
    private int ySize;
    private Point parentRelPos;
    private Point parentInsetRelPos;
    private Insets insets;
    private boolean enabled;
    private boolean elementInitialized;
    private Rectangle insetRectangle;
    private List<String> groups;
    private MGuiElementBase parentElement;
    private Supplier<Boolean> enabledCallback;
    private Rectangle rectangle;
    protected int hoverTime;
    protected int hoverTextDelay;
    protected IDrawCallback preDrawCallback;
    protected IDrawCallback postDrawCallback;
    protected String id;
    protected boolean boundless;
    protected boolean drawHoverText;
    protected boolean capturesClicks;
    protected boolean frameAnimation;
    protected boolean disableOnRemove;
    protected boolean animatedTranslating;
    protected List<MGuiElementBase> toRemove;
    protected List<MGuiElementBase> boundSizeElements;
    protected List<MGuiElementBase> boundInsetSizeElements;
    protected LinkedList<MGuiElementBase> childElements;
    public int screenWidth;
    public int screenHeight;
    public int displayZLevel;
    public double zOffset;
    public Object linkedObject;
    public boolean reportXSizeChange;
    public boolean reportYSizeChange;
    public boolean consumeHoverOverlay;
    public Minecraft mc;
    public IModularGui modularGui;
    public BCFontRenderer fontRenderer;
    protected Consumer<E> onReload;
    protected Consumer<E> onInit;
    protected HoverTextSupplier<?, E> hoverText;
    protected BiFunction<E, Integer, Integer> xPosModifier;
    protected BiFunction<E, Integer, Integer> yPosModifier;
    protected BiFunction<E, Integer, Integer> xSizeModifier;
    protected BiFunction<E, Integer, Integer> ySizeModifier;
    private Vector3 colourRatio;
    
    public MGuiElementBase() {
        this.insets = new Insets(0, 0, 0, 0);
        this.enabled = true;
        this.elementInitialized = false;
        this.insetRectangle = new Rectangle();
        this.groups = new ArrayList<String>();
        this.parentElement = null;
        this.enabledCallback = null;
        this.rectangle = new Rectangle();
        this.hoverTime = 0;
        this.hoverTextDelay = 0;
        this.preDrawCallback = null;
        this.postDrawCallback = null;
        this.id = "";
        this.boundless = false;
        this.drawHoverText = false;
        this.capturesClicks = false;
        this.frameAnimation = false;
        this.disableOnRemove = false;
        this.animatedTranslating = false;
        this.toRemove = new ArrayList<MGuiElementBase>();
        this.boundSizeElements = new ArrayList<MGuiElementBase>();
        this.boundInsetSizeElements = new ArrayList<MGuiElementBase>();
        this.childElements = new LinkedList<MGuiElementBase>();
        this.displayZLevel = 0;
        this.zOffset = 0.0;
        this.linkedObject = null;
        this.reportXSizeChange = false;
        this.reportYSizeChange = false;
        this.consumeHoverOverlay = false;
        this.mc = Minecraft.func_71410_x();
        this.fontRenderer = BCFontRenderer.convert(this.mc.field_71466_p);
        this.onReload = null;
        this.onInit = null;
        this.hoverText = null;
        this.xPosModifier = null;
        this.yPosModifier = null;
        this.xSizeModifier = null;
        this.ySizeModifier = null;
        this.colourRatio = new Vector3();
    }
    
    public MGuiElementBase(final int xPos, final int yPos) {
        this.insets = new Insets(0, 0, 0, 0);
        this.enabled = true;
        this.elementInitialized = false;
        this.insetRectangle = new Rectangle();
        this.groups = new ArrayList<String>();
        this.parentElement = null;
        this.enabledCallback = null;
        this.rectangle = new Rectangle();
        this.hoverTime = 0;
        this.hoverTextDelay = 0;
        this.preDrawCallback = null;
        this.postDrawCallback = null;
        this.id = "";
        this.boundless = false;
        this.drawHoverText = false;
        this.capturesClicks = false;
        this.frameAnimation = false;
        this.disableOnRemove = false;
        this.animatedTranslating = false;
        this.toRemove = new ArrayList<MGuiElementBase>();
        this.boundSizeElements = new ArrayList<MGuiElementBase>();
        this.boundInsetSizeElements = new ArrayList<MGuiElementBase>();
        this.childElements = new LinkedList<MGuiElementBase>();
        this.displayZLevel = 0;
        this.zOffset = 0.0;
        this.linkedObject = null;
        this.reportXSizeChange = false;
        this.reportYSizeChange = false;
        this.consumeHoverOverlay = false;
        this.mc = Minecraft.func_71410_x();
        this.fontRenderer = BCFontRenderer.convert(this.mc.field_71466_p);
        this.onReload = null;
        this.onInit = null;
        this.hoverText = null;
        this.xPosModifier = null;
        this.yPosModifier = null;
        this.xSizeModifier = null;
        this.ySizeModifier = null;
        this.colourRatio = new Vector3();
        this.setPos(xPos, yPos);
    }
    
    public MGuiElementBase(final int xPos, final int yPos, final int xSize, final int ySize) {
        this(xPos, yPos);
        this.setSize(xSize, ySize);
    }
    
    public void addChildElements() {
        if (this.elementInitialized) {
            throw new RuntimeException("MGuiElementBase.addChildElements was fired but child elements have already been added!");
        }
        if (this.onInit != null) {
            this.onInit.accept((E)this);
        }
        this.elementInitialized = true;
    }
    
    public void reloadElement() {
        if (this.onReload != null) {
            this.onReload.accept((E)this);
        }
        for (final MGuiElementBase element : this.childElements) {
            element.reloadElement();
        }
    }
    
    @Deprecated
    public E addReloadCallback(final Consumer<E> callBack) {
        this.onReload = ((this.onReload != null) ? this.onReload.andThen(callBack) : callBack);
        return (E)this;
    }
    
    @Deprecated
    public E addAndFireReloadCallback(final Consumer<E> callBack) {
        (this.onReload = ((this.onReload != null) ? this.onReload.andThen(callBack) : callBack)).accept((E)this);
        return (E)this;
    }
    
    public E onReload(final Consumer<E> callBack) {
        return this.onReload(callBack, true);
    }
    
    public E onReload(final Consumer<E> callBack, final boolean callNow) {
        this.onReload = ((this.onReload != null) ? this.onReload.andThen(callBack) : callBack);
        if (callNow) {
            this.onReload.accept((E)this);
        }
        return (E)this;
    }
    
    public E addInitCallback(final Consumer<E> callBack) {
        this.onInit = ((this.onInit != null) ? this.onInit.andThen(callBack) : callBack);
        return (E)this;
    }
    
    public <C extends MGuiElementBase> C addChild(final C child) {
        if (child == this) {
            throw new InvalidParameterException("Attempted to add element to itself as a child element.");
        }
        if (this.childElements.contains(child)) {
            return child;
        }
        this.childElements.add(child);
        this.onChildAdded(child);
        return child;
    }
    
    public <C extends MGuiElementBase> C addChildFirst(final C child) {
        if (this.childElements.contains(child)) {
            return child;
        }
        this.childElements.addFirst(child);
        this.onChildAdded(child);
        return child;
    }
    
    public E addChildren(final Collection<? extends MGuiElementBase> elements) {
        this.childElements.addAll(elements);
        for (final MGuiElementBase element : elements) {
            this.onChildAdded(element);
        }
        return (E)this;
    }
    
    protected void onChildAdded(final MGuiElementBase childElement) {
        childElement.applyGeneralElementData(this.modularGui, this.mc, this.screenWidth, this.screenHeight, this.fontRenderer);
        childElement.setParent(this);
        if (!childElement.elementInitialized) {
            childElement.addChildElements();
        }
        childElement.reloadElement();
        this.addDefaultListener(childElement);
    }
    
    protected void addDefaultListener(final MGuiElementBase childElement) {
        if (childElement instanceof IGuiEventDispatcher && ((IGuiEventDispatcher)childElement).getListener() == null) {
            if (this instanceof IGuiEventListener) {
                ((IGuiEventDispatcher)childElement).setListener((IGuiEventListener)this);
            }
            else if (this.modularGui instanceof IGuiEventListener) {
                ((IGuiEventDispatcher)childElement).setListener((IGuiEventListener)this.modularGui);
            }
        }
    }
    
    public <C extends MGuiElementBase> C removeChild(final C child) {
        if (child != null && this.childElements.contains(child)) {
            this.toRemove.add(child);
            if (this.disableOnRemove) {
                child.setEnabled(false);
            }
            return child;
        }
        return null;
    }
    
    public E removeChildByID(final String id) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.id != null && element.id.equals(id)) {
                this.toRemove.add(element);
            }
        }
        return (E)this;
    }
    
    public E removeChildByGroup(final String group) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isInGroup(group)) {
                this.toRemove.add(element);
            }
        }
        return (E)this;
    }
    
    public E setChildIDEnabled(final String id, final boolean enabled) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.id != null && element.id.equals(id)) {
                element.enabled = enabled;
                return (E)this;
            }
        }
        return (E)this;
    }
    
    public E setChildGroupEnabled(final String group, final boolean enabled) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isInGroup(group)) {
                element.enabled = enabled;
            }
        }
        return (E)this;
    }
    
    public E setParent(final MGuiElementBase parent) {
        this.parentElement = parent;
        if (this.parentRelPos != null) {
            this.setRelPos(this.parentRelPos.x, this.parentRelPos.y);
            this.parentRelPos = null;
        }
        if (this.parentInsetRelPos != null) {
            this.setInsetRelPos(this.parentInsetRelPos.x, this.parentInsetRelPos.y);
            this.parentInsetRelPos = null;
        }
        return (E)this;
    }
    
    @Nullable
    public MGuiElementBase getParent() {
        return this.parentElement;
    }
    
    public List<MGuiElementBase> getChildElements() {
        return (List<MGuiElementBase>)Collections.unmodifiableList((List<? extends MGuiElementBase>)this.childElements);
    }
    
    public E addToGroup(final String group) {
        this.groups.add(group);
        return (E)this;
    }
    
    public E removeFromGroup(final String group) {
        if (this.groups.contains(group)) {
            this.groups.remove(group);
        }
        return (E)this;
    }
    
    public E removeFromAllGroups() {
        this.groups.clear();
        return (E)this;
    }
    
    public boolean isInGroup(final String group) {
        return this.groups.contains(group);
    }
    
    public List<String> getGroups() {
        return this.groups;
    }
    
    public List<MGuiElementBase> getChildGroup(final String group) {
        final List<MGuiElementBase> list = new ArrayList<MGuiElementBase>();
        DataUtils.forEachMatch(this.childElements, elementBase -> elementBase.isInGroup(group), list::add);
        return list;
    }
    
    public E setId(@Nonnull final String id) {
        this.id = id;
        return (E)this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public MGuiElementBase findChildById(final String id) {
        return DataUtils.firstMatch(this.childElements, elementBase -> elementBase.getId().equals(id));
    }
    
    public <C extends MGuiElementBase> C findChildById(final String id, final Class<C> clazz) {
        final MGuiElementBase element = DataUtils.firstMatch(this.childElements, elementBase -> elementBase.getId().equals(id) && clazz.isAssignableFrom(elementBase.getClass()));
        return (C)((element == null) ? null : ((C)clazz.cast(element)));
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return GuiHelper.isInRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), mouseX, mouseY) && this.allowMouseOver(this, mouseX, mouseY);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return this.isMouseOver(mouseX, mouseY) && this.capturesClicks;
    }
    
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseReleased(mouseX, mouseY, state)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseInput() {
        final int mouseX = Mouse.getEventX() * this.screenWidth / this.mc.field_71443_c;
        final int mouseY = this.screenHeight - Mouse.getEventY() * this.screenHeight / this.mc.field_71440_d - 1;
        final int scrollDirection = Mouse.getEventDWheel();
        if (scrollDirection != 0) {
            if (this.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                return true;
            }
            for (final MGuiElementBase element : this.childElements) {
                if (element.isEnabled() && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                    return true;
                }
            }
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.handleMouseInput()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean allowMouseOver(final MGuiElementBase elementRequesting, final int mouseX, final int mouseY) {
        return this.getParent() == null || this.getParent().allowMouseOver(this, mouseX, mouseY);
    }
    
    public E setCapturesClicks(final boolean capturesClicks) {
        this.capturesClicks = capturesClicks;
        return (E)this;
    }
    
    protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.keyTyped(typedChar, keyCode)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean onUpdate() {
        if (this.frameAnimation && this.animFrameX == 0 && this.animFrameY == 0) {
            this.frameAnimation = false;
        }
        this.lastTickXPos = this.xPos;
        this.lastTickYPos = this.yPos;
        if (this.frameAnimation) {
            this.frameAnimation = false;
            this.translate(this.animFrameX, this.animFrameY);
            final int n = 0;
            this.animFrameY = n;
            this.animFrameX = n;
            this.frameAnimation = true;
        }
        if (!this.toRemove.isEmpty()) {
            this.childElements.removeAll(this.toRemove);
            this.toRemove.clear();
            return true;
        }
        final int mouseX = Mouse.getX() * this.screenWidth / this.mc.field_71443_c;
        final int mouseY = this.screenHeight - Mouse.getY() * this.screenHeight / this.mc.field_71440_d - 1;
        if (this.isMouseOver(mouseX, mouseY)) {
            ++this.hoverTime;
        }
        else {
            this.hoverTime = 0;
        }
        if (this.animatedTranslating) {
            final int x = MathHelper.func_76125_a(this.animTranslateX, -this.animSpeed, this.animSpeed);
            final int y = MathHelper.func_76125_a(this.animTranslateY, -this.animSpeed, this.animSpeed);
            this.animTranslateX -= x;
            this.animTranslateY -= y;
            this.animateMoveFrames();
            this.translate(x, y);
            if (this.animTranslateX == 0 && this.animTranslateY == 0) {
                this.animatedTranslating = false;
            }
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.onUpdate()) {
                return true;
            }
        }
        return false;
    }
    
    public final void preDraw(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.preDrawCallback != null) {
            this.preDrawCallback.call(minecraft, mouseX, mouseY, partialTicks, this.isMouseOver(mouseX, mouseY));
        }
    }
    
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.frameAnimation) {
            GlStateManager.func_179094_E();
            final double x = (this.lastTickXPos - (double)this.xPos) * partialTicks;
            final double y = (this.lastTickYPos - (double)this.yPos) * partialTicks;
            GlStateManager.func_179137_b(x, y, 0.0);
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled()) {
                element.preDraw(minecraft, mouseX, mouseY, partialTicks);
                element.renderElement(minecraft, mouseX, mouseY, partialTicks);
                element.postDraw(minecraft, mouseX, mouseY, partialTicks);
            }
        }
        if (this.frameAnimation) {
            GlStateManager.func_179121_F();
        }
    }
    
    public final void postDraw(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.postDrawCallback != null) {
            this.postDrawCallback.call(minecraft, mouseX, mouseY, partialTicks, this.isMouseOver(mouseX, mouseY));
        }
    }
    
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        if (this.isHoverTextEnabled() && this.isMouseOver(mouseX, mouseY) && this.hoverTime >= this.hoverTextDelay) {
            final List<String> hoverText = this.getHoverText();
            if (!hoverText.isEmpty()) {
                this.drawHoveringText(hoverText, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
                return true;
            }
        }
        return this.isMouseOver(mouseX, mouseY) && this.consumeHoverOverlay;
    }
    
    public int xPos() {
        return (this.xPosModifier != null) ? this.xPosModifier.apply((E)this, this.xPos) : this.xPos;
    }
    
    public int maxXPos() {
        return this.xPos() + this.xSize();
    }
    
    public int yPos() {
        return (this.yPosModifier != null) ? this.yPosModifier.apply((E)this, this.yPos) : this.yPos;
    }
    
    public int maxYPos() {
        return this.yPos() + this.ySize();
    }
    
    public E translate(final int xAmount, final int yAmount) {
        if (this.frameAnimation) {
            this.animFrameX += xAmount;
            this.animFrameY += yAmount;
            return (E)this;
        }
        this.xPos += xAmount;
        this.yPos += yAmount;
        for (final MGuiElementBase element : this.childElements) {
            element.translate(xAmount, yAmount);
        }
        return (E)this;
    }
    
    public E translateAnim(final int xAmount, final int yAmount, final int speed) {
        this.animTranslateX += xAmount;
        this.animTranslateY += yAmount;
        this.animSpeed = speed;
        this.animatedTranslating = true;
        return (E)this;
    }
    
    @Deprecated
    public E animateMoveFrames() {
        this.frameAnimation = true;
        return (E)this;
    }
    
    public E setXPos(final int x) {
        this.translate(x - this.xPos(), 0);
        return (E)this;
    }
    
    public E setYPos(final int y) {
        this.translate(0, y - this.yPos());
        return (E)this;
    }
    
    public E setPos(final int x, final int y) {
        this.translate(x - this.xPos(), y - this.yPos());
        return (E)this;
    }
    
    public E setPos(final MGuiElementBase element) {
        this.setPos(element.xPos(), element.yPos());
        return (E)this;
    }
    
    public E setRawPos(final int x, final int y) {
        this.xPos = x;
        this.yPos = y;
        return (E)this;
    }
    
    public E setPosModifiers(final BiFunction<E, Integer, Integer> xMod, final BiFunction<E, Integer, Integer> yMod) {
        this.xPosModifier = xMod;
        this.yPosModifier = yMod;
        return (E)this;
    }
    
    public E setXPosMod(final BiFunction<E, Integer, Integer> xMod) {
        this.xPosModifier = xMod;
        return (E)this;
    }
    
    public E setYPosMod(final BiFunction<E, Integer, Integer> yMod) {
        this.yPosModifier = yMod;
        return (E)this;
    }
    
    public E setXPosMod(final Supplier<Integer> xMod) {
        return (E)this.setXPosMod((e, integer) -> xMod.get());
    }
    
    public E setYPosMod(final Supplier<Integer> yMod) {
        return (E)this.setYPosMod((e, integer) -> yMod.get());
    }
    
    public E setRelPos(final int xOffset, final int yOffset) {
        if (this.getParent() == null) {
            this.parentRelPos = new Point(xOffset, yOffset);
        }
        else {
            this.setPos(this.getParent().xPos() + xOffset, this.getParent().yPos() + yOffset);
        }
        return (E)this;
    }
    
    public E setRelPos(@Nonnull final MGuiElementBase relativeTo, final int xOffset, final int yOffset) {
        this.setPos(relativeTo.xPos() + xOffset, relativeTo.yPos() + yOffset);
        return (E)this;
    }
    
    public E setRelPosRight(@Nonnull final MGuiElementBase relativeTo, final int xOffset, final int yOffset) {
        this.setPos(relativeTo.maxXPos() + xOffset, relativeTo.yPos() + yOffset);
        return (E)this;
    }
    
    public E setRelPosBottom(@Nonnull final MGuiElementBase relativeTo, final int xOffset, final int yOffset) {
        this.setPos(relativeTo.xPos() + xOffset, relativeTo.maxYPos() + yOffset);
        return (E)this;
    }
    
    public E setRelPosBottomRight(@Nonnull final MGuiElementBase relativeTo, final int xOffset, final int yOffset) {
        this.setPos(relativeTo.maxXPos() + xOffset, relativeTo.maxYPos() + yOffset);
        return (E)this;
    }
    
    public E setInsetRelPos(final int xOffset, final int yOffset) {
        if (this.getParent() == null) {
            this.parentInsetRelPos = new Point(xOffset, yOffset);
        }
        else {
            this.setPos(this.getParent().getInsetRect().x + xOffset, this.getParent().getInsetRect().y + yOffset);
        }
        return (E)this;
    }
    
    public E normalizePosition() {
        if (this.xPos() < 0) {
            this.setXPos(0);
        }
        if (this.yPos() < 0) {
            this.setYPos(0);
        }
        if (this.maxXPos() > this.screenWidth) {
            this.setXPos(this.screenWidth - this.xSize());
        }
        if (this.maxYPos() > this.screenHeight) {
            this.setYPos(this.screenHeight - this.ySize());
        }
        return (E)this;
    }
    
    public int xSize() {
        return (this.xSizeModifier != null) ? this.xSizeModifier.apply((E)this, this.xSize) : this.xSize;
    }
    
    public int ySize() {
        return (this.ySizeModifier != null) ? this.ySizeModifier.apply((E)this, this.ySize) : this.ySize;
    }
    
    public E setXSize(final int xSize) {
        if (this.animatedTranslating) {
            this.animatedTranslating = false;
            this.translate(this.animTranslateX, this.animTranslateY);
            final int n = 0;
            this.animTranslateX = n;
            this.animTranslateY = n;
        }
        this.xSize = xSize;
        this.boundSizeElements.forEach(elementBase -> elementBase.setXSize(this.xSize()));
        this.boundInsetSizeElements.forEach(elementBase -> elementBase.setXSize(this.getInsetRect().width));
        this.xSizeChanged(this);
        return (E)this;
    }
    
    public E setYSize(final int ySize) {
        if (this.animatedTranslating) {
            this.animatedTranslating = false;
            this.translate(this.animTranslateX, this.animTranslateY);
            final int n = 0;
            this.animTranslateX = n;
            this.animTranslateY = n;
        }
        this.ySize = ySize;
        this.boundSizeElements.forEach(elementBase -> elementBase.setYSize(this.ySize()));
        this.boundInsetSizeElements.forEach(elementBase -> elementBase.setYSize(this.getInsetRect().height));
        this.ySizeChanged(this);
        return (E)this;
    }
    
    public E setSize(final int xSize, final int ySize) {
        this.setXSize(xSize);
        this.setYSize(ySize);
        return (E)this;
    }
    
    public E setSize(final MGuiElementBase element) {
        this.setSize(element.xSize(), element.ySize());
        return (E)this;
    }
    
    public E setSize(final Rectangle rect) {
        this.setSize(rect.width, rect.height);
        return (E)this;
    }
    
    public E addToXSize(final int x) {
        this.setXSize(this.xSize() + x);
        return (E)this;
    }
    
    public E addToYSize(final int y) {
        this.setYSize(this.ySize() + y);
        return (E)this;
    }
    
    public E addToSize(final int x, final int y) {
        this.addToXSize(x);
        this.addToYSize(y);
        return (E)this;
    }
    
    public E bindSize(final MGuiElementBase element, final boolean insetSize) {
        if (insetSize) {
            element.boundInsetSizeElements.add(this);
        }
        else {
            element.boundSizeElements.add(this);
        }
        return (E)this;
    }
    
    public E imposeSize(final MGuiElementBase element, final boolean insetSize) {
        if (insetSize) {
            this.boundInsetSizeElements.add(element);
        }
        else {
            this.boundSizeElements.add(element);
        }
        return (E)this;
    }
    
    public E setSizeModifiers(final BiFunction<E, Integer, Integer> xMod, final BiFunction<E, Integer, Integer> yMod) {
        this.xSizeModifier = xMod;
        this.ySizeModifier = yMod;
        return (E)this;
    }
    
    public E setXSizeMod(final BiFunction<E, Integer, Integer> xMod) {
        this.xSizeModifier = xMod;
        return (E)this;
    }
    
    public E setYSizeMod(final BiFunction<E, Integer, Integer> yMod) {
        this.ySizeModifier = yMod;
        return (E)this;
    }
    
    public E setXSizeMod(final Supplier<Integer> xMod) {
        return (E)this.setXSizeMod((e, integer) -> xMod.get());
    }
    
    public E setYSizeMod(final Supplier<Integer> yMod) {
        return (E)this.setYSizeMod((e, integer) -> yMod.get());
    }
    
    public void xSizeChanged(final MGuiElementBase elementChanged) {
        if (this.getParent() != null) {
            this.getParent().xSizeChanged(this);
        }
    }
    
    public void ySizeChanged(final MGuiElementBase elementChanged) {
        if (this.getParent() != null) {
            this.getParent().ySizeChanged(this);
        }
    }
    
    public E setPosAndSize(final MGuiElementBase element) {
        this.setPos(element);
        this.setSize(element);
        return (E)this;
    }
    
    public E setPosAndSize(final Rectangle rect) {
        this.setPos(rect.x, rect.y);
        this.setSize(rect.width, rect.height);
        return (E)this;
    }
    
    public E setPosAndSize(final int xPos, final int yPos, final int xSize, final int ySize) {
        this.setPos(xPos, yPos);
        this.setSize(xSize, ySize);
        return (E)this;
    }
    
    public Rectangle getRect() {
        this.rectangle.setBounds(this.xPos(), this.yPos(), this.xSize(), this.ySize());
        return this.rectangle;
    }
    
    public Rectangle getEnclosingRect() {
        return this.addBoundsToRect(this.getRect().getBounds());
    }
    
    public Rectangle addBoundsToRect(final Rectangle enclosingRect) {
        if (!this.boundless) {
            final int enRectMaxX = (int)enclosingRect.getMaxX();
            final int enRectMaxY = (int)enclosingRect.getMaxY();
            if (this.getRect().x < enclosingRect.x) {
                enclosingRect.x = this.getRect().x;
                enclosingRect.width = enRectMaxX - enclosingRect.x;
            }
            if (this.getRect().getMaxX() > enRectMaxX) {
                enclosingRect.width = (int)this.getRect().getMaxX() - enclosingRect.x;
            }
            if (this.getRect().y < enclosingRect.y) {
                enclosingRect.y = this.getRect().y;
                enclosingRect.height = enRectMaxY - enclosingRect.y;
            }
            if (this.getRect().getMaxY() > enRectMaxY) {
                enclosingRect.height = (int)this.getRect().getMaxY() - enclosingRect.y;
            }
        }
        for (final MGuiElementBase element : this.childElements) {
            if (!this.toRemove.contains(element) && element.isEnabled()) {
                element.addBoundsToRect(enclosingRect);
            }
        }
        return enclosingRect;
    }
    
    public E setInsets(final Insets insets) {
        this.insets = insets;
        return (E)this;
    }
    
    public E setInsets(final int top, final int left, final int bottom, final int right) {
        this.insets.set(top, left, bottom, right);
        return (E)this;
    }
    
    public Insets getInsets() {
        return this.insets;
    }
    
    public Rectangle getInsetRect() {
        this.insetRectangle.setBounds(this.getRect());
        this.insetRectangle.setLocation(this.xPos() + this.getInsets().left, this.yPos() + this.getInsets().top);
        this.insetRectangle.setSize(this.xSize() - (this.getInsets().left + this.getInsets().right), this.ySize() - (this.getInsets().top + this.getInsets().bottom));
        return this.insetRectangle;
    }
    
    public GuiScreen getScreen() {
        return this.modularGui.getScreen();
    }
    
    public void bindTexture(final ResourceLocation texture) {
        if (this.mc != null) {
            this.mc.func_110434_K().func_110577_a(texture);
        }
    }
    
    public void applyGeneralElementData(final IModularGui modularGui, final Minecraft mc, final int width, final int height, final BCFontRenderer fontRenderer) {
        this.mc = mc;
        this.fontRenderer = fontRenderer;
        this.screenWidth = width;
        this.screenHeight = height;
        this.modularGui = modularGui;
        for (final MGuiElementBase element : this.childElements) {
            element.applyGeneralElementData(modularGui, mc, width, height, fontRenderer);
        }
    }
    
    public void initializeElementData(final MGuiElementBase initializer) {
        this.mc = initializer.mc;
        if (this.mc == null) {
            this.mc = Minecraft.func_71410_x();
        }
        this.fontRenderer = initializer.fontRenderer;
        this.screenWidth = initializer.screenWidth;
        this.screenHeight = initializer.screenHeight;
        this.modularGui = initializer.modularGui;
        for (final MGuiElementBase element : this.childElements) {
            element.applyGeneralElementData(this.modularGui, this.mc, this.screenWidth, this.screenHeight, this.fontRenderer);
        }
    }
    
    public E setLinkedObject(final Object linkedObject) {
        this.linkedObject = linkedObject;
        return (E)this;
    }
    
    public E setEnabled(final boolean enabled) {
        this.enabled = enabled;
        return (E)this;
    }
    
    public E setEnabledCallback(final Supplier<Boolean> enabledCallback) {
        this.enabledCallback = enabledCallback;
        return (E)this;
    }
    
    public boolean isEnabled() {
        return (this.enabledCallback == null) ? this.enabled : this.enabledCallback.get();
    }
    
    public boolean isElementInitialized() {
        return this.elementInitialized;
    }
    
    public int distFromElement(final int x, final int y) {
        if (x >= this.xPos() && x <= this.xPos() + this.xSize() && y >= this.yPos() && y <= this.yPos() + this.ySize()) {
            return 0;
        }
        final int xDist = (x < this.xPos()) ? (this.xPos() - x) : (x - (this.xPos() + this.xSize()));
        final int yDist = (y < this.yPos()) ? (this.yPos() - y) : (y - (this.yPos() + this.ySize()));
        return Math.max(xDist, yDist);
    }
    
    public List<MGuiElementBase> getElementsAtPosition(final int posX, final int posY, final List<MGuiElementBase> list) {
        if (this.isMouseOver(posX, posY)) {
            list.add(this);
        }
        for (final MGuiElementBase element : this.childElements) {
            element.getElementsAtPosition(posX, posY, list);
        }
        return list;
    }
    
    public <C extends MGuiElementBase> List<C> findChildElementsByClass(final Class<C> clazz, final List<C> list) {
        if (clazz.isAssignableFrom(this.getClass())) {
            list.add(clazz.cast(this));
        }
        for (final MGuiElementBase element : this.childElements) {
            element.findChildElementsByClass(clazz, list);
        }
        return list;
    }
    
    public E setPreDrawCallback(final IDrawCallback preDrawCallback) {
        this.preDrawCallback = preDrawCallback;
        return (E)this;
    }
    
    public E setPostDrawCallback(final IDrawCallback postDrawCallback) {
        this.postDrawCallback = postDrawCallback;
        return (E)this;
    }
    
    @Override
    public String toString() {
        return String.format("%s:[x=%s,y=%s,w=%s,h=%s|ix=%s,iy=%s,iw=%s,ih=%s]", this.getClass().getSimpleName(), this.xPos(), this.yPos(), this.xSize(), this.ySize(), this.getInsetRect().x, this.getInsetRect().y, this.getInsetRect().width, this.getInsetRect().height);
    }
    
    public double getRenderZLevel() {
        return this.modularGui.getZLevel() + this.zOffset;
    }
    
    public void drawHorizontalLine(double startX, double endX, final double y, final int color) {
        if (endX < startX) {
            final double i = startX;
            startX = endX;
            endX = i;
        }
        this.drawRect(startX, y, endX + 1.0, y + 1.0, color);
    }
    
    public void drawVerticalLine(final double x, double startY, double endY, final int color) {
        if (endY < startY) {
            final double i = startY;
            startY = endY;
            endY = i;
        }
        this.drawRect(x, startY + 1.0, x + 1.0, endY, color);
    }
    
    public void drawRect(double left, double top, double right, double bottom, final int color) {
        final double zLevel = this.getRenderZLevel();
        if (left < right) {
            final double i = left;
            left = right;
            right = i;
        }
        if (top < bottom) {
            final double j = top;
            top = bottom;
            bottom = j;
        }
        final float f3 = (color >> 24 & 0xFF) / 255.0f;
        final float f4 = (color >> 16 & 0xFF) / 255.0f;
        final float f5 = (color >> 8 & 0xFF) / 255.0f;
        final float f6 = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(f4, f5, f6, f3);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b(left, bottom, zLevel).func_181675_d();
        buffer.func_181662_b(right, bottom, zLevel).func_181675_d();
        buffer.func_181662_b(right, top, zLevel).func_181675_d();
        buffer.func_181662_b(left, top, zLevel).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final double xCoord, final double yCoord, final int minU, final int minV, final int maxU, final int maxV) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(xCoord + 0.0, yCoord + (float)maxV, zLevel).func_187315_a((double)(minU * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b(xCoord + (float)maxU, yCoord + (float)maxV, zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b(xCoord + (float)maxU, yCoord + 0.0, zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)(minV * 0.00390625f)).func_181675_d();
        buffer.func_181662_b(xCoord + 0.0, yCoord + 0.0, zLevel).func_187315_a((double)(minU * 0.00390625f), (double)(minV * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final int xCoord, final int yCoord, final TextureAtlasSprite textureSprite, final int widthIn, final int heightIn) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)xCoord, (double)(yCoord + heightIn), zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94210_h()).func_181675_d();
        buffer.func_181662_b((double)(xCoord + widthIn), (double)(yCoord + heightIn), zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94210_h()).func_181675_d();
        buffer.func_181662_b((double)(xCoord + widthIn), (double)yCoord, zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94206_g()).func_181675_d();
        buffer.func_181662_b((double)xCoord, (double)yCoord, zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94206_g()).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawModalRectWithCustomSizedTexture(final double x, final double y, final double u, final double v, final double width, final double height, final double textureWidth, final double textureHeight) {
        final double zLevel = this.getRenderZLevel();
        final double f = 1.0 / textureWidth;
        final double f2 = 1.0 / textureHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y + height, zLevel).func_187315_a(u * f, (v + height) * f2).func_181675_d();
        buffer.func_181662_b(x + width, y + height, zLevel).func_187315_a((u + width) * f, (v + height) * f2).func_181675_d();
        buffer.func_181662_b(x + width, y, zLevel).func_187315_a((u + width) * f, v * f2).func_181675_d();
        buffer.func_181662_b(x, y, zLevel).func_187315_a(u * f, v * f2).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawScaledCustomSizeModalRect(final double xPos, final double yPos, final double u, final double v, final double uWidth, final double vHeight, final double width, final double height, final double textureSheetWidth, final double testureSheetHeight) {
        final double zLevel = this.getRenderZLevel();
        final double f = 1.0 / textureSheetWidth;
        final double f2 = 1.0 / testureSheetHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(xPos, yPos + height, zLevel).func_187315_a(u * f, (v + vHeight) * f2).func_181675_d();
        buffer.func_181662_b(xPos + width, yPos + height, zLevel).func_187315_a((u + uWidth) * f, (v + vHeight) * f2).func_181675_d();
        buffer.func_181662_b(xPos + width, yPos, zLevel).func_187315_a((u + uWidth) * f, v * f2).func_181675_d();
        buffer.func_181662_b(xPos, yPos, zLevel).func_187315_a(u * f, v * f2).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawHoveringText(@Nonnull final ItemStack stack, List<String> textLines, int mouseX, int mouseY, int screenWidth, int screenHeight, int maxTextWidth, BCFontRenderer font) {
        if (!textLines.isEmpty()) {
            final RenderTooltipEvent.Pre event = new RenderTooltipEvent.Pre(stack, (List)textLines, mouseX, mouseY, screenWidth, screenHeight, maxTextWidth, (FontRenderer)font);
            if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                return;
            }
            mouseX = event.getX();
            mouseY = event.getY();
            screenWidth = event.getScreenWidth();
            screenHeight = event.getScreenHeight();
            maxTextWidth = event.getMaxWidth();
            font = ((event.getFontRenderer() == font) ? font : BCFontRenderer.convert(event.getFontRenderer()));
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            int tooltipTextWidth = 0;
            for (final String textLine : textLines) {
                final int textLineWidth = font.func_78256_a(textLine);
                if (textLineWidth > tooltipTextWidth) {
                    tooltipTextWidth = textLineWidth;
                }
            }
            boolean needsWrap = false;
            int titleLinesCount = 1;
            int tooltipX = mouseX + 12;
            if (tooltipX + tooltipTextWidth + 4 > screenWidth) {
                tooltipX = mouseX - 16 - tooltipTextWidth;
                if (tooltipX < 4) {
                    if (mouseX > screenWidth / 2) {
                        tooltipTextWidth = mouseX - 12 - 8;
                    }
                    else {
                        tooltipTextWidth = screenWidth - 16 - mouseX;
                    }
                    needsWrap = true;
                }
            }
            if (maxTextWidth > 0 && tooltipTextWidth > maxTextWidth) {
                tooltipTextWidth = maxTextWidth;
                needsWrap = true;
            }
            if (needsWrap) {
                int wrappedTooltipWidth = 0;
                final List<String> wrappedTextLines = new ArrayList<String>();
                for (int i = 0; i < textLines.size(); ++i) {
                    final String textLine2 = textLines.get(i);
                    final List<String> wrappedLine = font.func_78271_c(textLine2, tooltipTextWidth);
                    if (i == 0) {
                        titleLinesCount = wrappedLine.size();
                    }
                    for (final String line : wrappedLine) {
                        final int lineWidth = font.func_78256_a(line);
                        if (lineWidth > wrappedTooltipWidth) {
                            wrappedTooltipWidth = lineWidth;
                        }
                        wrappedTextLines.add(line);
                    }
                }
                tooltipTextWidth = wrappedTooltipWidth;
                textLines = wrappedTextLines;
                if (mouseX > screenWidth / 2) {
                    tooltipX = mouseX - 16 - tooltipTextWidth;
                }
                else {
                    tooltipX = mouseX + 12;
                }
            }
            int tooltipY = mouseY - 12;
            int tooltipHeight = 8;
            if (textLines.size() > 1) {
                tooltipHeight += (textLines.size() - 1) * 10;
                if (textLines.size() > titleLinesCount) {
                    tooltipHeight += 2;
                }
            }
            if (tooltipY + tooltipHeight + 6 > screenHeight) {
                tooltipY = screenHeight - tooltipHeight - 6;
            }
            ++this.zOffset;
            final int backgroundColor = -267386864;
            this.drawGradientRect(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            final int borderColorStart = 1347420415;
            final int borderColorEnd = 1344798847;
            this.drawGradientRect(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, 1347420415, 1347420415);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, 1344798847, 1344798847);
            MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostBackground(stack, (List)textLines, tooltipX, tooltipY, (FontRenderer)font, tooltipTextWidth, tooltipHeight));
            final int tooltipTop = tooltipY;
            for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber) {
                final String line2 = textLines.get(lineNumber);
                this.drawString(font, line2, (float)tooltipX, (float)tooltipY, -1, true);
                if (lineNumber + 1 == titleLinesCount) {
                    tooltipY += 2;
                }
                tooltipY += 10;
            }
            --this.zOffset;
            MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostText(stack, (List)textLines, tooltipX, tooltipTop, (FontRenderer)font, tooltipTextWidth, tooltipHeight));
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
        }
    }
    
    public int drawString(final BCFontRenderer fontRenderer, final String text, final float x, final float y, final int colour) {
        return this.drawString(fontRenderer, text, x, y, colour, false);
    }
    
    public int drawString(final BCFontRenderer fontRenderer, final String text, final float x, final float y, final int colour, final boolean dropShadow) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() + 1.0);
        final int i = fontRenderer.func_175065_a(text, x, y, colour, dropShadow);
        GlStateManager.func_179121_F();
        return i;
    }
    
    public void drawCenteredString(final BCFontRenderer fontRenderer, final String text, final float x, final float y, final int colour, final boolean dropShadow) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() + 1.0);
        fontRenderer.func_175065_a(text, x - fontRenderer.func_78256_a(text) / 2, y, colour, dropShadow);
        GlStateManager.func_179121_F();
    }
    
    public void drawSplitString(final BCFontRenderer fontRenderer, final String text, final float x, float y, final int wrapWidth, final int colour, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(text, wrapWidth)) {
            this.drawString(fontRenderer, s, x, y, colour, dropShadow);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public void drawCenteredSplitString(final BCFontRenderer fontRenderer, final String str, final float x, float y, final int wrapWidth, final int colour, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(str, wrapWidth)) {
            this.drawCenteredString(fontRenderer, s, x, y, colour, dropShadow);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public void drawCustomString(final BCFontRenderer fr, String text, final float x, final float y, final int width, final int colour, final GuiAlign alignment, final GuiAlign.TextRotation rotation, final boolean wrap, final boolean trim, final boolean dropShadow) {
        if (width <= 0) {
            return;
        }
        if (trim && fr.func_78256_a(text) > width - 4) {
            text = fr.func_78269_a(text, width - 8) + "..";
        }
        if (rotation == GuiAlign.TextRotation.NORMAL) {
            if (wrap) {
                this.drawAlignedSplitString(fr, text, x, y, width, alignment, colour, dropShadow);
            }
            else {
                this.drawAlignedString(fr, text, x, y, width, alignment, colour, dropShadow, trim);
            }
        }
        else {
            GlStateManager.func_179094_E();
            if (rotation == GuiAlign.TextRotation.ROT_C) {
                GlStateManager.func_179109_b(x, y, 0.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
            }
            else if (rotation == GuiAlign.TextRotation.ROT_CC) {
                GlStateManager.func_179109_b(x, y + width, 0.0f);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
            }
            else if (rotation == GuiAlign.TextRotation.ROT_180) {
                GlStateManager.func_179109_b(x + width, y + fr.func_78267_b(text, width), 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            }
            if (wrap) {
                this.drawAlignedSplitString(fr, text, 0.0f, 0.0f, width, alignment, colour, dropShadow);
            }
            else {
                this.drawAlignedString(fr, text, 0.0f, 0.0f, width, alignment, colour, dropShadow, trim);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    public void drawAlignedSplitString(final BCFontRenderer fontRenderer, final String text, final float x, float y, final int width, final GuiAlign alignment, final int colour, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(text, width)) {
            this.drawAlignedString(fontRenderer, s, x, y, width, alignment, colour, dropShadow, false);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public void drawAlignedString(final BCFontRenderer fr, String text, final float x, final float y, final int width, final GuiAlign alignment, final int colour, final boolean dropShadow, final boolean trim) {
        if (trim && fr.func_78256_a(text) > width - 4) {
            text = fr.func_78269_a(text, width - 8) + "..";
        }
        final int stringWidth = fr.func_78256_a(text);
        switch (alignment) {
            case LEFT: {
                this.drawString(this.fontRenderer, text, x, y, colour, dropShadow);
                break;
            }
            case CENTER: {
                this.drawString(this.fontRenderer, text, x + (width - stringWidth) / 2, y, colour, dropShadow);
                break;
            }
            case RIGHT: {
                this.drawString(this.fontRenderer, text, x + (width - stringWidth), y, colour, dropShadow);
                break;
            }
        }
    }
    
    public void drawHoveringText(final List<String> textLines, final int mouseX, final int mouseY, final BCFontRenderer font, final int screenWidth, final int screenHeight) {
        this.drawHoveringText(textLines, mouseX, mouseY, font, screenWidth, screenHeight, -1);
    }
    
    public void drawHoveringText(List<String> textLines, final int mouseX, final int mouseY, final BCFontRenderer font, final int screenWidth, final int screenHeight, final int maxTextWidth) {
        if (!textLines.isEmpty()) {
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            int tooltipTextWidth = 0;
            for (final String textLine : textLines) {
                final int textLineWidth = font.func_78256_a(textLine);
                if (textLineWidth > tooltipTextWidth) {
                    tooltipTextWidth = textLineWidth;
                }
            }
            boolean needsWrap = false;
            int titleLinesCount = 1;
            int tooltipX = mouseX + 12;
            if (tooltipX + tooltipTextWidth + 4 > screenWidth) {
                tooltipX = mouseX - 16 - tooltipTextWidth;
                if (tooltipX < 4) {
                    if (mouseX > screenWidth / 2) {
                        tooltipTextWidth = mouseX - 12 - 8;
                    }
                    else {
                        tooltipTextWidth = screenWidth - 16 - mouseX;
                    }
                    needsWrap = true;
                }
            }
            if (maxTextWidth > 0 && tooltipTextWidth > maxTextWidth) {
                tooltipTextWidth = maxTextWidth;
                needsWrap = true;
            }
            if (needsWrap) {
                int wrappedTooltipWidth = 0;
                final List<String> wrappedTextLines = new ArrayList<String>();
                for (int i = 0; i < textLines.size(); ++i) {
                    final String textLine2 = textLines.get(i);
                    final List<String> wrappedLine = font.func_78271_c(textLine2, tooltipTextWidth);
                    if (i == 0) {
                        titleLinesCount = wrappedLine.size();
                    }
                    for (final String line : wrappedLine) {
                        final int lineWidth = font.func_78256_a(line);
                        if (lineWidth > wrappedTooltipWidth) {
                            wrappedTooltipWidth = lineWidth;
                        }
                        wrappedTextLines.add(line);
                    }
                }
                tooltipTextWidth = wrappedTooltipWidth;
                textLines = wrappedTextLines;
                if (mouseX > screenWidth / 2) {
                    tooltipX = mouseX - 16 - tooltipTextWidth;
                }
                else {
                    tooltipX = mouseX + 12;
                }
            }
            int tooltipY = mouseY - 12;
            int tooltipHeight = 8;
            if (textLines.size() > 1) {
                tooltipHeight += (textLines.size() - 1) * 10;
                if (textLines.size() > titleLinesCount) {
                    tooltipHeight += 2;
                }
            }
            if (tooltipY + tooltipHeight + 6 > screenHeight) {
                tooltipY = screenHeight - tooltipHeight - 6;
            }
            if (tooltipY < 4) {
                tooltipY = 4;
            }
            ++this.zOffset;
            final int backgroundColor = -267386864;
            this.drawGradientRect(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            final int borderColorStart = 1347420415;
            final int borderColorEnd = 1344798847;
            this.drawGradientRect(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, 1347420415, 1347420415);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, 1344798847, 1344798847);
            for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber) {
                final String line = textLines.get(lineNumber);
                this.drawString(font, line, (float)tooltipX, (float)tooltipY, -1, true);
                if (lineNumber + 1 == titleLinesCount) {
                    tooltipY += 2;
                }
                tooltipY += 10;
            }
            --this.zOffset;
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
        }
    }
    
    public void drawGradientRect(final double left, final double top, final double right, final double bottom, final int colour1, final int colour2) {
        final double zLevel = this.getRenderZLevel();
        final float alpha1 = (colour1 >> 24 & 0xFF) / 255.0f;
        final float red1 = (colour1 >> 16 & 0xFF) / 255.0f;
        final float green1 = (colour1 >> 8 & 0xFF) / 255.0f;
        final float blue1 = (colour1 & 0xFF) / 255.0f;
        final float alpha2 = (colour2 >> 24 & 0xFF) / 255.0f;
        final float red2 = (colour2 >> 16 & 0xFF) / 255.0f;
        final float green2 = (colour2 >> 8 & 0xFF) / 255.0f;
        final float blue2 = (colour2 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b(right, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        buffer.func_181662_b(left, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        buffer.func_181662_b(left, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        buffer.func_181662_b(right, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawMultiPassGradientRect(final double left, final double top, final double right, final double bottom, final int colour1, final int colour2, final int layers) {
        final double zLevel = this.getRenderZLevel();
        final float alpha1 = (colour1 >> 24 & 0xFF) / 255.0f;
        final float red1 = (colour1 >> 16 & 0xFF) / 255.0f;
        final float green1 = (colour1 >> 8 & 0xFF) / 255.0f;
        final float blue1 = (colour1 & 0xFF) / 255.0f;
        final float alpha2 = (colour2 >> 24 & 0xFF) / 255.0f;
        final float red2 = (colour2 >> 16 & 0xFF) / 255.0f;
        final float green2 = (colour2 >> 8 & 0xFF) / 255.0f;
        final float blue2 = (colour2 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        for (int i = 0; i < layers; ++i) {
            buffer.func_181662_b(right, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
            buffer.func_181662_b(left, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
            buffer.func_181662_b(left, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
            buffer.func_181662_b(right, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawColouredRect(final double posX, final double posY, final double xSize, final double ySize, final int colour) {
        this.drawGradientRect(posX, posY, posX + xSize, posY + ySize, colour, colour);
    }
    
    public void drawBorderedRect(final double posX, final double posY, final double xSize, final double ySize, final double borderWidth, final int fillColour, final int borderColour) {
        this.drawColouredRect(posX, posY, xSize, borderWidth, borderColour);
        this.drawColouredRect(posX, posY + ySize - borderWidth, xSize, borderWidth, borderColour);
        this.drawColouredRect(posX, posY + borderWidth, borderWidth, ySize - 2.0 * borderWidth, borderColour);
        this.drawColouredRect(posX + xSize - borderWidth, posY + borderWidth, borderWidth, ySize - 2.0 * borderWidth, borderColour);
        this.drawColouredRect(posX + borderWidth, posY + borderWidth, xSize - 2.0 * borderWidth, ySize - 2.0 * borderWidth, fillColour);
    }
    
    public void drawShadedRect(final int x, final int y, final int width, final int height, final int borderWidth, final int fill, final int topLeftColour, final int bottomRightColour, final int cornerMixColour) {
        this.drawColouredRect(x + borderWidth, y + borderWidth, width - borderWidth * 2, height - borderWidth * 2, fill);
        this.drawColouredRect(x, y, width - borderWidth, borderWidth, topLeftColour);
        this.drawColouredRect(x, y + borderWidth, borderWidth, height - borderWidth * 2, topLeftColour);
        this.drawColouredRect(x + borderWidth, y + height - borderWidth, width - borderWidth, borderWidth, bottomRightColour);
        this.drawColouredRect(x + width - borderWidth, y + borderWidth, borderWidth, height - borderWidth * 2, bottomRightColour);
        this.drawColouredRect(x + width - borderWidth, y, borderWidth, borderWidth, cornerMixColour);
        this.drawColouredRect(x, y + height - borderWidth, borderWidth, borderWidth, cornerMixColour);
    }
    
    public static int mixColours(final int colour1, final int colour2) {
        return mixColours(colour1, colour2, false);
    }
    
    public static int mixColours(final int colour1, final int colour2, final boolean subtract) {
        final int alpha1 = colour1 >> 24 & 0xFF;
        final int alpha2 = colour2 >> 24 & 0xFF;
        final int red1 = colour1 >> 16 & 0xFF;
        final int red2 = colour2 >> 16 & 0xFF;
        final int green1 = colour1 >> 8 & 0xFF;
        final int green2 = colour2 >> 8 & 0xFF;
        final int blue1 = colour1 & 0xFF;
        final int blue2 = colour2 & 0xFF;
        final int alpha3 = MathHelper.func_76125_a(alpha1 + (subtract ? (-alpha2) : alpha2), 0, 255);
        final int red3 = MathHelper.func_76125_a(red1 + (subtract ? (-red2) : red2), 0, 255);
        final int green3 = MathHelper.func_76125_a(green1 + (subtract ? (-green2) : green2), 0, 255);
        final int blue3 = MathHelper.func_76125_a(blue1 + (subtract ? (-blue2) : blue2), 0, 255);
        return (alpha3 & 0xFF) << 24 | (red3 & 0xFF) << 16 | (green3 & 0xFF) << 8 | (blue3 & 0xFF);
    }
    
    public void renderVanillaButtonTexture(final int xPos, final int yPos, final int xSize, final int ySize, final boolean hovered, final boolean disabled) {
        ResourceHelperBC.bindTexture(MGuiElementBase.WIDGETS_TEXTURES);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        int k = 1;
        if (disabled) {
            k = 0;
        }
        else if (hovered) {
            k = 2;
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final int texHeight = Math.min(20, ySize);
        final int texPos = 46 + k * 20;
        this.drawTexturedModalRect(xPos, yPos, 0, texPos, xSize % 2 + xSize / 2, texHeight);
        this.drawTexturedModalRect(xSize % 2 + xPos + xSize / 2, yPos, 200 - xSize / 2, texPos, xSize / 2, texHeight);
        if (ySize < 20) {
            this.drawTexturedModalRect(xPos, yPos + 3, 0, texPos + 20 - ySize + 3, xSize % 2 + xSize / 2, ySize - 3);
            this.drawTexturedModalRect(xSize % 2 + xPos + xSize / 2, yPos + 3, 200 - xSize / 2, texPos + 20 - ySize + 3, xSize / 2, ySize - 3);
        }
        else if (ySize > 20) {
            for (int y = yPos + 17; y + 15 < yPos + ySize; y += 15) {
                this.drawTexturedModalRect(xPos, y, 0, texPos + 2, xSize % 2 + xSize / 2, 15);
                this.drawTexturedModalRect(xSize % 2 + xPos + xSize / 2, y, 200 - xSize / 2, texPos + 2, xSize / 2, 15);
            }
            this.drawTexturedModalRect(xPos, yPos + ySize - 15, 0, texPos + 5, xSize % 2 + xSize / 2, 15);
            this.drawTexturedModalRect(xSize % 2 + xPos + xSize / 2, yPos + ySize - 15, 200 - xSize / 2, texPos + 5, xSize / 2, 15);
        }
    }
    
    public void drawTiledTextureRectWithTrim(final int xPos, final int yPos, final int xSize, final int ySize, final int topTrim, final int leftTrim, final int bottomTrim, final int rightTrim, final int texU, final int texV, final int texWidth, final int texHeight) {
        int trimWidth = texWidth - leftTrim - rightTrim;
        final int trimHeight = texHeight - topTrim - bottomTrim;
        if (xSize <= texWidth) {
            trimWidth = Math.min(trimWidth, xSize - rightTrim);
        }
        if (xSize <= 0 || ySize <= 0 || trimWidth <= 0 || trimHeight <= 0) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        for (int x = 0; x < xSize; x += trimWidth) {
            int rWidth = Math.min(xSize - x, trimWidth);
            int trimU;
            if (x == 0) {
                trimU = texU;
            }
            else if (x + trimWidth <= xSize) {
                trimU = texU + leftTrim;
            }
            else {
                trimU = texU + (texWidth - (xSize - x));
            }
            this.bufferTexturedModalRect(buffer, xPos + x, yPos, trimU, texV, rWidth, topTrim);
            this.bufferTexturedModalRect(buffer, xPos + x, yPos + ySize - bottomTrim, trimU, texV + texHeight - bottomTrim, rWidth, bottomTrim);
            rWidth = Math.min(xSize - x - leftTrim - rightTrim, trimWidth);
            for (int y = 0; y < ySize; y += trimHeight) {
                final int rHeight = Math.min(ySize - y - topTrim - bottomTrim, trimHeight);
                final int trimV = (y + texHeight <= ySize) ? (texV + topTrim) : (texV + (texHeight - (ySize - y)));
                if (x == 0) {
                    this.bufferTexturedModalRect(buffer, xPos, yPos + y + topTrim, texU, trimV, leftTrim, rHeight);
                    this.bufferTexturedModalRect(buffer, xPos + xSize - rightTrim, yPos + y + topTrim, trimU + texWidth - rightTrim, trimV, rightTrim, rHeight);
                }
                this.bufferTexturedModalRect(buffer, xPos + x + leftTrim, yPos + y + topTrim, texU + leftTrim, texV + topTrim, rWidth, rHeight);
            }
        }
        tessellator.func_78381_a();
    }
    
    private void bufferTexturedModalRect(final BufferBuilder buffer, final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        final double zLevel = this.getRenderZLevel();
        buffer.func_181662_b((double)x, (double)(y + height), zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
    }
    
    public int changeShade(final int colour, final double shade) {
        double r = (colour >> 16 & 0xFF) / 255.0;
        double g = (colour >> 8 & 0xFF) / 255.0;
        double b = (colour & 0xFF) / 255.0;
        final double a = (colour >> 24 & 0xFF) / 255.0;
        this.colourRatio.set(r, g, b);
        if (this.colourRatio.magSquared() == 0.0) {
            this.colourRatio.set(1.0);
        }
        this.colourRatio.normalize();
        r = codechicken.lib.math.MathHelper.clip(r + this.colourRatio.x * shade, 0.0, 1.0);
        g = codechicken.lib.math.MathHelper.clip(g + this.colourRatio.y * shade, 0.0, 1.0);
        b = codechicken.lib.math.MathHelper.clip(b + this.colourRatio.z * shade, 0.0, 1.0);
        return ((int)(a * 255.0) & 0xFF) << 24 | ((int)(r * 255.0) & 0xFF) << 16 | ((int)(g * 255.0) & 0xFF) << 8 | ((int)(b * 255.0) & 0xFF);
    }
    
    public E setHoverTextEnabled(final boolean enableHoverText) {
        this.drawHoverText = enableHoverText;
        return (E)this;
    }
    
    public boolean isHoverTextEnabled() {
        return this.drawHoverText;
    }
    
    public E setHoverTextDelay(final int hoverTextDelay) {
        this.hoverTextDelay = hoverTextDelay;
        return (E)this;
    }
    
    public E setHoverTextList(final HoverTextSupplier<List<String>, E> hoverText) {
        this.hoverText = hoverText;
        this.setHoverTextEnabled(true);
        return (E)this;
    }
    
    public E setHoverTextArray(final HoverTextSupplier<String[], E> hoverText) {
        this.hoverText = hoverText;
        this.setHoverTextEnabled(true);
        return (E)this;
    }
    
    public E setHoverText(final HoverTextSupplier<String, E> hoverText) {
        this.hoverText = hoverText;
        this.setHoverTextEnabled(true);
        return (E)this;
    }
    
    public E setHoverTextFunc(final Function1<E, String> hoverText) {
        this.hoverText = hoverText::apply;
        this.setHoverTextEnabled(true);
        return (E)this;
    }
    
    public E setHoverText(final String singleLine) {
        this.setHoverText(element -> singleLine);
        return (E)this;
    }
    
    public E setHoverText(final String... textLines) {
        this.setHoverTextArray(element -> textLines);
        return (E)this;
    }
    
    public E setHoverText(final List<String> textLines) {
        this.setHoverTextList(element -> textLines);
        return (E)this;
    }
    
    public List<String> getHoverText() {
        return (this.hoverText == null || !this.drawHoverText) ? Collections.emptyList() : this.hoverText.getHoverText((E)this);
    }
    
    public int getHoverTime() {
        return this.hoverTime;
    }
    
    public MGuiElementBase<E> $plus$eq(final MGuiElementBase<?> other) {
        this.addChild(other);
        return this;
    }
    
    static {
        WIDGETS_TEXTURES = new ResourceLocation("textures/gui/widgets.png");
    }
    
    public interface IDrawCallback
    {
        void call(final Minecraft p0, final int p1, final int p2, final float p3, final boolean p4);
        
        default void resetColour(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks, final boolean mouseOver) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
}
