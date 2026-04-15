// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.genesis;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.controls.listbox.ControlTextOption;
import binnie.core.gui.ControlGenesisOption;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.gui.minecraft.control.ControlTabIcon;
import binnie.core.api.gui.Alignment;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesType;
import binnie.core.api.gui.events.Event;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.gui.events.EventMouse;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Map;
import binnie.core.gui.controls.tab.ControlTabBar;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import forestry.api.genetics.IChromosomeType;
import binnie.core.genetics.BreedingSystem;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventValueChanged;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.geometry.Area;
import binnie.core.Binnie;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.util.I18N;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.BinnieCore;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.window.Panel;
import binnie.core.genetics.Gene;
import binnie.core.gui.controls.listbox.ControlListBox;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import binnie.core.gui.minecraft.Window;

public class WindowGenesis extends Window
{
    private static final String ACTION_GENESIS = "genesis";
    private ISpeciesRoot root;
    private IAllele[] template;
    private ControlListBox<Gene> geneList;
    private ControlListBox<Gene> geneOptions;
    private Panel panelPickup;
    
    public WindowGenesis(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        super(342, 228, player, inventory, side);
    }
    
    @Override
    protected String getModId() {
        return BinnieCore.getInstance().getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "Genesis";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        new ControlPlayerInventory(this);
        this.setTitle(I18N.localise("binniecore.gui.genesis.title"));
        final ControlTabBar<IBreedingSystem> tabSystems = new GenesisTabSystems(this);
        this.root = Binnie.GENETICS.getActiveSystems().iterator().next().getSpeciesRoot();
        this.template = this.root.getDefaultTemplate();
        final Area one = new Area(32, 28, 170, 100);
        final Area two = new Area(214, 28, 100, 100);
        new Panel(this, one.outset(1), MinecraftGUI.PanelType.BLACK);
        new Panel(this, two.outset(1), MinecraftGUI.PanelType.BLACK);
        this.geneList = new GeneList(this, one);
        this.geneOptions = new GeneOptions(this, two);
        tabSystems.addEventHandler(EventValueChanged.class, EventHandlerOrigin.SELF, tabSystems, event -> {
            final Object value = event.getValue();
            if (!(value instanceof BreedingSystem)) {
                return;
            }
            else {
                final IBreedingSystem breedingSystem = (IBreedingSystem)value;
                this.root = breedingSystem.getSpeciesRoot();
                this.template = this.root.getDefaultTemplate();
                this.refreshTemplate(null);
                return;
            }
        });
        this.geneList.addEventHandler(EventValueChanged.class, EventHandlerOrigin.SELF, this.geneList, event -> {
            final Object value2 = event.getValue();
            if (!(value2 instanceof Gene)) {
                return;
            }
            else {
                final Gene gene = (Gene)value2;
                final Map<IChromosomeType, List<IAllele>> map = Binnie.GENETICS.getChromosomeMap(this.root);
                final List<Gene> options = new ArrayList<Gene>();
                final IChromosomeType chromosomeType = gene.getChromosome();
                final List<IAllele> alleles = map.get(chromosomeType);
                alleles.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final IAllele allele = iterator.next();
                    options.add(new Gene(allele, chromosomeType, this.root));
                }
                this.geneOptions.setOptions(options);
                return;
            }
        });
        this.geneOptions.addEventHandler(EventValueChanged.class, EventHandlerOrigin.SELF, this.geneOptions, event -> {
            final Object value3 = event.getValue();
            if (!(value3 instanceof Gene)) {
                return;
            }
            else {
                final Gene gene2 = (Gene)value3;
                final IChromosomeType chromosomeType2 = gene2.getChromosome();
                final ISpeciesRoot speciesRoot = gene2.getSpeciesRoot();
                final IAllele allele2 = gene2.getAllele();
                if (chromosomeType2 == speciesRoot.getSpeciesChromosomeType()) {
                    this.template = speciesRoot.getTemplate(allele2.getUID());
                }
                else {
                    this.template[chromosomeType2.ordinal()] = allele2;
                }
                this.refreshTemplate(chromosomeType2);
                return;
            }
        });
        this.panelPickup = new Panel(this, 16, 140, 60, 42, MinecraftGUI.PanelType.BLACK);
        this.refreshTemplate(null);
    }
    
    private void refreshTemplate(@Nullable final IChromosomeType selection) {
        final List<Gene> genes = new ArrayList<Gene>();
        final IChromosomeType[] array;
        final IChromosomeType[] chromosomeTypes = array = Binnie.GENETICS.getChromosomeMap(this.root).keySet().toArray(new IChromosomeType[0]);
        for (final IChromosomeType type : array) {
            final IAllele allele = this.template[type.ordinal()];
            if (allele == null) {
                throw new NullPointerException("Allele missing for Chromosome " + type.getName());
            }
            genes.add(new Gene(allele, type, this.root));
        }
        this.geneList.setOptions(genes);
        if (selection != null) {
            this.geneList.setValue(new Gene(this.template[selection.ordinal()], selection, this.root));
        }
        else {
            this.geneOptions.setOptions(new ArrayList<Gene>());
        }
        this.refreshPickup();
    }
    
    private void refreshPickup() {
        this.panelPickup.deleteAllChildren();
        int i = 0;
        final IBreedingSystem system = Binnie.GENETICS.getSystem(this.root);
        for (final ISpeciesType type : system.getActiveTypes()) {
            final IIndividual ind = this.root.templateAsIndividual(this.template);
            ind.analyze();
            final ItemStack stack = this.root.getMemberStack(ind, type);
            final ControlItemDisplay display = new ControlItemDisplay(this.panelPickup, 4 + i % 3 * 18, 4 + i / 3 * 18);
            display.setItemStack(stack);
            display.setTooltip();
            display.addEventHandler((Class<? super Event>)EventMouse.Down.class, EventHandlerOrigin.SELF, display, event -> {
                final NBTTagCompound nbt = new NBTTagCompound();
                stack.func_77955_b(nbt);
                Window.get(event.getOrigin()).sendClientAction("genesis", nbt);
                return;
            });
            ++i;
        }
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        super.receiveGuiNBTOnServer(player, name, nbt);
        if (name.equals("genesis")) {
            final ItemStack stack = new ItemStack(nbt);
            final InventoryPlayer inventoryPlayer = player.field_71071_by;
            final ItemStack playerStack = inventoryPlayer.func_70445_o();
            if (stack.func_190926_b()) {
                return;
            }
            if (playerStack.func_190926_b()) {
                inventoryPlayer.func_70437_b(stack);
            }
            else if (playerStack.func_77969_a(stack) && ItemStack.func_77970_a(playerStack, stack)) {
                final int fit = stack.func_77976_d() - (stack.func_190916_E() + playerStack.func_190916_E());
                if (fit >= 0) {
                    stack.func_190917_f(playerStack.func_190916_E());
                    inventoryPlayer.func_70437_b(stack);
                }
            }
            player.field_71070_bA.func_75142_b();
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).func_71113_k();
            }
        }
    }
    
    private static class GenesisTabSystems extends ControlTabBar<IBreedingSystem>
    {
        public GenesisTabSystems(final WindowGenesis windowGenesis) {
            super(windowGenesis, 8, 28, 23, 100, Alignment.LEFT, Binnie.GENETICS.getActiveSystems(), GenesisTabIcon::new);
        }
        
        private static class GenesisTabIcon extends ControlTabIcon<IBreedingSystem>
        {
            public GenesisTabIcon(final int x, final int y, final int w, final int h, final IBreedingSystem value) {
                super(x, y, w, h, value);
            }
            
            @Override
            public ItemStack getItemStack() {
                final ISpeciesType type = ((IBreedingSystem)this.value).getDefaultType();
                final IIndividual ind = ((IBreedingSystem)this.value).getDefaultIndividual();
                return ((IBreedingSystem)this.value).getSpeciesRoot().getMemberStack(ind, type);
            }
            
            @Override
            public String getName() {
                return ((IBreedingSystem)this.value).getName();
            }
            
            @Override
            public int getOutlineColour() {
                return ((IBreedingSystem)this.value).getColour();
            }
            
            @Override
            public boolean hasOutline() {
                return true;
            }
        }
    }
    
    private static class GeneList extends ControlListBox<Gene>
    {
        public GeneList(final WindowGenesis windowGenesis, final Area one) {
            super(windowGenesis, one.xPos(), one.yPos(), one.width(), one.height(), 10);
        }
        
        @Override
        public IWidget createOption(final Gene value, final int y) {
            return new ControlGenesisOption(((ControlScrollableContent<ControlList<Gene>>)this).getContent(), value, y);
        }
    }
    
    private static class GeneOptions extends ControlListBox<Gene>
    {
        public GeneOptions(final WindowGenesis windowGenesis, final Area two) {
            super(windowGenesis, two.xPos(), two.yPos(), two.width(), two.height(), 10);
        }
        
        @Override
        public IWidget createOption(final Gene value, final int y) {
            return new ControlTextOption<Object>(((ControlScrollableContent<ControlList<Gene>>)this).getContent(), value, y);
        }
    }
}
