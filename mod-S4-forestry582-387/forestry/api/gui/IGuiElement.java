// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.gui.events.GuiEventDestination;
import forestry.api.gui.events.GuiEventOrigin;
import forestry.api.gui.events.GuiEventHandler;
import forestry.api.gui.events.GuiElementEvent;
import java.util.function.Consumer;
import java.util.List;
import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IGuiElement extends ICroppable
{
    int getX();
    
    int getY();
    
    IGuiElement setAlign(final GuiElementAlignment p0);
    
    GuiElementAlignment getAlign();
    
    IWindowElement getWindow();
    
    int getAbsoluteX();
    
    int getAbsoluteY();
    
    int getWidth();
    
    void setWidth(final int p0);
    
    int getHeight();
    
    void setHeight(final int p0);
    
    IGuiElement setSize(final int p0, final int p1);
    
    IGuiElement setLocation(final int p0, final int p1);
    
    IGuiElement setOffset(final int p0, final int p1);
    
    IGuiElement setBounds(final int p0, final int p1, final int p2, final int p3);
    
    void setXPosition(final int p0);
    
    void setYPosition(final int p0);
    
    @Nullable
    IGuiElement getParent();
    
    IGuiElement setParent(@Nullable final IGuiElement p0);
    
    void onCreation();
    
    void onDeletion();
    
    void draw(final int p0, final int p1);
    
    void drawElement(final int p0, final int p1);
    
    boolean isMouseOver(final int p0, final int p1);
    
    boolean isMouseOver();
    
    default boolean canMouseOver() {
        return this.hasTooltip();
    }
    
    @SideOnly(Side.CLIENT)
    void updateClient();
    
    default boolean canFocus() {
        return false;
    }
    
    boolean isVisible();
    
    void show();
    
    void hide();
    
    boolean isEnabled();
    
    IGuiElement addTooltip(final String p0);
    
    IGuiElement addTooltip(final Collection<String> p0);
    
    IGuiElement addTooltip(final ITooltipSupplier p0);
    
    boolean hasTooltip();
    
    void clearTooltip();
    
    List<String> getTooltip(final int p0, final int p1);
    
    List<String> getTooltip();
    
     <E extends GuiElementEvent> void addEventHandler(final Consumer<E> p0);
    
    default <E extends GuiElementEvent> void addEventHandler(final Class<? super E> eventClass, final Consumer<E> eventHandler) {
        this.addEventHandler(new GuiEventHandler<GuiElementEvent>((Class<? super GuiElementEvent>)eventClass, (Consumer<GuiElementEvent>)eventHandler));
    }
    
    default <E extends GuiElementEvent> void addEventHandler(final Class<? super E> eventClass, final GuiEventOrigin origin, final IGuiElement relative, final Consumer<E> eventHandler) {
        this.addEventHandler(new GuiEventHandler<GuiElementEvent>((Class<? super GuiElementEvent>)eventClass, origin, relative, (Consumer<GuiElementEvent>)eventHandler));
    }
    
    default <E extends GuiElementEvent> void addSelfEventHandler(final Class<? super E> eventClass, final Consumer<E> eventHandler) {
        this.addEventHandler(new GuiEventHandler<GuiElementEvent>((Class<? super GuiElementEvent>)eventClass, GuiEventOrigin.SELF, this, (Consumer<GuiElementEvent>)eventHandler));
    }
    
    default void postEvent(final GuiElementEvent event, final GuiEventDestination destination) {
        destination.sendEvent(this, event);
    }
    
    default void postEvent(final GuiElementEvent event) {
        this.postEvent(event, GuiEventDestination.SINGLE);
    }
    
    void receiveEvent(final GuiElementEvent p0);
}
