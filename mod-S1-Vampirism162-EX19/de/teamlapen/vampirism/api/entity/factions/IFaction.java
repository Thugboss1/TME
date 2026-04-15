// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.factions;

import net.minecraft.entity.EntityCreature;
import net.minecraft.util.text.TextFormatting;

public interface IFaction<T extends IFactionEntity>
{
    TextFormatting getChatColor();
    
    IFaction<T> setChatColor(final TextFormatting p0);
    
    int getColor();
    
    Class<T> getFactionEntityInterface();
    
    String getUnlocalizedName();
    
    String getUnlocalizedNamePlural();
    
    boolean isEntityOfFaction(final EntityCreature p0);
    
    String name();
    
    IFaction<T> setUnlocalizedName(final String p0, final String p1);
}
