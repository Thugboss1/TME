// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;

public interface IWidget
{
    public static final IWidget NULL_INSTANCE = new IWidget() {
        @Override
        public int getX() {
            return 0;
        }
        
        @Override
        public int getY() {
            return 0;
        }
        
        @Override
        public int getW() {
            return 0;
        }
        
        @Override
        public int getH() {
            return 0;
        }
        
        @Override
        public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        }
        
        @Override
        public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        }
        
        @Override
        public void addToContainer(final DynamicContainer container) {
        }
        
        @Override
        public List<String> getToolTip() {
            return null;
        }
        
        @Override
        public void addToGui(final DynamicGui gui) {
        }
    };
    
    int getX();
    
    int getY();
    
    int getW();
    
    int getH();
    
    @SideOnly(Side.CLIENT)
    default void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    @SideOnly(Side.CLIENT)
    default void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    default void addToContainer(final DynamicContainer container) {
    }
    
    List<String> getToolTip();
    
    @SideOnly(Side.CLIENT)
    default void addToGui(final DynamicGui gui) {
    }
    
    default void onContainerClosed(final DynamicContainer container, final EntityPlayer playerIn) {
    }
}
