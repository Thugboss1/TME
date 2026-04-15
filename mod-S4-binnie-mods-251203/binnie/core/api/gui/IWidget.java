// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.api.gui.events.OnEventHandler;
import binnie.core.api.gui.events.Event;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;

public interface IWidget
{
    @Nullable
    IWidget getParent();
    
    ITopLevelWidget getTopParent();
    
    IPoint getPosition();
    
    IPoint getAbsolutePosition();
    
    void setPosition(final IPoint p0);
    
    IPoint getSize();
    
    void setOffset(final IPoint p0);
    
    IArea getArea();
    
    IPoint getRelativeMousePosition();
    
    int getYPos();
    
    int getWidth();
    
    int getHeight();
    
    int getColor();
    
    void setColor(final int p0);
    
    @SideOnly(Side.CLIENT)
    void render(final int p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    void updateClient();
    
    void show();
    
    void hide();
    
    boolean calculateIsMouseOver();
    
    boolean isEnabled();
    
    boolean isVisible();
    
    boolean canMouseOver();
    
    boolean canFocus();
    
    boolean isChildVisible(final IWidget p0);
    
    void addChild(final IWidget p0);
    
    List<IWidget> getChildren();
    
    @Nullable
     <W extends IWidget> W getWidget(final Class<W> p0);
    
    void deleteChild(final IWidget p0);
    
    void receiveEvent(final Event p0);
    
     <E extends Event> void addEventHandler(final Class<? super E> p0, final OnEventHandler<E> p1);
    
     <E extends Event> void addEventHandler(final Class<? super E> p0, final EventHandlerOrigin p1, final IWidget p2, final OnEventHandler<E> p3);
    
     <E extends Event> void addSelfEventHandler(final Class<? super E> p0, final OnEventHandler<E> p1);
    
    void delete();
    
    @Nullable
    IArea getCroppedZone();
    
    void setCroppedZone(final IWidget p0, final IArea p1);
    
    boolean isCroppedWidet();
    
    IWidget getCropWidget();
    
    @Nullable
    default Object getIngredient() {
        return null;
    }
    
    default boolean showBasicHelpTooltipsByDefault() {
        return false;
    }
    
    boolean hasAttribute(final IWidgetAttribute p0);
    
    @SideOnly(Side.CLIENT)
    void onRender(final RenderStage p0, final int p1, final int p2);
}
