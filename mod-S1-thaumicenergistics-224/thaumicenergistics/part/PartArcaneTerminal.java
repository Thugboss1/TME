// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import thaumicenergistics.integration.appeng.ThEPartModel;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import thaumicenergistics.util.ForgeUtil;
import thaumicenergistics.util.AEUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.util.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandler;
import appeng.api.config.ViewItems;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import thaumicenergistics.util.inventory.ThEUpgradeInventory;
import appeng.api.parts.PartItemStack;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.item.part.ItemArcaneTerminal;
import thaumicenergistics.util.inventory.ThEInternalInventory;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

public class PartArcaneTerminal extends PartSharedTerminal
{
    public static ResourceLocation[] MODELS;
    private static IPartModel MODEL_ON;
    private static IPartModel MODEL_OFF;
    private static IPartModel MODEL_HAS_CHANNEL;
    private ThEInternalInventory craftingInventory;
    private ThEInternalInventory upgradeInventory;
    
    public PartArcaneTerminal(final ItemArcaneTerminal item) {
        super(item);
        this.craftingInventory = new ThEInternalInventory("matrix", 15, 64);
        this.upgradeInventory = new ThEUpgradeInventory("upgrades", 1, 1, this.getItemStack(PartItemStack.NETWORK));
        this.getConfigManager().registerSetting(Settings.SORT_BY, (Enum)SortOrder.NAME);
        this.getConfigManager().registerSetting(Settings.SORT_DIRECTION, (Enum)SortDir.ASCENDING);
        this.getConfigManager().registerSetting(Settings.VIEW_MODE, (Enum)ViewItems.ALL);
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equalsIgnoreCase("crafting")) {
            return (IItemHandler)new InvWrapper((IInventory)this.craftingInventory);
        }
        if (name.equalsIgnoreCase("upgrades")) {
            return (IItemHandler)new InvWrapper((IInventory)this.upgradeInventory);
        }
        return super.getInventoryByName(name);
    }
    
    @Override
    public void getDrops(final List<ItemStack> list, final boolean b) {
        super.getDrops(list, b);
        ItemHandlerUtil.getInventoryAsList(this.getInventoryByName("crafting"), list);
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (player.func_70093_af() && AEUtil.isWrench(player.func_184586_b(hand), player, this.getTile().func_174877_v())) {
            return false;
        }
        if (ForgeUtil.isServer()) {
            GuiHandler.openGUI(ModGUIs.ARCANE_TERMINAL, player, this.hostTile.func_174877_v(), this.side);
        }
        return true;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74782_a("crafting", (NBTBase)this.craftingInventory.serializeNBT());
        tag.func_74782_a("upgrades", (NBTBase)this.upgradeInventory.serializeNBT());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        if (tag.func_74764_b("crafting")) {
            this.craftingInventory.deserializeNBT(tag.func_150295_c("crafting", 10));
        }
        if (tag.func_74764_b("upgrades")) {
            this.upgradeInventory.deserializeNBT(tag.func_150295_c("upgrades", 10));
        }
    }
    
    @Nonnull
    public IPartModel getStaticModels() {
        if (!this.isPowered()) {
            return PartArcaneTerminal.MODEL_OFF;
        }
        if (this.isActive()) {
            return PartArcaneTerminal.MODEL_HAS_CHANNEL;
        }
        return PartArcaneTerminal.MODEL_ON;
    }
    
    static {
        PartArcaneTerminal.MODELS = new ResourceLocation[] { new ResourceLocation("thaumicenergistics", "part/arcane_terminal/base"), new ResourceLocation("thaumicenergistics", "part/arcane_terminal/on"), new ResourceLocation("thaumicenergistics", "part/arcane_terminal/off"), new ResourceLocation("appliedenergistics2", "part/display_status_has_channel"), new ResourceLocation("appliedenergistics2", "part/display_status_on"), new ResourceLocation("appliedenergistics2", "part/display_status_off") };
        PartArcaneTerminal.MODEL_ON = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartArcaneTerminal.MODELS[0], PartArcaneTerminal.MODELS[1], PartArcaneTerminal.MODELS[4] });
        PartArcaneTerminal.MODEL_OFF = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartArcaneTerminal.MODELS[0], PartArcaneTerminal.MODELS[2], PartArcaneTerminal.MODELS[5] });
        PartArcaneTerminal.MODEL_HAS_CHANNEL = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartArcaneTerminal.MODELS[0], PartArcaneTerminal.MODELS[1], PartArcaneTerminal.MODELS[3] });
    }
}
