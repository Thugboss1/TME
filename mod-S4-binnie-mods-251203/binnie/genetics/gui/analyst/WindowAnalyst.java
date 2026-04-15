// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.gui.controls.ControlTextCentered;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import binnie.core.gui.minecraft.WindowInventory;
import binnie.core.genetics.ManagerGenetics;
import binnie.genetics.api.analyst.IAnalystPagePlugin;
import binnie.core.util.Log;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import binnie.core.gui.events.EventKey;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.InventoryType;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.gui.Widget;
import binnie.core.util.I18N;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Iterator;
import binnie.core.Binnie;
import binnie.genetics.modules.ModuleMachine;
import binnie.genetics.item.GeneticsItems;
import binnie.core.machines.inventory.SlotValidator;
import binnie.genetics.Genetics;
import binnie.genetics.core.GeneticsGUI;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.control.ControlSlide;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.ITitledWidget;
import java.util.List;
import binnie.core.gui.window.Panel;
import binnie.core.gui.controls.core.Control;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import javax.annotation.Nullable;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.Window;

public class WindowAnalyst extends Window
{
    @Nullable
    private IWidget baseWidget;
    private ControlScrollableContent leftPage;
    private ControlScrollableContent rightPage;
    @Nullable
    private Control tabBar;
    private Panel analystPanel;
    private final List<ITitledWidget> analystPages;
    @Nullable
    private IArea analystPageSize;
    private final boolean isDatabase;
    private final boolean isMaster;
    private final boolean lockedSearch;
    @Nullable
    private IIndividual current;
    @Nullable
    private IBreedingSystem currentSystem;
    private Control analystNone;
    private ControlSlide slideUpInv;
    
    public WindowAnalyst(final EntityPlayer player, @Nullable final IInventory inventory, final Side side, final boolean database, final boolean master) {
        super(312, 230, player, inventory, side);
        this.analystPages = new ArrayList<ITitledWidget>();
        this.isDatabase = database;
        this.isMaster = master;
        this.lockedSearch = this.isDatabase;
    }
    
    public static GeneticsGUI.WindowFactory create(final boolean database, final boolean master) {
        return (player, inventory, side) -> new WindowAnalyst(player, inventory, side, database, master);
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "Analyst";
    }
    
    private void setupValidators() {
        if (!this.isDatabase) {
            this.getWindowInventory().setValidator(0, new AnalystSlotValidator(this));
            this.getWindowInventory().setValidator(1, new SlotValidator.Item(GeneticsItems.DNADye.get(1), ModuleMachine.getSpriteDye()));
        }
    }
    
    @Override
    public void initialiseServer() {
        for (final IBreedingSystem system : Binnie.GENETICS.getActiveSystems()) {
            final ISpeciesRoot root = system.getSpeciesRoot();
            if (root != null) {
                final IBreedingTracker tracker = root.getBreedingTracker(this.getWorld(), this.getUsername());
                if (tracker == null) {
                    continue;
                }
                tracker.synchToPlayer(this.getPlayer());
            }
        }
        this.getWindowInventory().createSlot(0);
        this.getWindowInventory().createSlot(1);
        this.setupValidators();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle(this.isDatabase ? (this.isMaster ? I18N.localise("genetics.gui.registry.master.title") : I18N.localise("genetics.gui.registry.title")) : I18N.localise("genetics.gui.analyst.title"));
        this.getWindowInventory().createSlot(0);
        this.baseWidget = new Widget(this);
        int x = 16;
        final int y = 28;
        final Collection<IBreedingSystem> activeSystems = Binnie.GENETICS.getActiveSystems();
        if (this.isDatabase) {
            for (final IBreedingSystem syst : activeSystems) {
                new ControlSystemButton(x, y, this, syst);
                x += 22;
            }
        }
        else {
            new ControlSlot.Builder(this, x, y + 1).assign(InventoryType.WINDOW, 0);
            x += 22;
            new ControlSlot.Builder(this, x, y + 1).assign(InventoryType.WINDOW, 1);
            x += 26;
            this.setupValidators();
        }
        this.tabBar = new Control(this, x, 28, this.getWidth() - 16 - x, 20);
        this.analystPanel = new AnalystPanel(this);
        if (!this.isDatabase) {
            this.slideUpInv = new ControlSlide(this, (this.getSize().xPos() - 244) / 2, this.getSize().yPos() - 80 + 1, 244, 80, Alignment.BOTTOM);
            new ControlPlayerInventory(this.slideUpInv, true);
            this.slideUpInv.setSlide(false);
        }
        this.addEventHandler(EventKey.Down.class, event -> {
            if (event.getKey() == 205) {
                this.shiftPages(true);
            }
            if (event.getKey() == 203) {
                this.shiftPages(false);
            }
            return;
        });
        if (!this.isDatabase) {
            this.analystNone = new AnalystNoneControl(this);
        }
        this.setIndividual(null);
        final IBreedingSystem first = Binnie.GENETICS.getFirstActiveSystem();
        this.setSystem(first);
    }
    
    @SideOnly(Side.CLIENT)
    public void updatePages(final boolean systemChange) {
        int oldLeft = -1;
        int oldRight = -1;
        if (!systemChange) {
            oldLeft = this.analystPages.indexOf(this.leftPage.getContent());
            oldRight = this.analystPages.indexOf(this.rightPage.getContent());
        }
        ITitledWidget databasePage = null;
        if (this.isDatabase && !systemChange) {
            databasePage = ((this.analystPages.size() > 0) ? this.analystPages.get(0) : null);
        }
        this.analystPages.clear();
        this.setPage(this.leftPage, null);
        this.setPage(this.rightPage, null);
        this.createPages(databasePage);
        this.tabBar.deleteAllChildren();
        if (this.analystPages.size() > 0) {
            final int width = this.tabBar.getWidth() / this.analystPages.size();
            int x = 0;
            for (final ITitledWidget page : this.analystPages) {
                new ControlAnalystButton(this.tabBar, x, 0, width, this.tabBar.getHeight(), this, page);
                x += width;
            }
            this.setPage(this.leftPage, this.analystPages.get(Math.max(oldLeft, 0)));
            if (this.analystPages.size() > 1) {
                this.setPage(this.rightPage, this.analystPages.get((oldRight >= 0) ? oldRight : 1));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void createPages(@Nullable final ITitledWidget databasePage) {
        if (this.isDatabase) {
            this.analystPages.add((databasePage != null) ? databasePage : new AnalystPageDatabase(this.analystPanel, this.analystPageSize, this.currentSystem, this.isMaster));
        }
        if (this.current != null) {
            this.analystPages.add(new AnalystPageDescription(this.analystPanel, this.analystPageSize, this.current));
            this.analystPages.add(new AnalystPageGenome(this.analystPanel, this.analystPageSize, true, this.current));
            if (!this.isDatabase) {
                this.analystPages.add(new AnalystPageGenome(this.analystPanel, this.analystPageSize, false, this.current));
                this.analystPages.add(new AnalystPageKaryogram(this.analystPanel, this.analystPageSize, this.current));
            }
            createPages(this.current, this.analystPanel, this.analystPageSize, this.analystPages);
            this.analystPages.add(new AnalystPageMutations(this.analystPanel, this.analystPageSize, this.current, this.isMaster));
        }
        for (final ITitledWidget page : this.analystPages) {
            page.hide();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static <T extends IIndividual> void createPages(final T individual, final IWidget parent, final IArea pageSize, final List<ITitledWidget> analystPages) {
        final IAnalystPagePlugin<T> analystPageFactory = Genetics.getAnalystManager().getAnalystPagePlugin(individual);
        if (analystPageFactory != null) {
            analystPageFactory.addAnalystPages(individual, parent, pageSize, analystPages, Genetics.getAnalystManager());
        }
        else {
            Log.error("Could not find IAnalystPagePlugin for {}", individual.getClass());
        }
    }
    
    public void shiftPages(final boolean right) {
        if (this.analystPages.size() < 2) {
            return;
        }
        final int leftIndex = this.analystPages.indexOf(this.leftPage.getContent());
        final int rightIndex = this.analystPages.indexOf(this.rightPage.getContent());
        if (right && rightIndex + 1 >= this.analystPages.size()) {
            return;
        }
        if (!this.lockedSearch && !right && leftIndex <= 0) {
            return;
        }
        if (!this.lockedSearch && !right && rightIndex <= 1) {
            return;
        }
        final int newRightIndex = rightIndex + (right ? 1 : -1);
        final int newLeftIndex = this.lockedSearch ? 0 : (newRightIndex - 1);
        float oldRightPercent = 0.0f;
        float oldLeftPercent = 0.0f;
        if (newLeftIndex == rightIndex) {
            oldRightPercent = this.rightPage.getPercentageIndex();
        }
        if (newRightIndex == leftIndex) {
            oldLeftPercent = this.leftPage.getPercentageIndex();
        }
        this.setPage(this.leftPage, null);
        this.setPage(this.rightPage, null);
        this.setPage(this.leftPage, this.analystPages.get(newLeftIndex));
        this.setPage(this.rightPage, this.analystPages.get(newRightIndex));
        this.analystPages.get(newLeftIndex).show();
        if (oldRightPercent != 0.0f) {
            this.leftPage.setPercentageIndex(oldRightPercent);
        }
        if (oldLeftPercent != 0.0f) {
            this.rightPage.setPercentageIndex(oldLeftPercent);
        }
    }
    
    public void setPage(final ControlScrollableContent side, @Nullable final IWidget page) {
        final Control existingPage = side.getContent();
        if (existingPage != null) {
            existingPage.hide();
            side.setScrollableContent(null);
        }
        if (page != null) {
            page.show();
            side.setScrollableContent(page);
            side.setPercentageIndex(0.0f);
            page.setPosition(side.getPosition().add(1, 1));
        }
    }
    
    @Override
    public void onWindowInventoryChanged() {
        super.onWindowInventoryChanged();
        final WindowInventory inv = this.getWindowInventory();
        final ItemStack stack = inv.func_70301_a(0);
        if (!stack.func_190926_b() && !ManagerGenetics.isAnalysed(stack)) {
            inv.func_70299_a(0, ManagerGenetics.analyse(stack, this.getWorld(), this.getUsername()));
            inv.func_70298_a(1, 1);
        }
        if (this.isClient()) {
            this.setStack(stack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void setStack(final ItemStack stack) {
        final IIndividual ind = AlleleManager.alleleRegistry.getIndividual(stack);
        this.setIndividual(ind);
    }
    
    public IIndividual getIndividual() {
        return this.current;
    }
    
    @SideOnly(Side.CLIENT)
    public void setIndividual(@Nullable final IIndividual ind) {
        if (!this.isDatabase) {
            if (ind == null) {
                this.analystNone.show();
                this.slideUpInv.hide();
            }
            else {
                this.analystNone.hide();
                this.slideUpInv.show();
            }
        }
        if (ind != this.current && (ind == null || this.current == null || !ind.isGeneticEqual(this.current))) {
            this.current = ind;
            final boolean systemChange = this.current != null && ind.getGenome().getSpeciesRoot() != this.getSystem().getSpeciesRoot();
            if (systemChange) {
                this.currentSystem = Binnie.GENETICS.getSystem(ind.getGenome().getSpeciesRoot());
            }
            this.updatePages(systemChange);
        }
    }
    
    public IBreedingSystem getSystem() {
        return this.currentSystem;
    }
    
    @SideOnly(Side.CLIENT)
    public void setSystem(final IBreedingSystem system) {
        if (system == this.currentSystem) {
            return;
        }
        this.currentSystem = system;
        this.current = null;
        this.updatePages(true);
    }
    
    public ControlScrollableContent getLeftPage() {
        return this.leftPage;
    }
    
    public void setLeftPage(final ControlScrollableContent leftPage) {
        this.leftPage = leftPage;
    }
    
    public ControlScrollableContent getRightPage() {
        return this.rightPage;
    }
    
    public void setRightPage(final ControlScrollableContent rightPage) {
        this.rightPage = rightPage;
    }
    
    public void setAnalystPageSize(final IArea analystPageSize) {
        this.analystPageSize = analystPageSize;
    }
    
    public List<ITitledWidget> getAnalystPages() {
        return this.analystPages;
    }
    
    public boolean isDatabase() {
        return this.isDatabase;
    }
    
    private static class AnalystSlotValidator extends Individual
    {
        private final WindowAnalyst windowAnalyst;
        
        public AnalystSlotValidator(final WindowAnalyst windowAnalyst) {
            this.windowAnalyst = windowAnalyst;
        }
        
        @Override
        public boolean isValid(final ItemStack itemStack) {
            if (ManagerGenetics.isAnalysed(itemStack)) {
                return true;
            }
            if (ManagerGenetics.isAnalysable(itemStack)) {
                final WindowInventory windowInventory = this.windowAnalyst.getWindowInventory();
                return !windowInventory.func_70301_a(1).func_190926_b();
            }
            return false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class AnalystNoneControl extends Control
    {
        public AnalystNoneControl(final WindowAnalyst windowAnalyst) {
            super(windowAnalyst.analystPanel, 0, 0, windowAnalyst.analystPanel.getWidth(), windowAnalyst.analystPanel.getHeight());
            new ControlTextCentered(this, 20, I18N.localise("genetics.gui.analyst.desc")).setColor(4473924);
            new ControlPlayerInventory(this);
        }
    }
}
