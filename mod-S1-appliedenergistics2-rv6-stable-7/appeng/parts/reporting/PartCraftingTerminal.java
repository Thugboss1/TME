// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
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

public class PartCraftingTerminal extends AbstractPartTerminal
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final AppEngInternalInventory craftingGrid;
    
    public PartCraftingTerminal(final ItemStack is) {
        super(is);
        this.craftingGrid = new AppEngInternalInventory(this, 9);
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
        super.getDrops(drops, wrenched);
        for (final ItemStack is : this.craftingGrid) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.craftingGrid.readFromNBT(data, "craftingGrid");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.craftingGrid.writeToNBT(data, "craftingGrid");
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
        if (GuiBridge.GUI_CRAFTING_TERMINAL.hasPermissions(this.getHost().getTile(), x, y, z, this.getSide(), p)) {
            return GuiBridge.GUI_CRAFTING_TERMINAL;
        }
        return GuiBridge.GUI_ME;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("crafting")) {
            return (IItemHandler)this.craftingGrid;
        }
        return super.getInventoryByName(name);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartCraftingTerminal.MODELS_OFF, PartCraftingTerminal.MODELS_ON, PartCraftingTerminal.MODELS_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/crafting_terminal_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/crafting_terminal_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartCraftingTerminal.MODEL_BASE, PartCraftingTerminal.MODEL_OFF, PartCraftingTerminal.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartCraftingTerminal.MODEL_BASE, PartCraftingTerminal.MODEL_ON, PartCraftingTerminal.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartCraftingTerminal.MODEL_BASE, PartCraftingTerminal.MODEL_ON, PartCraftingTerminal.MODEL_STATUS_HAS_CHANNEL });
    }
}
