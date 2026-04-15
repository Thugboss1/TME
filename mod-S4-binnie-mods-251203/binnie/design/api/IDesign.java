// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

public interface IDesign
{
    String getName();
    
    ILayout getTopPattern();
    
    ILayout getBottomPattern();
    
    ILayout getNorthPattern();
    
    ILayout getEastPattern();
    
    ILayout getSouthPattern();
    
    ILayout getWestPattern();
}
