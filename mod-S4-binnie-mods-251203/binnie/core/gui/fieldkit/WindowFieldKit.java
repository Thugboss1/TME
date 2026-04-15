// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.fieldkit;

import binnie.core.genetics.ManagerGenetics;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import forestry.api.genetics.IAllele;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IIndividual;
import java.util.ArrayList;
import binnie.core.Binnie;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventValueChanged;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.minecraft.InventoryType;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlImage;
import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.gui.geometry.Point;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.gui.resource.stylesheet.IStyleSheet;
import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import binnie.core.gui.CraftGUI;
import binnie.core.util.I18N;
import binnie.core.gui.minecraft.WindowInventory;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.BinnieCore;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IChromosomeType;
import java.util.Map;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.controls.core.Control;
import java.util.Random;
import binnie.core.gui.minecraft.Window;

public class WindowFieldKit extends Window
{
    public static final int INDIVIDUAL_SLOT = 0;
    public static final int PAPER_SLOT = 1;
    private float glassOffsetX;
    private float glassOffsetY;
    private float glassVX;
    private float glassVY;
    private final Random glassRand;
    private Control GlassControl;
    private ControlChromosome chromo;
    private ControlText text;
    private float analyseProgress;
    private boolean isAnalysing;
    private final Map<IChromosomeType, String> info;
    
    public WindowFieldKit(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        super(280, 230, player, inventory, side);
        this.glassOffsetX = 0.0f;
        this.glassOffsetY = 0.0f;
        this.glassVX = 0.0f;
        this.glassVY = 0.0f;
        this.glassRand = new Random();
        this.analyseProgress = 1.0f;
        this.isAnalysing = false;
        this.info = new HashMap<IChromosomeType, String>();
    }
    
    @Override
    protected String getModId() {
        return BinnieCore.getInstance().getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "Field Kit";
    }
    
    private void setupValidators() {
        final WindowInventory inventory = this.getWindowInventory();
        inventory.setValidator(0, new SlotValidatorIndividual(null));
        inventory.setValidator(1, new SlotValidatorPaper(null));
        inventory.disableAutoDispense(1);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle(I18N.localise("binniecore.gui.fieldkit.title"));
        CraftGUI.RENDER.setStyleSheet(StyleSheetManager.getSheet("punnett"));
        final WindowInventory inventory = this.getWindowInventory();
        inventory.createSlot(0);
        inventory.createSlot(1);
        this.setupValidators();
        new ControlPlayerInventory(this);
        final Point handGlass = new Point(16, 32);
        this.GlassControl = new ControlImage(this, handGlass.xPos(), handGlass.yPos(), new StandardTexture(0, 160, 96, 96, BinnieCoreTexture.GUI_PUNNETT));
        new ControlSlot.Builder(this, handGlass.xPos() + 54, handGlass.yPos() + 26).assign(InventoryType.WINDOW, 0);
        new ControlSlot.Builder(this, 208, 8).assign(InventoryType.WINDOW, 1);
        (this.text = new ControlText(this, new Point(232, 13), I18N.localise("binniecore.gui.fieldkit.paper"))).setColor(2236962);
        (this.text = new ControlText(this, new Area(0, 120, this.getWidth(), 24), "", TextJustification.MIDDLE_CENTER)).setColor(2236962);
        this.chromo = new ControlChromosome(this, 150, 24);
        this.addEventHandler(EventValueChanged.class, EventHandlerOrigin.DIRECT_CHILD, this.chromo, event -> {
            final IChromosomeType type = event.getValue();
            if (type != null && this.info.containsKey(type)) {
                final String t = this.info.get(type);
                this.text.setValue(t);
            }
            else {
                this.text.setValue("");
            }
        });
    }
    
    @Override
    public void initialiseServer() {
        final WindowInventory inventory = this.getWindowInventory();
        final ItemStack kit = this.getPlayer().func_184614_ca();
        final int sheets = 64 - kit.func_77952_i();
        inventory.createSlot(0);
        inventory.createSlot(1);
        if (sheets != 0) {
            inventory.func_70299_a(1, new ItemStack(Items.field_151121_aF, sheets));
        }
        this.setupValidators();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        if (this.isAnalysing) {
            this.analyseProgress += 0.01f;
            if (this.analyseProgress >= 1.0f) {
                this.isAnalysing = false;
                this.analyseProgress = 1.0f;
                final ItemStack stack = this.getWindowInventory().func_70301_a(0);
                if (!stack.func_190926_b()) {
                    this.sendClientAction("analyse", new NBTTagCompound());
                }
                this.refreshSpecies();
            }
        }
        this.glassVX += this.glassRand.nextFloat() - 2.5f - this.glassOffsetX * 1.0f;
        this.glassVY += this.glassRand.nextFloat() - 2.5f - this.glassOffsetY * 1.0f;
        this.glassOffsetX += this.glassVX;
        this.glassOffsetX *= 1.0f - this.analyseProgress;
        this.glassOffsetY += this.glassVY;
        this.glassOffsetY *= 1.0f - this.analyseProgress;
        this.GlassControl.setOffset(new Point((int)this.glassOffsetX, (int)this.glassOffsetY));
    }
    
    private void refreshSpecies() {
        final ItemStack item = this.getWindowInventory().func_70301_a(0);
        if (item.func_190926_b() || !AlleleManager.alleleRegistry.isIndividual(item)) {
            return;
        }
        final IIndividual ind = AlleleManager.alleleRegistry.getIndividual(item);
        if (ind == null) {
            return;
        }
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(item);
        if (root == null) {
            return;
        }
        final IBreedingSystem system = Binnie.GENETICS.getSystem(root);
        this.chromo.setSystem(system);
        final Random rand = new Random();
        this.info.clear();
        for (final IChromosomeType type : root.getKaryotype()) {
            if (!Binnie.GENETICS.isInvalidChromosome(type)) {
                final IAllele allele = ind.getGenome().getActiveAllele(type);
                final List<String> infos = new ArrayList<String>();
                final String pref = root.getUID() + ".fieldkit." + type.getName().toLowerCase() + '.';
                for (int i = 0; I18N.canLocalise(pref + i); ++i) {
                    infos.add(I18N.localise(pref + i));
                }
                String text = system.getAlleleName(type, allele);
                if (!infos.isEmpty()) {
                    text = infos.get(rand.nextInt(infos.size()));
                }
                this.info.put(type, text);
                this.chromo.setSystem(system);
            }
        }
    }
    
    @Override
    public void onWindowInventoryChanged() {
        super.onWindowInventoryChanged();
        final WindowInventory inventory = this.getWindowInventory();
        if (this.isServer()) {
            final ItemStack kit = this.getPlayer().func_184614_ca();
            if (kit.func_190926_b() || !kit.func_77973_b().equals(BinnieCore.getFieldKit())) {
                return;
            }
            final ItemStack paper = inventory.func_70301_a(1);
            final int sheets = 64 - kit.func_77952_i();
            final int size = paper.func_190926_b() ? 0 : paper.func_190916_E();
            if (sheets != size) {
                kit.func_77964_b(64 - size);
            }
            ((EntityPlayerMP)this.getPlayer()).func_71113_k();
        }
        if (this.isClient()) {
            final ItemStack item = inventory.func_70301_a(0);
            this.text.setValue("");
            if (!item.func_190926_b() && !ManagerGenetics.isAnalysed(item)) {
                if (inventory.func_70301_a(1).func_190926_b()) {
                    this.text.setValue(I18N.localise("binniecore.gui.fieldkit.paper.no"));
                    this.isAnalysing = false;
                    this.analyseProgress = 1.0f;
                }
                else {
                    this.startAnalysing();
                    this.chromo.setSystem(null);
                }
            }
            else if (!item.func_190926_b()) {
                this.isAnalysing = false;
                this.analyseProgress = 1.0f;
                this.refreshSpecies();
            }
            else {
                this.isAnalysing = false;
                this.analyseProgress = 1.0f;
                this.chromo.setSystem(null);
            }
        }
    }
    
    private void startAnalysing() {
        this.glassVX = 0.0f;
        this.glassVY = 0.0f;
        this.glassOffsetX = 0.0f;
        this.glassOffsetY = 0.0f;
        this.isAnalysing = true;
        this.analyseProgress = 0.0f;
    }
    
    @Override
    public boolean showHelpButton() {
        return true;
    }
    
    @Override
    public String showInfoButton() {
        return I18N.localise("binniecore.gui.fieldkit.info");
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        super.receiveGuiNBTOnServer(player, name, nbt);
        if (name.equals("analyse")) {
            final WindowInventory inventory = this.getWindowInventory();
            final ItemStack individualStack = inventory.func_70301_a(0);
            inventory.func_70299_a(0, ManagerGenetics.analyse(individualStack, this.getWorld(), this.getUsername()));
            inventory.func_70298_a(1, 1);
        }
    }
}
