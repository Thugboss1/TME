// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.utils.Translator;
import forestry.core.utils.ColourUtil;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtWritable;

public class EscritoireGameToken implements INbtWritable, IStreamable
{
    private static final String[] OVERLAY_NONE;
    private static final String[] OVERLAY_FAILED;
    private static final String[] OVERLAY_SELECTED;
    @Nullable
    private IIndividual tokenIndividual;
    private ItemStack tokenStack;
    private State state;
    
    public EscritoireGameToken(final PacketBufferForestry data) {
        this.tokenStack = ItemStack.field_190927_a;
        this.state = State.UNREVEALED;
        this.readData(data);
    }
    
    public EscritoireGameToken(final String speciesUid) {
        this.tokenStack = ItemStack.field_190927_a;
        this.state = State.UNREVEALED;
        this.setTokenSpecies(speciesUid);
    }
    
    public EscritoireGameToken(final NBTTagCompound nbttagcompound) {
        this.tokenStack = ItemStack.field_190927_a;
        this.state = State.UNREVEALED;
        if (nbttagcompound.func_74764_b("state")) {
            final int stateOrdinal = nbttagcompound.func_74762_e("state");
            this.state = State.values()[stateOrdinal];
        }
        if (nbttagcompound.func_74764_b("tokenSpecies")) {
            final String speciesUid = nbttagcompound.func_74779_i("tokenSpecies");
            this.setTokenSpecies(speciesUid);
        }
    }
    
    private void setTokenSpecies(final String speciesUid) {
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(speciesUid);
        if (allele instanceof IAlleleSpecies) {
            final IAlleleSpecies species = (IAlleleSpecies)allele;
            final ISpeciesRoot root = species.getRoot();
            final IAllele[] template = root.getTemplate(species);
            this.tokenIndividual = root.templateAsIndividual(template);
            this.tokenStack = root.getMemberStack(this.tokenIndividual, root.getIconType());
        }
    }
    
    public ItemStack getTokenStack() {
        return this.tokenStack;
    }
    
    public boolean isVisible() {
        return this.state != State.UNREVEALED;
    }
    
    public boolean isProbed() {
        return this.state == State.PROBED;
    }
    
    public boolean isMatched() {
        return this.state == State.MATCHED;
    }
    
    public boolean isSelected() {
        return this.state == State.SELECTED;
    }
    
    public void setFailed() {
        this.state = State.FAILED;
    }
    
    public void setProbed(final boolean probed) {
        if (probed) {
            this.state = State.PROBED;
        }
        else {
            this.state = State.UNREVEALED;
        }
    }
    
    public void setSelected() {
        this.state = State.SELECTED;
    }
    
    public void setMatched() {
        this.state = State.MATCHED;
    }
    
    public int getTokenColour() {
        if (this.tokenIndividual == null || !this.isVisible()) {
            return 16777215;
        }
        final int iconColor = this.tokenIndividual.getGenome().getPrimary().getSpriteColour(0);
        if (this.state == State.MATCHED) {
            return ColourUtil.multiplyRGBComponents(iconColor, 0.7f);
        }
        return iconColor;
    }
    
    public String getTooltip() {
        return this.tokenStack.func_190926_b() ? Translator.translateToLocal("for.gui.unknown") : this.tokenStack.func_82833_r();
    }
    
    public String[] getOverlayIcons() {
        switch (this.state) {
            case FAILED: {
                return EscritoireGameToken.OVERLAY_FAILED;
            }
            case SELECTED: {
                return EscritoireGameToken.OVERLAY_SELECTED;
            }
            default: {
                return EscritoireGameToken.OVERLAY_NONE;
            }
        }
    }
    
    public boolean matches(final EscritoireGameToken other) {
        return ItemStack.func_77989_b(this.tokenStack, other.getTokenStack());
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("state", this.state.ordinal());
        if (this.tokenIndividual != null) {
            nbttagcompound.func_74778_a("tokenSpecies", this.tokenIndividual.getGenome().getPrimary().getUID());
        }
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.writeEnum(this.state, State.VALUES);
        if (this.tokenIndividual != null) {
            data.writeBoolean(true);
            data.func_180714_a(this.tokenIndividual.getGenome().getPrimary().getUID());
        }
        else {
            data.writeBoolean(false);
        }
    }
    
    @Override
    public void readData(final PacketBufferForestry data) {
        this.state = data.readEnum(State.VALUES);
        if (data.readBoolean()) {
            final String speciesUid = data.readString();
            this.setTokenSpecies(speciesUid);
        }
    }
    
    static {
        OVERLAY_NONE = new String[0];
        OVERLAY_FAILED = new String[] { "errors/errored" };
        OVERLAY_SELECTED = new String[] { "errors/unknown" };
    }
    
    private enum State
    {
        UNREVEALED, 
        PROBED, 
        SELECTED, 
        MATCHED, 
        FAILED;
        
        public static final State[] VALUES;
        
        static {
            VALUES = values();
        }
    }
}
