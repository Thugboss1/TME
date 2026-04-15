// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines;

import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.util.I18N;
import binnie.core.machines.errors.EnumErrorType;
import javax.annotation.Nullable;
import binnie.core.machines.errors.IErrorStateDefinition;

public enum ExtraTreesErrorCode implements IErrorStateDefinition
{
    BREWERY_NO_RECIPE("brewery.no.recipe", (IErrorStateDefinition)CoreErrorCode.NO_RECIPE), 
    BREWERY_INSUFFICIENT_INGREDIENTS("brewery.insufficient.ingredients"), 
    DISTILLERY_INSUFFICIENT_LIQUID("distillery.insufficient.liquid", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    FRUITPRESS_NO_FRUIT("press.no.fruit", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    LUMBERMILL_INSUFFICIENT_WATER("lumbermill.insufficient.water", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    LUMBERMILL_NO_WOOD("lumbermill.no.wood", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    LUMBERMILL_NO_SPACE_BARK("lumbermill.space.bark", (IErrorStateDefinition)CoreErrorCode.NO_SPACE), 
    LUMBERMILL_NO_SPACE_PLANKS("lumbermill.space.planks", (IErrorStateDefinition)CoreErrorCode.NO_SPACE), 
    LUMBERMILL_NO_SPACE_SAW_DUST("lumbermill.space.saw_dust", (IErrorStateDefinition)CoreErrorCode.NO_SPACE);
    
    private final String name;
    @Nullable
    private final IErrorStateDefinition parent;
    @Nullable
    private final EnumErrorType type;
    
    private ExtraTreesErrorCode(final String name) {
        this(name, null, EnumErrorType.NONE);
    }
    
    private ExtraTreesErrorCode(final String name, final IErrorStateDefinition parent) {
        this(name, parent, EnumErrorType.NONE);
    }
    
    private ExtraTreesErrorCode(final String name, final IErrorStateDefinition parent, final EnumErrorType type) {
        this.name = name;
        this.parent = parent;
        this.type = type;
    }
    
    @Override
    public String getUID() {
        return "extratrees:" + this.name;
    }
    
    @Override
    public String getDescription() {
        return I18N.localise("extratrees.errors." + this.name + ".desc");
    }
    
    @Override
    public String getName() {
        if (this.parent != null) {
            return this.parent.getName();
        }
        return I18N.localise("extratrees.errors." + this.name + ".name");
    }
    
    @Nullable
    @Override
    public EnumErrorType getType() {
        if (this.parent != null) {
            return this.parent.getType();
        }
        return this.type;
    }
}
