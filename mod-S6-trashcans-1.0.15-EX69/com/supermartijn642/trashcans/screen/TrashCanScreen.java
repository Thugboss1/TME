// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import com.supermartijn642.core.gui.TileEntityBaseContainer;
import net.minecraft.util.text.TextComponentTranslation;
import com.supermartijn642.trashcans.TrashCanTile;
import com.supermartijn642.core.gui.TileEntityBaseContainerScreen;

public abstract class TrashCanScreen<T extends TrashCanContainer> extends TileEntityBaseContainerScreen<TrashCanTile, T>
{
    public TrashCanScreen(final T container, final String title) {
        super((TileEntityBaseContainer)container, (ITextComponent)new TextComponentTranslation(title, new Object[0]));
        this.setDrawSlots(false);
    }
    
    protected int sizeX(final TrashCanTile trashCanTile) {
        return ((TrashCanContainer)this.container).width;
    }
    
    protected int sizeY(final TrashCanTile trashCanTile) {
        return ((TrashCanContainer)this.container).height;
    }
    
    protected abstract String getBackground();
    
    protected void renderBackground(final int mouseX, final int mouseY, final TrashCanTile tile) {
        ScreenUtils.bindTexture(new ResourceLocation("trashcans", "textures/" + this.getBackground()));
        ScreenUtils.drawTexture(0.0f, 0.0f, (float)this.sizeX(), (float)this.sizeY());
    }
    
    protected void renderForeground(final int mouseX, final int mouseY, final TrashCanTile tile) {
        ScreenUtils.drawCenteredString(this.title, this.sizeX() / 2.0f, 6.0f);
        ScreenUtils.drawString(((TrashCanContainer)this.container).player.field_71071_by.func_145748_c_(), 21.0f, (float)(this.sizeY() - 94));
        this.drawText(tile);
    }
    
    protected abstract void drawText(final TrashCanTile p0);
    
    public void renderToolTip(final boolean translate, final String string, final int x, final int y) {
        super.func_146279_a(translate ? new TextComponentTranslation(string, new Object[0]).func_150254_d() : string, x, y);
    }
    
    public void renderToolTip(final List<ITextComponent> text, final int x, final int y) {
        super.func_146283_a((List)text.stream().map((Function<? super Object, ?>)ITextComponent::func_150254_d).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), x, y);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
    }
}
