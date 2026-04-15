// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.implementations.ICraftingPatternItem;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.core.sync.GuiBridge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartPatternTerminal extends AbstractPartTerminal
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final AppEngInternalInventory crafting;
    private final AppEngInternalInventory output;
    private final AppEngInternalInventory pattern;
    private boolean craftingMode;
    private boolean substitute;
    
    public PartPatternTerminal(final ItemStack is) {
        super(is);
        this.crafting = new AppEngInternalInventory(this, 9);
        this.output = new AppEngInternalInventory(this, 3);
        this.pattern = new AppEngInternalInventory(this, 2);
        this.craftingMode = true;
        this.substitute = false;
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
        for (final ItemStack is : this.pattern) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.setCraftingRecipe(data.func_74767_n("craftingMode"));
        this.setSubstitution(data.func_74767_n("substitute"));
        this.pattern.readFromNBT(data, "pattern");
        this.output.readFromNBT(data, "outputList");
        this.crafting.readFromNBT(data, "craftingGrid");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74757_a("craftingMode", this.craftingMode);
        data.func_74757_a("substitute", this.substitute);
        this.pattern.writeToNBT(data, "pattern");
        this.output.writeToNBT(data, "outputList");
        this.crafting.writeToNBT(data, "craftingGrid");
    }
    
    @Override
    public GuiBridge getGui(final EntityPlayer p) {
        int x = (int)p.field_70165_t;
        int y = (int)p.field_70163_u;
        int z = (int)p.field_70161_v;
        if (this.getHost().getTile() != null) {
            x = this.getTile().func_174877_v().func_177958_n();
            y = this.getTile().func_174877_v().func_177956_o();
            z = this.getTile().func_174877_v().func_177952_p();
        }
        if (GuiBridge.GUI_PATTERN_TERMINAL.hasPermissions(this.getHost().getTile(), x, y, z, this.getSide(), p)) {
            return GuiBridge.GUI_PATTERN_TERMINAL;
        }
        return GuiBridge.GUI_ME;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        if (inv == this.pattern && slot == 1) {
            final ItemStack is = this.pattern.getStackInSlot(1);
            if (!is.func_190926_b() && is.func_77973_b() instanceof ICraftingPatternItem) {
                final ICraftingPatternItem pattern = (ICraftingPatternItem)is.func_77973_b();
                final ICraftingPatternDetails details = pattern.getPatternForItem(is, this.getHost().getTile().func_145831_w());
                if (details != null) {
                    this.setCraftingRecipe(details.isCraftable());
                    this.setSubstitution(details.canSubstitute());
                    for (int x = 0; x < this.crafting.getSlots() && x < details.getInputs().length; ++x) {
                        final IAEItemStack item = details.getInputs()[x];
                        this.crafting.setStackInSlot(x, (item == null) ? ItemStack.field_190927_a : item.createItemStack());
                    }
                    for (int x = 0; x < this.output.getSlots() && x < details.getOutputs().length; ++x) {
                        final IAEItemStack item = details.getOutputs()[x];
                        this.output.setStackInSlot(x, (item == null) ? ItemStack.field_190927_a : item.createItemStack());
                    }
                }
            }
        }
        else if (inv == this.crafting) {
            this.fixCraftingRecipes();
        }
        this.getHost().markForSave();
    }
    
    private void fixCraftingRecipes() {
        if (this.craftingMode) {
            for (int x = 0; x < this.crafting.getSlots(); ++x) {
                final ItemStack is = this.crafting.getStackInSlot(x);
                if (!is.func_190926_b()) {
                    is.func_190920_e(1);
                }
            }
        }
    }
    
    public boolean isCraftingRecipe() {
        return this.craftingMode;
    }
    
    public void setCraftingRecipe(final boolean craftingMode) {
        this.craftingMode = craftingMode;
        this.fixCraftingRecipes();
    }
    
    public boolean isSubstitution() {
        return this.substitute;
    }
    
    public void setSubstitution(final boolean canSubstitute) {
        this.substitute = canSubstitute;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("crafting")) {
            return (IItemHandler)this.crafting;
        }
        if (name.equals("output")) {
            return (IItemHandler)this.output;
        }
        if (name.equals("pattern")) {
            return (IItemHandler)this.pattern;
        }
        return super.getInventoryByName(name);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartPatternTerminal.MODELS_OFF, PartPatternTerminal.MODELS_ON, PartPatternTerminal.MODELS_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/pattern_terminal_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/pattern_terminal_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartPatternTerminal.MODEL_BASE, PartPatternTerminal.MODEL_OFF, PartPatternTerminal.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartPatternTerminal.MODEL_BASE, PartPatternTerminal.MODEL_ON, PartPatternTerminal.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartPatternTerminal.MODEL_BASE, PartPatternTerminal.MODEL_ON, PartPatternTerminal.MODEL_STATUS_HAS_CHANNEL });
    }
}
