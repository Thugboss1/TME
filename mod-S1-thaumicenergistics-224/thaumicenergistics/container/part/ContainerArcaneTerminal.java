// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.part;

import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import appeng.api.storage.data.IItemList;
import thaumicenergistics.network.packets.PacketMEItemUpdate;
import appeng.api.storage.data.IAEStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import thaumicenergistics.network.packets.PacketVisUpdate;
import thaumicenergistics.container.slot.SlotUpgrade;
import thaumicenergistics.util.inventory.ThEInternalInventory;
import thaumicenergistics.container.slot.SlotArcaneMatrix;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.wrapper.PlayerInvWrapper;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.util.NonNullList;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumicenergistics.util.TCUtil;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import thaumicenergistics.container.DummyContainer;
import thaumcraft.api.crafting.IArcaneRecipe;
import thaumicenergistics.integration.thaumcraft.TCCraftingManager;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import net.minecraft.nbt.NBTBase;
import java.util.List;
import thaumicenergistics.util.ItemHandlerUtil;
import thaumicenergistics.util.ThELog;
import net.minecraft.nbt.NBTTagList;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import thaumicenergistics.network.packets.PacketSettingChange;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import thaumicenergistics.container.crafting.ContainerCraftAmountBridge;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import java.util.Objects;
import appeng.api.config.Actionable;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketInvHeldUpdate;
import net.minecraft.item.ItemStack;
import appeng.api.storage.IMEInventory;
import thaumicenergistics.util.AEUtil;
import thaumicenergistics.container.ActionType;
import thaumicenergistics.network.packets.PacketUIAction;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.items.wrapper.PlayerArmorInvWrapper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import thaumicenergistics.util.ForgeUtil;
import appeng.api.config.ViewItems;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import thaumicenergistics.integration.appeng.util.ThEConfigManager;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.container.slot.SlotArcaneResult;
import appeng.api.util.IConfigManager;
import net.minecraft.inventory.IInventory;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.channels.IItemStorageChannel;
import thaumicenergistics.part.PartArcaneTerminal;
import net.minecraft.item.crafting.IRecipe;
import appeng.api.util.IConfigurableObject;
import thaumicenergistics.container.ICraftingContainer;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import thaumicenergistics.container.ContainerBase;

public class ContainerArcaneTerminal extends ContainerBase implements IMEMonitorHandlerReceiver<IAEItemStack>, ICraftingContainer, IConfigurableObject
{
    public IRecipe recipe;
    private PartArcaneTerminal part;
    private IItemStorageChannel channel;
    private IMEMonitor<IAEItemStack> monitor;
    private IInventory craftingResult;
    private IConfigManager serverConfigManager;
    private IConfigManager clientConfigManager;
    private SlotArcaneResult resultSlot;
    
    public ContainerArcaneTerminal(final EntityPlayer player, final PartArcaneTerminal part) {
        super(player);
        this.part = part;
        (this.clientConfigManager = (IConfigManager)new ThEConfigManager()).registerSetting(Settings.SORT_BY, (Enum)SortOrder.NAME);
        this.clientConfigManager.registerSetting(Settings.SORT_DIRECTION, (Enum)SortDir.ASCENDING);
        this.clientConfigManager.registerSetting(Settings.VIEW_MODE, (Enum)ViewItems.ALL);
        if (ForgeUtil.isServer()) {
            this.channel = (IItemStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class);
            this.monitor = this.part.getInventory((appeng.api.storage.IStorageChannel<IAEItemStack>)this.channel);
            if (this.monitor != null) {
                this.monitor.addListener((IMEMonitorHandlerReceiver)this, (Object)null);
            }
            this.serverConfigManager = part.getConfigManager();
        }
        this.addMatrixSlots(32, 36);
        this.addUpgradeSlots(177, 54);
        this.bindPlayerInventory((IItemHandler)new PlayerMainInvWrapper(player.field_71071_by), 0, 106);
        this.bindPlayerArmour(player, (IItemHandler)new PlayerArmorInvWrapper(player.field_71071_by), 8, 19);
    }
    
    @Override
    public void onAction(final EntityPlayerMP player, final PacketUIAction packet) {
        if (this.monitor == null) {
            return;
        }
        if (packet.action == ActionType.PICKUP_OR_SETDOWN) {
            if (player.field_71071_by.func_70445_o().func_190926_b() && packet.requestedStack != null) {
                IAEItemStack stack = (IAEItemStack)packet.requestedStack.copy();
                stack.setStackSize((long)stack.getDefinition().func_77976_d());
                stack = AEUtil.inventoryExtract(stack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
                if (stack != null) {
                    player.field_71071_by.func_70437_b(stack.createItemStack());
                }
                else {
                    player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                }
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
            }
            else if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                IAEItemStack stack = (IAEItemStack)this.channel.createStack((Object)player.field_71071_by.func_70445_o());
                stack = AEUtil.inventoryInsert(stack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
                if (stack != null) {
                    player.field_71071_by.func_70437_b(stack.createItemStack());
                }
                else {
                    player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                }
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
            }
        }
        else if (packet.action == ActionType.SPLIT_OR_PLACE_SINGLE) {
            if (player.field_71071_by.func_70445_o().func_190926_b() && packet.requestedStack != null) {
                IAEItemStack stack = (IAEItemStack)packet.requestedStack.copy();
                stack.setStackSize((long)stack.getDefinition().func_77976_d());
                stack = AEUtil.inventoryExtract(stack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source, Actionable.SIMULATE);
                if (stack != null) {
                    final long toPull = (long)Math.ceil(stack.getStackSize() / 2.0);
                    stack = AEUtil.inventoryExtract((IAEItemStack)stack.setStackSize(toPull), (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
                }
                if (stack != null) {
                    player.field_71071_by.func_70437_b(stack.createItemStack());
                }
                else {
                    player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                }
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
            }
            else if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                IAEItemStack stack = (IAEItemStack)this.channel.createStack((Object)player.field_71071_by.func_70445_o());
                Objects.requireNonNull(stack).setStackSize(1L);
                stack = AEUtil.inventoryInsert(stack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
                if (stack == null) {
                    final ItemStack stack2 = player.field_71071_by.func_70445_o();
                    stack2.func_190920_e(stack2.func_190916_E() - 1);
                    if (stack2.func_190926_b()) {
                        player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                    }
                    PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
                }
            }
        }
        else if ((packet.action == ActionType.SCROLL_UP || packet.action == ActionType.PICKUP_SINGLE) && packet.requestedStack instanceof IAEItemStack) {
            ItemStack held = player.field_71071_by.func_70445_o();
            if (!held.func_190926_b() && (held.func_190916_E() >= held.func_77976_d() || !ForgeUtil.areItemStacksEqual(((IAEItemStack)packet.requestedStack).getDefinition(), held))) {
                return;
            }
            IAEItemStack stack3 = (IAEItemStack)packet.requestedStack.copy();
            stack3.setStackSize(1L);
            stack3 = AEUtil.inventoryExtract(stack3, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
            if (stack3 != null) {
                if (!held.func_190926_b()) {
                    held.func_190917_f(1);
                }
                else {
                    held = stack3.createItemStack();
                }
            }
            player.field_71071_by.func_70437_b(held);
            PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
        }
        else if (packet.action == ActionType.SCROLL_DOWN && !player.field_71071_by.func_70445_o().func_190926_b()) {
            ItemStack held = player.field_71071_by.func_70445_o();
            IAEItemStack is = (IAEItemStack)this.channel.createStack((Object)held);
            Objects.requireNonNull(is);
            is.setStackSize(1L);
            is = AEUtil.inventoryInsert(is, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source, Actionable.MODULATE);
            if (is != null) {
                return;
            }
            if (held.func_190916_E() > 1) {
                held.func_190918_g(1);
            }
            else {
                held = ItemStack.field_190927_a;
            }
            player.field_71071_by.func_70437_b(held);
            PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(player.field_71071_by.func_70445_o()));
        }
        else if (packet.action == ActionType.SHIFT_MOVE && packet.requestedStack instanceof IAEItemStack) {
            IAEItemStack stack = ((IAEItemStack)packet.requestedStack).copy();
            ItemStack is2 = stack.createItemStack();
            stack.setStackSize((long)is2.func_77976_d());
            is2.func_190920_e((int)stack.getStackSize());
            is2 = ForgeUtil.addStackToPlayerInventory((EntityPlayer)player, is2, true);
            if (!is2.func_190926_b()) {
                stack.setStackSize(stack.getStackSize() - is2.func_190916_E());
            }
            stack = AEUtil.inventoryExtract(stack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
            if (stack != null) {
                ForgeUtil.addStackToPlayerInventory((EntityPlayer)player, stack.createItemStack(), false);
            }
        }
        else if (packet.action == ActionType.AUTO_CRAFT) {
            if (!packet.requestedStack.isCraftable()) {
                return;
            }
            GuiHandler.openGUI(ModGUIs.AE2_CRAFT_AMOUNT, (EntityPlayer)player, this.part.getLocation().getPos(), this.part.side);
            if (player.field_71070_bA instanceof ContainerCraftAmountBridge) {
                final ContainerCraftAmountBridge cca = (ContainerCraftAmountBridge)player.field_71070_bA;
                cca.getCraftingItem().func_75215_d(packet.requestedStack.asItemStackRepresentation());
                cca.setItemToCraft((IAEItemStack)packet.requestedStack);
            }
        }
        else if (packet.action == ActionType.CLEAR_GRID) {
            AEUtil.clearIntoMEInventory(this.getInventory("crafting"), (IMEInventory<IAEItemStack>)this.monitor, this.part.source);
        }
        this.onMatrixChanged();
    }
    
    @Override
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        if (ForgeUtil.isClient() || index < 0 || index > this.field_75151_b.size()) {
            return super.func_82846_b(playerIn, index);
        }
        final Slot slot = this.field_75151_b.get(index);
        if (slot.func_75216_d() && !slot.func_75211_c().func_190926_b()) {
            final IAEItemStack remaining = AEUtil.inventoryInsert((IAEItemStack)this.channel.createStack((Object)slot.func_75211_c()), (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source, Actionable.MODULATE);
            slot.func_75215_d((remaining == null) ? ItemStack.field_190927_a : remaining.createItemStack());
            this.func_75142_b();
        }
        return super.func_82846_b(playerIn, index);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (this.player instanceof IContainerListener) {
            this.sendVisInfo((IContainerListener)this.player);
        }
        if (ForgeUtil.isServer()) {
            for (final Settings setting : this.serverConfigManager.getSettings()) {
                final Enum server = this.serverConfigManager.getSetting(setting);
                final Enum client = this.clientConfigManager.getSetting(setting);
                if (client != server) {
                    for (final IContainerListener player : this.field_75149_d) {
                        if (player instanceof EntityPlayerMP) {
                            this.clientConfigManager.putSetting(setting, server);
                            PacketHandler.sendToPlayer((EntityPlayerMP)player, (IMessage)new PacketSettingChange(setting, server));
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void handleJEITransfer(final EntityPlayer player, final NBTTagCompound tag) {
        final NBTTagList normal = tag.func_150295_c("normal", 9);
        final NBTTagList crystals = tag.func_150295_c("crystal", 9);
        final List<NBTBase> ingredients = ForgeUtil.toArrayList(ForgeUtil.mergeTagLists(normal, crystals));
        final AtomicInteger currentSlot = new AtomicInteger(-1);
        final IItemHandler crafting = this.getInventory("crafting");
        final IItemHandler playerInv = this.getInventory("player");
        final boolean clearSuccess = AEUtil.clearIntoMEInventory(crafting, (IMEInventory<IAEItemStack>)this.monitor, this.part.source);
        this.onMatrixChanged();
        if (!clearSuccess) {
            return;
        }
        ingredients.forEach(ingredientGroup -> {
            final int slot = currentSlot.incrementAndGet();
            if (ingredientGroup == null || ingredientGroup.func_82582_d()) {
                return;
            }
            else {
                final NBTTagList subs = (NBTTagList)ingredientGroup;
                int i = 0;
                while (i < subs.func_74745_c()) {
                    final NBTTagCompound ingredient = subs.func_150305_b(i);
                    final ItemStack stack = new ItemStack(ingredient);
                    if (stack.func_190926_b()) {
                        ThELog.error("Failed to read ingredient data {}", ingredient);
                        return;
                    }
                    else {
                        ThELog.debug("Adding {} for {}", stack.func_82833_r(), slot);
                        final IAEItemStack aeStack = (IAEItemStack)this.channel.createStack((Object)stack);
                        if (aeStack == null) {
                            ThELog.warn("Failed to create IAEItemStack for {}, report to developer!", stack.toString());
                            return;
                        }
                        else {
                            final IAEItemStack aeExtract = AEUtil.inventoryExtract(aeStack, (appeng.api.storage.IMEInventory<IAEItemStack>)this.monitor, this.part.source);
                            if (aeExtract != null && aeExtract.getStackSize() > 0L) {
                                crafting.insertItem(slot, aeExtract.createItemStack(), false);
                            }
                            if (crafting.getStackInSlot(slot).func_190916_E() >= stack.func_190916_E()) {
                                return;
                            }
                            else {
                                ThELog.debug("Failed to pull item from ae inv, trying player inventory", new Object[0]);
                                stack.func_190918_g(crafting.getStackInSlot(slot).func_190916_E());
                                final ItemStack invExtract = ItemHandlerUtil.extract(playerInv, stack, false);
                                if (!invExtract.func_190926_b()) {
                                    crafting.insertItem(slot, invExtract, false);
                                }
                                ++i;
                            }
                        }
                    }
                }
                ThELog.debug("Failed to find valid item", new Object[0]);
                return;
            }
        });
        this.onMatrixChanged();
    }
    
    public boolean isValid(final Object verificationToken) {
        return true;
    }
    
    public void postChange(final IBaseMonitor<IAEItemStack> monitor, final Iterable<IAEItemStack> change, final IActionSource actionSource) {
        for (final IContainerListener c : this.field_75149_d) {
            this.sendInventory(c);
        }
    }
    
    public void onListUpdate() {
        for (final IContainerListener c : this.field_75149_d) {
            this.sendInventory(c);
        }
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.sendVisInfo(listener);
        this.sendInventory(listener);
        this.onMatrixChanged();
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (this.monitor != null) {
            this.monitor.removeListener((IMEMonitorHandlerReceiver)this);
        }
    }
    
    public void onMatrixChanged() {
        if (ForgeUtil.isClient()) {
            return;
        }
        this.craftingResult.func_70299_a(0, ItemStack.field_190927_a);
        this.func_75142_b();
        final IItemHandler matrix = this.getInventory("crafting");
        this.recipe = (IRecipe)TCCraftingManager.findArcaneRecipe(matrix, this.player);
        if (this.recipe != null) {
            this.craftingResult.func_70299_a(0, TCCraftingManager.getCraftingResult(this.getInventory("crafting"), (IArcaneRecipe)this.recipe));
            this.func_75142_b();
            return;
        }
        final InventoryCrafting inventory = new InventoryCrafting((Container)new DummyContainer(), 3, 3);
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            inventory.func_70299_a(i, matrix.getStackInSlot(i));
        }
        this.recipe = CraftingManager.func_192413_b(inventory, this.player.field_70170_p);
        if (this.recipe != null) {
            this.craftingResult.func_70299_a(0, this.recipe.func_77572_b(inventory));
            this.func_75142_b();
        }
    }
    
    public int tryCraft(final int amount) {
        this.onMatrixChanged();
        if (this.recipe == null || ForgeUtil.isClient()) {
            return 0;
        }
        float canCraft = (float)amount;
        if (this.recipe instanceof IArcaneRecipe) {
            final float visRequired = ((IArcaneRecipe)this.recipe).getVis() * (1.0f - this.getDiscount(this.player));
            canCraft = this.getWorldVis() / visRequired;
        }
        return Math.min(amount, (int)canCraft);
    }
    
    public ItemStack onCraft(final ItemStack toCraft) {
        final IItemHandler crafting = this.getInventory("crafting");
        InventoryCrafting inv = this.getInvCrafting(crafting, this.recipe);
        final ItemStack crafted = this.recipe.func_77572_b(inv);
        int roomLeft = Math.min(crafted.func_77976_d(), toCraft.func_190916_E() * crafted.func_190916_E());
        int timesCrafted = 0;
        boolean craftAgain = true;
        do {
            roomLeft -= crafted.func_190916_E();
            final NonNullList<ItemStack> remaining = this.getRemaining(this.recipe, inv);
            for (int j = 0; j < remaining.size(); ++j) {
                if (!crafting.getStackInSlot(j).func_190926_b()) {
                    final ItemStack extract = crafting.extractItem(j, Integer.MAX_VALUE, false);
                    if (!((ItemStack)remaining.get(j)).func_190926_b()) {
                        crafting.insertItem(j, (ItemStack)remaining.get(j), false);
                    }
                    else {
                        crafting.insertItem(j, this.getRefill(extract), false);
                    }
                }
            }
            if (this.getRequiredVis(this.recipe, this.player) > 0.0f) {
                TCUtil.drainVis(this.part.getTile().func_145831_w(), this.part.getTile().func_174877_v(), this.getRequiredVis(this.recipe, this.player), this.getInventory("upgrades").getStackInSlot(0).func_190926_b() ? 0 : 1);
            }
            inv = this.getInvCrafting(crafting, this.recipe);
            if (!this.recipe.func_77569_a(inv, this.player.field_70170_p)) {
                craftAgain = false;
            }
            if (this.getWorldVis() < this.getRequiredVis(this.recipe, this.player)) {
                craftAgain = false;
            }
            ++timesCrafted;
        } while (roomLeft > 0 && roomLeft >= crafted.func_190916_E() && craftAgain);
        crafted.func_190920_e(timesCrafted * crafted.func_190916_E());
        this.onMatrixChanged();
        this.func_75142_b();
        if (crafted.func_190916_E() > 0) {
            crafted.func_77980_a(this.player.field_70170_p, this.player, crafted.func_190916_E());
            FMLCommonHandler.instance().firePlayerCraftingEvent(this.player, crafted, (IInventory)inv);
            if (this.recipe != null && !this.recipe.func_192399_d()) {
                this.player.func_192021_a((List)Lists.newArrayList((Object[])new IRecipe[] { this.recipe }));
            }
        }
        return crafted;
    }
    
    public IItemHandler getInventory(final String name) {
        final String lowerCase = name.toLowerCase();
        switch (lowerCase) {
            case "crafting":
            case "upgrades": {
                return this.part.getInventoryByName(name);
            }
            case "result": {
                return (IItemHandler)new InvWrapper(this.craftingResult);
            }
            case "player": {
                return (IItemHandler)new PlayerInvWrapper(this.player.field_71071_by);
            }
            default: {
                return null;
            }
        }
    }
    
    public IConfigManager getConfigManager() {
        return ForgeUtil.isClient() ? this.clientConfigManager : this.serverConfigManager;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public BlockPos getPartPos() {
        return this.part.getLocation().getPos();
    }
    
    public AEPartLocation getPartSide() {
        return this.part.side;
    }
    
    private void addMatrixSlots(int offsetX, final int offsetY) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotArcaneMatrix(this, i * 3 + j, offsetX + j * 18, offsetY + i * 18));
            }
        }
        offsetX += 104;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a((Slot)new SlotArcaneMatrix(this, 9 + (i * 2 + j), offsetX + j * 18, offsetY + i * 18));
            }
        }
        offsetX -= 104;
        this.craftingResult = (IInventory)new ThEInternalInventory("Result", 1, 64);
        this.func_75146_a((Slot)(this.resultSlot = new SlotArcaneResult(this, this.player, 0, offsetX + 84, offsetY + 18)));
        this.onMatrixChanged();
    }
    
    private void addUpgradeSlots(final int offsetX, final int offsetY) {
        this.func_75146_a((Slot)new SlotUpgrade(this.getInventory("upgrades"), 0, offsetX, offsetY));
    }
    
    protected void sendVisInfo(final IContainerListener listener) {
        if (ForgeUtil.isClient() || !(listener instanceof EntityPlayerMP)) {
            return;
        }
        PacketHandler.sendToPlayer((EntityPlayerMP)this.player, (IMessage)new PacketVisUpdate(this.getWorldVis(), this.getRequiredVis(this.recipe, this.player), this.getDiscount(this.player)));
    }
    
    protected float getWorldVis() {
        final TileEntity te = this.part.getTile();
        float vis = AuraHelper.getVis(te.func_145831_w(), te.func_174877_v());
        if (!this.getInventory("upgrades").getStackInSlot(0).func_190926_b()) {
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(-16, 0, -16));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(-16, 0, 0));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(-16, 0, 16));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 0, -16));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 0, 16));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(16, 0, -16));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(16, 0, 0));
            vis += AuraHelper.getVis(te.func_145831_w(), te.func_174877_v().func_177982_a(16, 0, 16));
        }
        return vis;
    }
    
    protected float getRequiredVis(final IRecipe recipe, final EntityPlayer player) {
        if (!(recipe instanceof IArcaneRecipe)) {
            return -1.0f;
        }
        return ((IArcaneRecipe)recipe).getVis() * (1.0f - this.getDiscount(player));
    }
    
    protected float getDiscount(final EntityPlayer player) {
        return TCCraftingManager.getDiscount(player);
    }
    
    private NonNullList<ItemStack> getRemaining(final IRecipe recipe, final InventoryCrafting inv) {
        final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)recipe.func_179532_b(inv);
        final AspectList crystals = (this.recipe instanceof IArcaneRecipe) ? ((IArcaneRecipe)this.recipe).getCrystals() : null;
        for (int i = 0; i < remaining.size(); ++i) {
            if (i < 9) {
                final boolean hasLeftover = !((ItemStack)remaining.get(i)).func_190926_b();
                final ItemStack existing = inv.func_70301_a(i);
                if (existing.func_190916_E() > 1) {
                    if (!hasLeftover) {
                        existing.func_190918_g(1);
                    }
                    remaining.set(i, (Object)existing);
                }
            }
            else {
                if (crystals == null) {
                    break;
                }
                if (crystals.size() < 1) {
                    break;
                }
                final ItemStack crystalStack = inv.func_70301_a(i);
                if (!crystalStack.func_190926_b()) {
                    final Aspect crystalAspect = TCUtil.getCrystalAspect(crystalStack);
                    if (crystals.getAmount(crystalAspect) > 0) {
                        crystalStack.func_190918_g(crystals.getAmount(crystalAspect));
                    }
                    if (crystalStack.func_190916_E() > 0) {
                        remaining.set(i, (Object)crystalStack);
                    }
                }
            }
        }
        return remaining;
    }
    
    private ItemStack getRefill(final ItemStack stack) {
        final IAEItemStack aeStack = (IAEItemStack)this.monitor.extractItems(this.channel.createStack((Object)stack), Actionable.SIMULATE, this.part.source);
        if (aeStack != null && aeStack.getStackSize() == stack.func_190916_E()) {
            return ((IAEItemStack)this.monitor.extractItems((IAEStack)aeStack, Actionable.MODULATE, this.part.source)).createItemStack();
        }
        return ItemStack.field_190927_a;
    }
    
    private void sendInventory(final IContainerListener listener) {
        if (ForgeUtil.isClient() || !(listener instanceof EntityPlayerMP) || this.monitor == null) {
            return;
        }
        final IItemList<IAEItemStack> storage = (IItemList<IAEItemStack>)this.monitor.getStorageList();
        final PacketMEItemUpdate packet = new PacketMEItemUpdate();
        for (final IAEItemStack stack : storage) {
            packet.appendStack(stack);
        }
        PacketHandler.sendToPlayer((EntityPlayerMP)listener, (IMessage)packet);
    }
    
    private InventoryCrafting getInvCrafting(final IItemHandler handler, final IRecipe recipe) {
        if (recipe instanceof IArcaneRecipe) {
            return TCCraftingManager.getInvFromItemHandler(handler);
        }
        final InventoryCrafting inv = new InventoryCrafting((Container)new DummyContainer(), 3, 3);
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            inv.func_70299_a(i, this.getInventory("crafting").getStackInSlot(i).func_77946_l());
        }
        return inv;
    }
    
    private boolean isCrystalRequired(final IRecipe recipe, final ItemStack stack) {
        if (!(recipe instanceof IArcaneRecipe) || stack.func_190926_b() || !(stack.func_77973_b() instanceof IEssentiaContainerItem) || stack.func_77973_b() != ItemsTC.crystalEssence) {
            return false;
        }
        final AspectList aspect = ((IEssentiaContainerItem)stack.func_77973_b()).getAspects(stack);
        return ((IArcaneRecipe)recipe).getCrystals().getAmount(aspect.getAspects()[0]) > 0;
    }
}
