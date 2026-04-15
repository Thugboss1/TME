// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface Movable
{
    Chapter getChapter();
    
    double getX();
    
    double getY();
    
    double getWidth();
    
    double getHeight();
    
    String getShape();
    
    @SideOnly(Side.CLIENT)
    void move(final Chapter p0, final double p1, final double p2);
    
    @SideOnly(Side.CLIENT)
    default void drawMoved() {
        QuestShape.get(this.getShape()).shape.withColor(Color4I.WHITE.withAlpha(30)).draw(0, 0, 1, 1);
    }
}
