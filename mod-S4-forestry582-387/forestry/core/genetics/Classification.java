// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.core.utils.Translator;
import forestry.api.genetics.AlleleManager;
import java.util.Locale;
import forestry.api.genetics.IAlleleSpecies;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.api.genetics.IClassification;

public class Classification implements IClassification
{
    private final EnumClassLevel level;
    private final String uid;
    private final String scientific;
    @Nullable
    private IClassification parent;
    private final ArrayList<IAlleleSpecies> members;
    private final ArrayList<IClassification> groups;
    
    public Classification(final EnumClassLevel level, final String uid, final String scientific) {
        this.members = new ArrayList<IAlleleSpecies>();
        this.groups = new ArrayList<IClassification>();
        this.level = level;
        this.uid = level.name().toLowerCase(Locale.ENGLISH) + "." + uid;
        this.scientific = scientific;
        AlleleManager.alleleRegistry.registerClassification(this);
    }
    
    @Override
    public EnumClassLevel getLevel() {
        return this.level;
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
    
    @Nullable
    @Override
    public IClassification getParent() {
        return this.parent;
    }
    
    @Override
    public void setParent(final IClassification parent) {
        this.parent = parent;
    }
    
    @Override
    public String getScientific() {
        return this.scientific;
    }
    
    @Override
    public String getName() {
        return Translator.translateToLocal("for." + this.uid);
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocal("for." + this.uid + ".description");
    }
    
    @Override
    public IClassification[] getMemberGroups() {
        return this.groups.toArray(new IClassification[this.groups.size()]);
    }
    
    @Override
    public void addMemberGroup(final IClassification group) {
        this.groups.add(group);
        group.setParent(this);
    }
    
    @Override
    public IAlleleSpecies[] getMemberSpecies() {
        return this.members.toArray(new IAlleleSpecies[this.members.size()]);
    }
    
    @Override
    public void addMemberSpecies(final IAlleleSpecies species) {
        this.members.add(species);
    }
}
