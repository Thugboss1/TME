// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;

public interface IClassification
{
    EnumClassLevel getLevel();
    
    String getUID();
    
    String getName();
    
    String getScientific();
    
    String getDescription();
    
    IClassification[] getMemberGroups();
    
    void addMemberGroup(final IClassification p0);
    
    IAlleleSpecies[] getMemberSpecies();
    
    void addMemberSpecies(final IAlleleSpecies p0);
    
    @Nullable
    IClassification getParent();
    
    void setParent(final IClassification p0);
    
    public enum EnumClassLevel
    {
        DOMAIN(7831551, true), 
        KINGDOM(7848959), 
        PHYLUM(7864246, true), 
        DIVISION(7864246, true), 
        CLASS(8126327), 
        ORDER(12517239), 
        FAMILY(16776567), 
        SUBFAMILY(16776567), 
        TRIBE(16776567), 
        GENUS(16759415);
        
        private final int colour;
        private final boolean isDroppable;
        
        private EnumClassLevel(final int colour) {
            this(colour, false);
        }
        
        private EnumClassLevel(final int colour, final boolean isDroppable) {
            this.colour = colour;
            this.isDroppable = isDroppable;
        }
        
        public int getColour() {
            return this.colour;
        }
        
        public boolean isDroppable() {
            return this.isDroppable;
        }
    }
}
