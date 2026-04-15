// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine;

import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.util.I18N;
import binnie.core.machines.errors.EnumErrorType;
import javax.annotation.Nullable;
import binnie.core.machines.errors.IErrorStateDefinition;

public enum GeneticsErrorCode implements IErrorStateDefinition
{
    NO_OWNER("no.owner"), 
    NO_INDIVIDUAL("no.individual", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    NO_SERUM("no.serum", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    INVALID_SERUM("invalid.serum", (IErrorStateDefinition)CoreErrorCode.INVALID_ITEM), 
    INVALID_SERUM_MISMATCH("invalid.serum.mismatch", (IErrorStateDefinition)GeneticsErrorCode.INVALID_SERUM), 
    INVALID_SERUM_NO("invalid.serum.no.genes", (IErrorStateDefinition)GeneticsErrorCode.INVALID_SERUM), 
    DEFUNCT_SERUM("defunct.serum", (IErrorStateDefinition)CoreErrorCode.INVALID_ITEM), 
    EMPTY_SERUM("empty.serum", (IErrorStateDefinition)CoreErrorCode.INVALID_ITEM), 
    NO_ENZYME("no.enzyme", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    ACCLIMATISER_NO_ITEM("acclimatiser.no.item", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    ACCLIMATISER_CAN_NOT_WORK(".acclimatiser.can.not.acclimatise", (IErrorStateDefinition)CoreErrorCode.INVALID_ITEM), 
    ANALYSER_NO_ITEM("analyser.no.item", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    ANALYSER_ALREADY_ANALYSED("analyser.already.analysed", EnumErrorType.ITEM), 
    ANALYSER_INSUFFICIENT_DYE("analyser.insufficient.dye", EnumErrorType.ITEM), 
    GENEPOOL_INSUFFICIENT_ETHANOL("genepool.insufficient.ethanol", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    GENEPOOL_INSUFFICIENT_ENZYME("genepool.insufficient.enzyme", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    INCUBATOR_INSUFFICIENT_LIQUID("incubator.insufficient.liquid", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    INOCULATOR_INSUFFICIENT_VECTOR("insufficient.vector", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    ISOLATOR_INSUFFICIENT_ETHANOL("isolator.insufficient.ethanol", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    ISOLATOR_NO_ROOM("isolator.no.room", (IErrorStateDefinition)CoreErrorCode.NO_SPACE), 
    ISOLATOR_NO_EMPTY_SEQUENCER("isolator.no.empty.sequencer", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    POLYMERISER_NO_ITEM("polymeriser.no.item", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    POLYMERISER_ITEM_FILLED("polymeriser.item.filled", (IErrorStateDefinition)CoreErrorCode.INVALID_ITEM), 
    POLYMERISER_INSUFFICIENT_DNA("polymeriser.insufficient.dna", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    POLYMERISER_INSUFFICIENT_BACTERIA("polymeriser.insufficient.bacteria", (IErrorStateDefinition)CoreErrorCode.INSUFFICIENT_LIQUID), 
    SEQUENCER_INSUFFICIENT_DYE("sequencer.insufficient.dye", (IErrorStateDefinition)CoreErrorCode.NO_ITEM), 
    SEQUENCER_NO_SPACE("sequencer.no.space", (IErrorStateDefinition)CoreErrorCode.NO_SPACE), 
    SEQUENCER_NO_DNA("sequencer.no.dna", (IErrorStateDefinition)CoreErrorCode.NO_ITEM);
    
    private final String name;
    @Nullable
    private final IErrorStateDefinition parent;
    @Nullable
    private final EnumErrorType type;
    
    private GeneticsErrorCode(final String name) {
        this(name, null, EnumErrorType.NONE);
    }
    
    private GeneticsErrorCode(final String name, final EnumErrorType type) {
        this(name, null, type);
    }
    
    private GeneticsErrorCode(final String name, final IErrorStateDefinition parent) {
        this(name, parent, EnumErrorType.NONE);
    }
    
    private GeneticsErrorCode(final String name, final IErrorStateDefinition parent, final EnumErrorType type) {
        this.name = name;
        this.parent = parent;
        this.type = type;
    }
    
    @Override
    public String getUID() {
        return "genetics:" + this.name;
    }
    
    @Override
    public String getDescription() {
        return I18N.localise("genetics.errors." + this.name + ".desc");
    }
    
    @Override
    public String getName() {
        if (this.parent != null) {
            return this.parent.getName();
        }
        return I18N.localise("genetics.errors." + this.name + ".name");
    }
    
    @Override
    public EnumErrorType getType() {
        if (this.parent != null) {
            return this.parent.getType();
        }
        return this.type;
    }
}
