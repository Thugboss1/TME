// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.filter;

import net.minecraft.client.Minecraft;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import java.awt.Rectangle;
import net.minecraftforge.fml.common.Optional;
import mezz.jei.api.gui.IGhostIngredientHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public interface IFilter<T extends Entity>
{
    boolean acceptsInput(final ItemStack p0);
    
    boolean matches(final T p0);
    
    boolean matches(final ItemStack p0);
    
    boolean matches(final FluidStack p0);
    
    void setFilter(final int p0, final ItemStack p1);
    
    GhostSlot[] getFilter();
    
    NBTTagCompound serializeNBT();
    
    void deserializeNBT(final NBTTagCompound p0);
    
    @Optional.Interface(iface = "mezz.jei.api.gui.IGhostIngredientHandler$Target", modid = "jei", striprefs = true)
    public static class GhostSlot implements IGhostIngredientHandler.Target<ItemStack>
    {
        private final int x;
        private final int y;
        private int id;
        private ItemStack stack;
        
        public GhostSlot(final int id, final int x, final int y) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.stack = ItemStack.field_190927_a;
        }
        
        public ItemStack getStack() {
            return this.stack;
        }
        
        public void setStack(final ItemStack stack) {
            this.stack = stack;
        }
        
        public Rectangle getArea() {
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiConveyor) {
                final GuiConveyor gui = (GuiConveyor)Minecraft.func_71410_x().field_71462_r;
                return new Rectangle(this.x + gui.getX(), this.y + gui.getY(), 18, 18);
            }
            return new Rectangle();
        }
        
        public void accept(final ItemStack ingredient) {
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiConveyor) {
                ((GuiConveyor)Minecraft.func_71410_x().field_71462_r).sendMessage(this.id, ingredient.serializeNBT());
            }
        }
    }
}
