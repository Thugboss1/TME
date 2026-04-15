// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.craftgui;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.gui.minecraft.control.ControlTabIcon;
import binnie.core.gui.controls.tab.ControlTab;
import binnie.genetics.Genetics;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlText;
import forestry.api.genetics.IAllele;
import java.util.List;
import forestry.api.genetics.IChromosomeType;
import java.util.Map;
import java.util.Collection;
import binnie.core.gui.controls.tab.ControlTabBar;
import java.util.Arrays;
import binnie.core.api.gui.Alignment;
import binnie.core.Binnie;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventTextEdit;
import binnie.core.gui.controls.ControlTextEdit;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.window.Panel;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.genetics.BreedingSystem;
import binnie.core.gui.events.EventValueChanged;
import binnie.genetics.genetics.GeneTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import binnie.core.api.genetics.IGene;
import binnie.genetics.genetics.Engineering;
import binnie.core.genetics.Gene;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.window.WindowMachine;

public class WindowGeneBank extends WindowMachine
{
    private final boolean master;
    private ControlGeneScroll genes;
    
    public WindowGeneBank(final EntityPlayer player, final IInventory inventory, final Side side) {
        this(player, inventory, side, false);
    }
    
    public WindowGeneBank(final EntityPlayer player, final IInventory inventory, final Side side, final boolean master) {
        super(320, 224, player, inventory, side);
        this.master = master;
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        super.receiveGuiNBTOnServer(player, name, nbt);
        if (name.equals("gene-select")) {
            final Gene gene = new Gene(nbt.func_74775_l("gene"));
            final ItemStack held = this.getHeldItemStack();
            final ItemStack converted = Engineering.addGene(held, gene);
            this.getPlayer().field_71071_by.func_70437_b(converted);
            this.getPlayer().field_71071_by.func_70296_d();
            if (this.getPlayer() instanceof EntityPlayerMP) {
                ((EntityPlayerMP)this.getPlayer()).func_71120_a(player.field_71069_bz);
            }
        }
    }
    
    @Override
    public void initialiseServer() {
        final GeneTracker tracker = GeneTracker.getTracker(this.getWorld(), this.getUsername());
        if (tracker != null) {
            tracker.synchToPlayer(this.getPlayer());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        super.initialiseClient();
        this.addEventHandler(EventValueChanged.class, event -> {
            if (event.getValue() instanceof BreedingSystem) {
                this.genes.setValue(event.getValue());
            }
            return;
        });
        int x = 16;
        final int y = 32;
        new ControlPlayerInventory(this, x, 32);
        x += 124;
        int boxX = x;
        final int geneBoxWidth = 120;
        new Panel(this, boxX + 24, 32, 120, 120, MinecraftGUI.PanelType.BLACK);
        new Panel(this, boxX + 24 + 120, 32, 14, 120, MinecraftGUI.PanelType.GRAY);
        final ControlScrollableContent<ControlGeneScroll> scroll = new ControlScrollableContent<ControlGeneScroll>(this, boxX + 24 + 2, 34, 130, 116, 12);
        final ControlTextEdit edit = new ControlTextEdit(this, boxX + 27 + 120 - 70, 18, 80, 12);
        this.addEventHandler(EventTextEdit.class, EventHandlerOrigin.SELF, edit, event -> {
            String value = event.getValue();
            if (value == null) {
                value = "";
            }
            this.genes.setFilter(value);
            return;
        });
        scroll.setScrollableContent(this.genes = new ControlGeneScroll(scroll, 1, 1, 120, 116));
        this.genes.setGenes(Binnie.GENETICS.getFirstActiveSystem());
        final ControlTabBar<IBreedingSystem> tabBar = new GeneBankTabBar(this, boxX);
        tabBar.setValue(Binnie.GENETICS.getFirstActiveSystem());
        boxX -= 8;
        final ControlTabBar<String> infoTabs = new ControlTabBar<String>(this, boxX + 8, 160, 16, 50, Alignment.LEFT, Arrays.asList("Info", "Stats", "Ranking"));
        final Panel panelProject = new Panel(this, boxX + 24, 160, 140, 50, MinecraftGUI.PanelType.BLACK);
        int totalGenes = 0;
        int seqGenes = 0;
        for (final IBreedingSystem system : Binnie.GENETICS.getActiveSystems()) {
            final GeneTracker tracker = GeneTracker.getTracker(this.getWorld(), this.getUsername());
            final Map<IChromosomeType, List<IAllele>> genes = Binnie.GENETICS.getChromosomeMap(system.getSpeciesRoot());
            for (final Map.Entry<IChromosomeType, List<IAllele>> entry : genes.entrySet()) {
                totalGenes += entry.getValue().size();
                for (final IAllele allele : entry.getValue()) {
                    final Gene gene = new Gene(allele, entry.getKey(), system.getSpeciesRoot());
                    if (tracker.isSequenced(gene)) {
                        ++seqGenes;
                    }
                }
            }
        }
        new ControlText(panelProject, new Point(4, 4), "§nFull Genome Project");
        new ControlText(panelProject, new Point(4, 18), "§oSequenced §r" + seqGenes + '/' + totalGenes + " §oGenes");
    }
    
    @Override
    public String getTitle() {
        return "Gene Bank";
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "GeneBank";
    }
    
    public boolean isMaster() {
        return this.master;
    }
    
    public static class ChromosomeType
    {
        IChromosomeType chromosome;
        IBreedingSystem system;
        
        public ChromosomeType(final IChromosomeType chromosome, final IBreedingSystem system) {
            this.chromosome = chromosome;
            this.system = system;
        }
        
        @Override
        public String toString() {
            return this.system.getChromosomeName(this.chromosome);
        }
    }
    
    private static class GeneBankTabBar extends ControlTabBar<IBreedingSystem>
    {
        public GeneBankTabBar(final WindowGeneBank windowGeneBank, final int boxX) {
            super(windowGeneBank, boxX, 32, 24, 120, Alignment.LEFT, Binnie.GENETICS.getActiveSystems(), (x, y, w, h, value) -> new GeneBankTab(windowGeneBank, x, y, w, h, value));
        }
        
        private static class GeneBankTab extends ControlTabIcon<IBreedingSystem>
        {
            private final WindowGeneBank windowGeneBank;
            
            public GeneBankTab(final WindowGeneBank windowGeneBank, final int x, final int y, final int w, final int h, final IBreedingSystem value) {
                super(x, y, w, h, value);
                this.windowGeneBank = windowGeneBank;
            }
            
            @Override
            public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
                tooltip.add(this.getValue().toString());
                int totalGenes = 0;
                int seqGenes = 0;
                final GeneTracker tracker = GeneTracker.getTracker(this.windowGeneBank.getWorld(), this.windowGeneBank.getUsername());
                final Map<IChromosomeType, List<IAllele>> genes = Binnie.GENETICS.getChromosomeMap(this.getValue().getSpeciesRoot());
                for (final Map.Entry<IChromosomeType, List<IAllele>> entry : genes.entrySet()) {
                    totalGenes += entry.getValue().size();
                    for (final IAllele allele : entry.getValue()) {
                        final Gene gene = new Gene(allele, entry.getKey(), this.getValue().getSpeciesRoot());
                        if (tracker.isSequenced(gene)) {
                            ++seqGenes;
                        }
                    }
                }
                tooltip.add(seqGenes + 47 + totalGenes + " Genes");
            }
        }
    }
}
