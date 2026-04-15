// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import net.minecraft.entity.EntityCreature;
import net.minecraft.util.text.TextFormatting;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public class Faction<T extends IFactionEntity> implements IFaction<T>
{
    private static int nextId;
    protected final String name;
    protected final Class<T> entityInterface;
    private final int color;
    protected String unlocalizedName;
    protected String unlocalizedNamePlural;
    private int id;
    private TextFormatting chatColor;
    
    Faction(final String name, final Class<T> entityInterface, final int color) {
        this.name = name;
        this.entityInterface = entityInterface;
        this.color = color;
        this.id = Faction.nextId++;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Faction && this.id == ((Faction)obj).id;
    }
    
    @Override
    public TextFormatting getChatColor() {
        return (this.chatColor == null) ? TextFormatting.WHITE : this.chatColor;
    }
    
    @Override
    public Faction<T> setChatColor(final TextFormatting chatColor) {
        this.chatColor = chatColor;
        return this;
    }
    
    @Override
    public int getColor() {
        return this.color;
    }
    
    @Override
    public Class<T> getFactionEntityInterface() {
        return this.entityInterface;
    }
    
    @Override
    public String getUnlocalizedName() {
        return (this.unlocalizedName == null) ? this.name : this.unlocalizedName;
    }
    
    @Override
    public String getUnlocalizedNamePlural() {
        return (this.unlocalizedNamePlural == null) ? this.name : this.unlocalizedNamePlural;
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
    
    @Override
    public boolean isEntityOfFaction(final EntityCreature creature) {
        return this.entityInterface.isInstance(creature);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public Faction<T> setUnlocalizedName(final String unlocalizedName, final String unlocalizedNamePlural) {
        this.unlocalizedName = unlocalizedName;
        this.unlocalizedNamePlural = unlocalizedNamePlural;
        return this;
    }
    
    @Override
    public String toString() {
        return "Faction{name='" + this.name + '\'' + ", id=" + this.id + '}';
    }
    
    protected int getId() {
        return this.id;
    }
    
    static {
        Faction.nextId = 0;
    }
}
