// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.genetics.mutations.EnumMutateChance;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.apiculture.IApiaristTracker;
import javax.annotation.Nullable;
import net.minecraft.inventory.Slot;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import forestry.core.gui.buttons.IButtonTextureSet;
import forestry.core.gui.buttons.GuiBetterButton;
import forestry.core.gui.buttons.StandardButtonTextureSets;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import net.minecraft.client.renderer.RenderHelper;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import java.util.Iterator;
import forestry.api.genetics.IIndividual;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.inventory.Container;

public class GuiNaturalistInventory extends GuiForestry<Container>
{
    private final ISpeciesRoot speciesRoot;
    private final IBreedingTracker breedingTracker;
    private final HashMap<String, ItemStack> iconStacks;
    private final int pageCurrent;
    private final int pageMax;
    
    public GuiNaturalistInventory(final ISpeciesRoot speciesRoot, final EntityPlayer player, final Container container, final int page, final int maxPages) {
        super("textures/gui/apiaristinventory.png", container);
        this.iconStacks = new HashMap<String, ItemStack>();
        this.speciesRoot = speciesRoot;
        this.pageCurrent = page;
        this.pageMax = maxPages;
        this.field_146999_f = 196;
        this.field_147000_g = 202;
        for (final IIndividual individual : speciesRoot.getIndividualTemplates()) {
            this.iconStacks.put(individual.getIdent(), speciesRoot.getMemberStack(individual, speciesRoot.getIconType()));
        }
        this.breedingTracker = speciesRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        super.func_146976_a(f, i, j);
        final String header = Translator.translateToLocal("for.gui.page") + " " + (this.pageCurrent + 1) + "/" + this.pageMax;
        this.field_146289_q.func_78276_b(header, this.field_147003_i + 95 + this.textLayout.getCenteredOffset(header, 98), this.field_147009_r + 10, ColourProperties.INSTANCE.get("gui.title"));
        final IIndividual individual = this.getIndividualAtPosition(i, j);
        if (individual == null) {
            this.displayBreedingStatistics(10);
        }
        if (individual != null) {
            RenderHelper.func_74520_c();
            this.textLayout.startPage();
            this.displaySpeciesInformation(true, individual.getGenome().getPrimary(), this.iconStacks.get(individual.getIdent()), 10);
            if (!individual.isPureBred(EnumTreeChromosome.SPECIES)) {
                this.displaySpeciesInformation(individual.isAnalyzed(), individual.getGenome().getSecondary(), this.iconStacks.get(individual.getGenome().getSecondary().getUID()), 10);
            }
            this.textLayout.endPage();
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(new GuiBetterButton(1, this.field_147003_i + 99, this.field_147009_r + 7, StandardButtonTextureSets.LEFT_BUTTON_SMALL));
        this.field_146292_n.add(new GuiBetterButton(2, this.field_147003_i + 180, this.field_147009_r + 7, StandardButtonTextureSets.RIGHT_BUTTON_SMALL));
    }
    
    private static void flipPage(final int page) {
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(page, 0));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 1 && this.pageCurrent > 0) {
            flipPage(this.pageCurrent - 1);
        }
        else if (guibutton.field_146127_k == 2 && this.pageCurrent < this.pageMax - 1) {
            flipPage(this.pageCurrent + 1);
        }
    }
    
    @Nullable
    private IIndividual getIndividualAtPosition(final int x, final int y) {
        final Slot slot = this.func_146975_c(x, y);
        if (slot == null) {
            return null;
        }
        if (!slot.func_75216_d()) {
            return null;
        }
        if (!slot.func_75211_c().func_77942_o()) {
            return null;
        }
        if (!this.speciesRoot.isMember(slot.func_75211_c())) {
            return null;
        }
        return this.speciesRoot.getMember(slot.func_75211_c());
    }
    
    private void displayBreedingStatistics(final int x) {
        this.textLayout.startPage();
        this.textLayout.drawLine(Translator.translateToLocal("for.gui.speciescount") + ": " + this.breedingTracker.getSpeciesBred() + "/" + this.speciesRoot.getSpeciesCount(), x);
        this.textLayout.newLine();
        this.textLayout.newLine();
        if (this.breedingTracker instanceof IApiaristTracker) {
            final IApiaristTracker tracker = (IApiaristTracker)this.breedingTracker;
            this.textLayout.drawLine(Translator.translateToLocal("for.gui.queens") + ": " + tracker.getQueenCount(), x);
            this.textLayout.newLine();
            this.textLayout.drawLine(Translator.translateToLocal("for.gui.princesses") + ": " + tracker.getPrincessCount(), x);
            this.textLayout.newLine();
            this.textLayout.drawLine(Translator.translateToLocal("for.gui.drones") + ": " + tracker.getDroneCount(), x);
            this.textLayout.newLine();
        }
        this.textLayout.endPage();
    }
    
    private void displaySpeciesInformation(final boolean analyzed, final IAlleleSpecies species, final ItemStack iconStack, final int x) {
        if (!analyzed) {
            this.textLayout.drawLine(Translator.translateToLocal("for.gui.unknown"), x);
            return;
        }
        this.textLayout.drawLine(species.getAlleleName(), x);
        GuiUtil.drawItemStack(this, iconStack, this.field_147003_i + x + 69, this.field_147009_r + this.textLayout.getLineY() - 2);
        this.textLayout.newLine();
        final int columnWidth = 16;
        int column = 10;
        for (final IMutation combination : this.speciesRoot.getCombinations(species)) {
            if (combination.isSecret()) {
                continue;
            }
            if (this.breedingTracker.isDiscovered(combination)) {
                this.drawMutationIcon(combination, species, column);
            }
            else {
                this.drawUnknownIcon(combination, column);
            }
            column += columnWidth;
            if (column <= 75) {
                continue;
            }
            column = 10;
            this.textLayout.newLine(18);
        }
        this.textLayout.newLine();
        this.textLayout.newLine();
    }
    
    private void drawMutationIcon(final IMutation combination, final IAlleleSpecies species, final int x) {
        GuiUtil.drawItemStack(this, this.iconStacks.get(combination.getPartner(species).getUID()), this.field_147003_i + x, this.field_147009_r + this.textLayout.getLineY());
        int line = 48;
        final EnumMutateChance chance = EnumMutateChance.rateChance(combination.getBaseChance());
        int column;
        if (chance == EnumMutateChance.HIGHEST) {
            line += 16;
            column = 228;
        }
        else if (chance == EnumMutateChance.HIGHER) {
            line += 16;
            column = 212;
        }
        else if (chance == EnumMutateChance.HIGH) {
            line += 16;
            column = 196;
        }
        else if (chance == EnumMutateChance.NORMAL) {
            line += 0;
            column = 228;
        }
        else if (chance == EnumMutateChance.LOW) {
            line += 0;
            column = 212;
        }
        else {
            line += 0;
            column = 196;
        }
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + this.textLayout.getLineY(), column, line, 16, 16);
    }
    
    private void drawUnknownIcon(final IMutation mutation, final int x) {
        final float chance = mutation.getBaseChance();
        int line;
        int column;
        if (chance >= 20.0f) {
            line = 16;
            column = 228;
        }
        else if (chance >= 15.0f) {
            line = 16;
            column = 212;
        }
        else if (chance >= 12.0f) {
            line = 16;
            column = 196;
        }
        else if (chance >= 10.0f) {
            line = 0;
            column = 228;
        }
        else if (chance >= 5.0f) {
            line = 0;
            column = 212;
        }
        else {
            line = 0;
            column = 196;
        }
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + this.textLayout.getLineY(), column, line, 16, 16);
    }
    
    @Override
    protected void addLedgers() {
        this.addHintLedger("naturalist.chest");
    }
}
