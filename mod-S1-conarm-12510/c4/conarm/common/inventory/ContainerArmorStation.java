// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.inventory;

import c4.conarm.lib.ArmoryRegistry;
import java.util.Set;
import java.util.Collection;
import slimeknights.mantle.util.ItemStackList;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.util.StringUtils;
import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.modifiers.IArmorModifyable;
import slimeknights.tconstruct.library.events.TinkerCraftingEvent;
import c4.conarm.lib.tinkering.ArmorBuilder;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.util.NonNullList;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import slimeknights.tconstruct.library.tinkering.IRepairable;
import net.minecraft.entity.Entity;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.common.Sounds;
import java.util.Iterator;
import net.minecraft.world.WorldServer;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import net.minecraft.client.gui.GuiScreen;
import c4.conarm.client.gui.GuiArmorStation;
import net.minecraft.client.Minecraft;
import java.util.List;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import c4.conarm.common.network.ArmorStationTextPacket;
import slimeknights.mantle.inventory.BaseContainer;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import c4.conarm.common.network.ArmorStationSelectionPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.common.tileentities.TileArmorStation;
import slimeknights.tconstruct.tools.common.inventory.ContainerTinkerStation;

public class ContainerArmorStation extends ContainerTinkerStation<TileArmorStation>
{
    private final EntityPlayer player;
    protected SlotArmorStationOut out;
    protected ArmorCore selectedArmor;
    protected int activeSlots;
    public String armorName;
    protected boolean isUpgraded;
    
    public ContainerArmorStation(final InventoryPlayer playerInventory, final TileArmorStation tile, final boolean isUpgraded) {
        super((TileEntity)tile);
        this.player = playerInventory.field_70458_d;
        this.isUpgraded = isUpgraded;
        int i;
        for (i = 0; i < tile.func_70302_i_(); ++i) {
            this.func_75146_a((Slot)new SlotArmorStationIn((IInventory)tile, i, 0, 0, (Container)this));
        }
        this.func_75146_a((Slot)(this.out = new SlotArmorStationOut(i, 124, 38, this)));
        this.addPlayerInventory(playerInventory, 8, 92);
        this.func_75130_a((IInventory)playerInventory);
    }
    
    public ItemStack getResult() {
        return this.out.func_75211_c();
    }
    
    protected void syncNewContainer(final EntityPlayerMP player) {
        this.activeSlots = ((TileArmorStation)this.tile).func_70302_i_();
        TinkerNetwork.sendTo((AbstractPacket)new ArmorStationSelectionPacket(null, ((TileArmorStation)this.tile).func_70302_i_()), player);
    }
    
    protected void syncWithOtherContainer(final BaseContainer<TileArmorStation> otherContainer, final EntityPlayerMP player) {
        this.syncWithOtherContainer((ContainerArmorStation)otherContainer, player);
    }
    
    protected void syncWithOtherContainer(final ContainerArmorStation otherContainer, final EntityPlayerMP player) {
        this.setArmorSelection(otherContainer.selectedArmor, otherContainer.activeSlots);
        this.setArmorName(otherContainer.armorName);
        TinkerNetwork.sendTo((AbstractPacket)new ArmorStationSelectionPacket(otherContainer.selectedArmor, otherContainer.activeSlots), player);
        if (otherContainer.armorName != null && !otherContainer.armorName.isEmpty()) {
            TinkerNetwork.sendTo((AbstractPacket)new ArmorStationTextPacket(otherContainer.armorName), player);
        }
    }
    
    public void setArmorSelection(final ArmorCore armor, int activeSlots) {
        if (activeSlots > ((TileArmorStation)this.tile).func_70302_i_()) {
            activeSlots = ((TileArmorStation)this.tile).func_70302_i_();
        }
        this.activeSlots = activeSlots;
        this.selectedArmor = armor;
        for (int i = 0; i < ((TileArmorStation)this.tile).func_70302_i_(); ++i) {
            final Slot slot = this.field_75151_b.get(i);
            if (slot instanceof SlotArmorStationIn) {
                final SlotArmorStationIn slotArmorPart = (SlotArmorStationIn)slot;
                slotArmorPart.setRestriction(null);
                if (i >= activeSlots) {
                    slotArmorPart.deactivate();
                }
                else {
                    slotArmorPart.activate();
                    if (armor != null) {
                        final List<PartMaterialType> pmts = armor.getArmorBuildComponents();
                        if (i < pmts.size()) {
                            slotArmorPart.setRestriction(pmts.get(i));
                        }
                    }
                }
                if (this.world.field_72995_K) {
                    slotArmorPart.updateIcon();
                }
            }
        }
    }
    
    public void setArmorName(final String name) {
        this.armorName = name;
        if (this.world.field_72995_K) {
            final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
            if (screen instanceof GuiArmorStation) {
                ((GuiArmorStation)screen).textField.func_146180_a(name);
            }
        }
        this.func_75130_a((IInventory)this.tile);
        if (this.out.func_75216_d()) {
            if (name != null && !name.isEmpty()) {
                this.out.field_75224_c.func_70301_a(0).func_151001_c(name);
            }
            else {
                this.out.field_75224_c.func_70301_a(0).func_135074_t();
            }
        }
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        this.updateGUI();
        try {
            ItemStack result = this.repairArmor(false);
            if (result.func_190926_b()) {
                result = this.replaceArmorParts(false);
            }
            if (result.func_190926_b()) {
                result = this.modifyArmor(false);
            }
            if (result.func_190926_b()) {
                result = this.renameArmor();
            }
            if (result.func_190926_b()) {
                result = this.buildArmor();
            }
            this.out.field_75224_c.func_70299_a(0, result);
            this.updateGUI();
        }
        catch (final TinkerGuiException e) {
            this.out.field_75224_c.func_70299_a(0, ItemStack.field_190927_a);
            this.error(e.getMessage());
        }
        if (!this.world.field_72995_K) {
            final WorldServer server = (WorldServer)this.world;
            for (final EntityPlayer player : server.field_73010_i) {
                if (player.field_71070_bA != this && player.field_71070_bA instanceof ContainerArmorStation && this.sameGui((BaseContainer)player.field_71070_bA)) {
                    ((ContainerArmorStation)player.field_71070_bA).out.field_75224_c.func_70299_a(0, this.out.func_75211_c());
                }
            }
        }
    }
    
    public void onResultTaken(final EntityPlayer playerIn, final ItemStack stack) {
        boolean resultTaken = false;
        try {
            resultTaken = (!this.repairArmor(true).func_190926_b() || !this.replaceArmorParts(true).func_190926_b() || !this.modifyArmor(true).func_190926_b() || !this.renameArmor().func_190926_b());
        }
        catch (final TinkerGuiException e) {
            e.printStackTrace();
        }
        if (resultTaken) {
            this.updateSlotsAfterArmorAction();
        }
        else {
            try {
                final ItemStack tool = this.buildArmor();
                if (!tool.func_190926_b()) {
                    for (int i = 0; i < ((TileArmorStation)this.tile).func_70302_i_(); ++i) {
                        ((TileArmorStation)this.tile).func_70298_a(i, 1);
                    }
                    this.setArmorName("");
                }
            }
            catch (final TinkerGuiException e) {
                e.printStackTrace();
            }
        }
        this.func_75130_a(null);
        this.playCraftSound(playerIn);
    }
    
    protected void playCraftSound(final EntityPlayer player) {
        Sounds.playSoundForAll((Entity)player, Sounds.saw, 0.8f, 0.8f + 0.4f * TConstruct.random.nextFloat());
    }
    
    private ItemStack repairArmor(final boolean remove) {
        final ItemStack repairable = this.field_75151_b.get(0).func_75211_c();
        if (repairable.func_190926_b() || !(repairable.func_77973_b() instanceof IRepairable)) {
            return ItemStack.field_190927_a;
        }
        return ToolBuilder.tryRepairTool((NonNullList)this.getInputs(), repairable, remove);
    }
    
    private ItemStack replaceArmorParts(final boolean remove) throws TinkerGuiException {
        final ItemStack armor = this.field_75151_b.get(0).func_75211_c();
        if (armor.func_190926_b() || !(armor.func_77973_b() instanceof TinkersArmor)) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> inputs = this.getInputs();
        final ItemStack result = ArmorBuilder.tryReplaceArmorParts(armor, inputs, remove);
        if (!result.func_190926_b()) {
            TinkerCraftingEvent.ToolPartReplaceEvent.fireEvent(result, this.player, (NonNullList)inputs);
        }
        return result;
    }
    
    private ItemStack modifyArmor(final boolean remove) throws TinkerGuiException {
        final ItemStack modifyable = this.field_75151_b.get(0).func_75211_c();
        if (modifyable.func_190926_b() || !(modifyable.func_77973_b() instanceof IArmorModifyable)) {
            return ItemStack.field_190927_a;
        }
        final ItemStack result = ArmorBuilder.tryModifyArmor(this.getInputs(), modifyable, remove);
        if (!result.func_190926_b()) {
            if (!this.isUpgraded) {
                throw new TinkerGuiException(Util.translate("gui.error.modifier_on_station", new Object[0]));
            }
            TinkerCraftingEvent.ToolModifyEvent.fireEvent(result, this.player, modifyable.func_77946_l());
        }
        return result;
    }
    
    private ItemStack renameArmor() throws TinkerGuiException {
        final ItemStack armorStack = this.getArmorStack();
        if (armorStack.func_190926_b() || !(armorStack.func_77973_b() instanceof TinkersArmor) || StringUtils.func_151246_b(this.armorName) || armorStack.func_82833_r().equals(this.armorName)) {
            return ItemStack.field_190927_a;
        }
        final ItemStack result = armorStack.func_77946_l();
        if (TagUtil.getNoRenameFlag(result)) {
            throw new TinkerGuiException(Util.translate("gui.error.no_rename", new Object[0]));
        }
        result.func_151001_c(this.armorName);
        return result;
    }
    
    private ItemStack buildArmor() throws TinkerGuiException {
        final NonNullList<ItemStack> input = (NonNullList<ItemStack>)ItemStackList.withSize(((TileArmorStation)this.tile).func_70302_i_());
        for (int i = 0; i < input.size(); ++i) {
            input.set(i, (Object)((TileArmorStation)this.tile).func_70301_a(i));
        }
        final ItemStack result = ArmorBuilder.tryBuildArmor(input, this.armorName, this.getBuildableArmor());
        if (!result.func_190926_b()) {
            TinkerCraftingEvent.ToolCraftingEvent.fireEvent(result, this.player, (NonNullList)input);
        }
        return result;
    }
    
    private ItemStack getArmorStack() {
        return this.field_75151_b.get(0).func_75211_c();
    }
    
    protected Set<ArmorCore> getBuildableArmor() {
        return ArmoryRegistry.getArmorCrafting();
    }
    
    private void updateSlotsAfterArmorAction() {
        ((TileArmorStation)this.tile).func_70299_a(0, ItemStack.field_190927_a);
        for (int i = 1; i < ((TileArmorStation)this.tile).func_70302_i_(); ++i) {
            if (!((TileArmorStation)this.tile).func_70301_a(i).func_190926_b() && ((TileArmorStation)this.tile).func_70301_a(i).func_190916_E() == 0) {
                ((TileArmorStation)this.tile).func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    private NonNullList<ItemStack> getInputs() {
        final NonNullList<ItemStack> input = (NonNullList<ItemStack>)NonNullList.func_191197_a(((TileArmorStation)this.tile).func_70302_i_() - 1, (Object)ItemStack.field_190927_a);
        for (int i = 1; i < ((TileArmorStation)this.tile).func_70302_i_(); ++i) {
            input.set(i - 1, (Object)((TileArmorStation)this.tile).func_70301_a(i));
        }
        return input;
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slot) {
        return slot != this.out && super.func_94530_a(stack, slot);
    }
}
