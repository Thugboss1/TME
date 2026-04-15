// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.core.util.I18N;
import forestry.api.genetics.IAlleleInteger;
import java.awt.Color;
import binnie.botany.api.genetics.IAlleleFlowerColor;

public class AlleleFlowerColor implements IAlleleFlowerColor
{
    private final int color;
    private final String uid;
    private final boolean isDominant;
    private final String name;
    private final String unlocalizedName;
    private final int colorWilted;
    private final int id;
    
    public AlleleFlowerColor(final String uid, final int id, final Color color, final Color colorWilted, final String name, final String unlocalizedName, final boolean isDominant) {
        this.color = color.getRGB();
        this.uid = uid;
        this.isDominant = isDominant;
        this.name = name;
        this.unlocalizedName = unlocalizedName;
        this.colorWilted = colorWilted.getRGB();
        this.id = id;
    }
    
    public int getValue() {
        return this.color;
    }
    
    public String getUID() {
        return this.uid;
    }
    
    public boolean isDominant() {
        return this.isDominant;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getAlleleName() {
        return this.name;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    @Override
    public int getColor(final boolean wilted) {
        return wilted ? this.colorWilted : this.color;
    }
    
    @Override
    public IAlleleInteger getAllele() {
        return (IAlleleInteger)this;
    }
    
    @Override
    public int getID() {
        return this.id;
    }
    
    @Override
    public String getColorName() {
        return I18N.localise("botany.color." + this.getAlleleName());
    }
}
