// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile;

import net.ndrei.teslacorelib.gui.TiledRenderedGuiPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.containers.FilteredSlot;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;

public class CustomColoredItemHandler extends ColoredItemHandler
{
    private int posX;
    private int posY;
    private int slotsX;
    private int slotsY;
    
    public CustomColoredItemHandler(final IItemHandler handler, final EnumDyeColor color, final String name, final int posX, final int posY, final int slotsX, final int slotsY) {
        super(handler, color, name, new BoundingRectangle(posX, posY, 18 * slotsX, 18 * slotsY));
        this.posX = posX;
        this.posY = posY;
        this.slotsX = slotsX;
        this.slotsY = slotsY;
    }
    
    public List<Slot> getSlots(final BasicTeslaContainer container) {
        final List<Slot> slots = super.getSlots(container);
        final BoundingRectangle box = this.getBoundingBox();
        int i = 0;
        for (int y = 0; y < this.slotsY; ++y) {
            for (int x = 0; x < this.slotsX; ++x) {
                slots.add((Slot)new FilteredSlot(this.getItemHandlerForContainer(), i, box.getLeft() + 1 + x * 18, box.getTop() + 1 + y * 18));
                ++i;
            }
        }
        return slots;
    }
    
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        final BoundingRectangle box = this.getBoundingBox();
        pieces.add((IGuiContainerPiece)new TiledRenderedGuiPiece(box.getLeft(), box.getTop(), 18, 18, this.slotsX, this.slotsY, BasicTeslaGuiContainer.Companion.getMACHINE_BACKGROUND(), 108, 225, this.getColor()));
        return pieces;
    }
}
