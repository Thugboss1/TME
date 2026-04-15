// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Iterator;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtWritable;

public class EscritoireGameBoard implements INbtWritable, IStreamable
{
    private static final Random rand;
    private static final int TOKEN_COUNT_MAX = 22;
    private static final int TOKEN_COUNT_MIN = 6;
    private final List<EscritoireGameToken> gameTokens;
    private int tokenCount;
    
    public EscritoireGameBoard() {
        this.gameTokens = new ArrayList<EscritoireGameToken>(22);
    }
    
    public EscritoireGameBoard(final NBTTagCompound nbt) {
        this.gameTokens = new ArrayList<EscritoireGameToken>(22);
        this.tokenCount = nbt.func_74762_e("TokenCount");
        if (this.tokenCount > 0) {
            final EscritoireGameToken[] tokens = new EscritoireGameToken[this.tokenCount];
            final NBTTagList nbttaglist = nbt.func_150295_c("GameTokens", 10);
            for (int j = 0; j < nbttaglist.func_74745_c(); ++j) {
                final NBTTagCompound nbttagcompound2 = nbttaglist.func_150305_b(j);
                final int index = nbttagcompound2.func_74771_c("Slot");
                tokens[index] = new EscritoireGameToken(nbttagcompound2);
            }
            Collections.addAll(this.gameTokens, tokens);
        }
    }
    
    public boolean initialize(final ItemStack specimen) {
        final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(specimen);
        if (individual == null) {
            return false;
        }
        final IGenome genome = individual.getGenome();
        final ISpeciesRoot root = genome.getPrimary().getRoot();
        this.tokenCount = getTokenCount(genome);
        for (int i = 0; i < this.tokenCount / 2; ++i) {
            final IAllele[] randomTemplate = root.getRandomTemplate(EscritoireGameBoard.rand);
            final String speciesUid = randomTemplate[root.getSpeciesChromosomeType().ordinal()].getUID();
            this.gameTokens.add(new EscritoireGameToken(speciesUid));
            this.gameTokens.add(new EscritoireGameToken(speciesUid));
        }
        Collections.shuffle(this.gameTokens);
        return true;
    }
    
    @Nullable
    public EscritoireGameToken getToken(final int index) {
        if (index >= this.tokenCount) {
            return null;
        }
        return this.gameTokens.get(index);
    }
    
    public int getTokenCount() {
        return this.tokenCount;
    }
    
    public void hideProbedTokens() {
        for (final EscritoireGameToken token : this.gameTokens) {
            if (token.isProbed()) {
                token.setProbed(false);
            }
        }
    }
    
    private List<EscritoireGameToken> getUnrevealedTokens() {
        final List<EscritoireGameToken> unrevealed = new ArrayList<EscritoireGameToken>();
        for (final EscritoireGameToken token : this.gameTokens) {
            if (!token.isVisible()) {
                unrevealed.add(token);
            }
        }
        return unrevealed;
    }
    
    @Nullable
    private EscritoireGameToken getSelected() {
        for (final EscritoireGameToken token : this.gameTokens) {
            if (token.isSelected()) {
                return token;
            }
        }
        return null;
    }
    
    private boolean isBoardCleared() {
        for (final EscritoireGameToken token : this.gameTokens) {
            if (!token.isMatched()) {
                return false;
            }
        }
        return true;
    }
    
    public void probe() {
        final List<EscritoireGameToken> tokens = this.getUnrevealedTokens();
        final int index = EscritoireGameBoard.rand.nextInt(tokens.size());
        final EscritoireGameToken token = tokens.get(index);
        token.setProbed(true);
    }
    
    public EscritoireGame.Status choose(final EscritoireGameToken token) {
        EscritoireGame.Status status = EscritoireGame.Status.PLAYING;
        if (token.isMatched() || token.isSelected()) {
            return status;
        }
        final EscritoireGameToken selected = this.getSelected();
        if (selected == null) {
            token.setSelected();
            this.hideProbedTokens();
        }
        else if (token.matches(selected)) {
            selected.setMatched();
            token.setMatched();
            if (this.isBoardCleared()) {
                status = EscritoireGame.Status.SUCCESS;
            }
            this.hideProbedTokens();
        }
        else {
            token.setFailed();
            selected.setFailed();
            status = EscritoireGame.Status.FAILURE;
        }
        return status;
    }
    
    public void reset() {
        this.gameTokens.clear();
        this.tokenCount = 0;
    }
    
    private static int getTokenCount(final IGenome genome) {
        final IAlleleSpecies species1 = genome.getPrimary();
        final IAlleleSpecies species2 = genome.getSecondary();
        int tokenCount = species1.getComplexity() + species2.getComplexity();
        if (tokenCount % 2 != 0) {
            tokenCount = Math.round(tokenCount / 2.0f) * 2;
        }
        if (tokenCount > 22) {
            tokenCount = 22;
        }
        else if (tokenCount < 6) {
            tokenCount = 6;
        }
        return tokenCount;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        if (this.tokenCount > 0) {
            nbttagcompound.func_74768_a("TokenCount", this.tokenCount);
            final NBTTagList nbttaglist = new NBTTagList();
            for (int i = 0; i < this.tokenCount; ++i) {
                final EscritoireGameToken token = this.gameTokens.get(i);
                if (token != null) {
                    final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                    nbttagcompound2.func_74774_a("Slot", (byte)i);
                    token.writeToNBT(nbttagcompound2);
                    nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
                }
            }
            nbttagcompound.func_74782_a("GameTokens", (NBTBase)nbttaglist);
        }
        else {
            nbttagcompound.func_74768_a("TokenCount", 0);
        }
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.tokenCount);
        data.writeStreamables(this.gameTokens);
    }
    
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        this.tokenCount = data.func_150792_a();
        data.readStreamables(this.gameTokens, EscritoireGameToken::new);
    }
    
    static {
        rand = new Random();
    }
}
