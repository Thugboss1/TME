// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.network.XUPacketClientToServer;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.ClickType;
import net.minecraft.util.text.translation.I18n;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import com.rwtema.extrautils2.tile.XUTile;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.inventory.SlotCrafting;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import io.netty.buffer.ByteBufUtil;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nonnull;
import net.minecraft.inventory.IContainerListener;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import io.netty.buffer.Unpooled;
import java.util.HashMap;
import java.util.List;
import com.google.common.collect.LinkedHashMultimap;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.LinkedList;
import net.minecraft.inventory.Slot;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.backend.ISidedFunction;
import javax.annotation.ParametersAreNonnullByDefault;
import mcp.MethodsReturnNonnullByDefault;
import net.minecraft.inventory.Container;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public abstract class DynamicContainer extends Container
{
    public static final int playerInvWidth = 162;
    public static final int centerX = 85;
    public static final int centerSlotX = 76;
    public static final int playerInvHeight = 95;
    public static final ISidedFunction<String, Integer> STRING_WIDTH_FUNCTION;
    public static final ISidedFunction<Pair<String, Integer>, Integer> STRING_HEIGHTS;
    public static final ResourceLocation texBackground;
    public static final ResourceLocation texBackgroundBlack;
    public static final ResourceLocation texBackgroundIndentation;
    public static final ResourceLocation texBackgroundBorder;
    private static final ItemStack genericItemStack;
    public final HashSet<Slot> playerSlots;
    public int playerSlotsStart;
    public LinkedList<EntityPlayerMP> entityPlayerMPs;
    public int width;
    public int height;
    public boolean changesOnly;
    public boolean isClient;
    ByteBuf previousPacket;
    boolean fixed;
    private LinkedHashMultimap<DynamicWindow, IWidget> windowWidgets;
    private List<IWidget> widgets;
    private List<IWidgetKeyInput> widgetKeyInputs;
    private List<IWidgetMouseInput> widgetMouseInputs;
    private List<IWidgetClientNetwork> widgetReceivers;
    private List<IWidgetServerNetwork> widgetNetworks;
    private List<IWidgetClientTick> widgetClientTick;
    private HashMap<IWidget, DynamicWindow> windowOwner;
    private HashSet<DynamicWindow> windows;
    
    public DynamicContainer() {
        this.playerSlots = new HashSet<Slot>();
        this.playerSlotsStart = -1;
        this.entityPlayerMPs = new LinkedList<EntityPlayerMP>();
        this.width = 176;
        this.height = 166;
        this.changesOnly = false;
        this.isClient = false;
        this.previousPacket = Unpooled.buffer();
        this.fixed = false;
        this.windowWidgets = (LinkedHashMultimap<DynamicWindow, IWidget>)LinkedHashMultimap.create();
        this.widgets = new ArrayList<IWidget>();
        this.widgetKeyInputs = new ArrayList<IWidgetKeyInput>();
        this.widgetMouseInputs = new ArrayList<IWidgetMouseInput>();
        this.widgetReceivers = new ArrayList<IWidgetClientNetwork>();
        this.widgetNetworks = new ArrayList<IWidgetServerNetwork>();
        this.widgetClientTick = new ArrayList<IWidgetClientTick>();
        this.windowOwner = new HashMap<IWidget, DynamicWindow>();
        this.windows = new HashSet<DynamicWindow>();
    }
    
    public List<IWidgetClientTick> getWidgetClientTick() {
        return this.widgetClientTick;
    }
    
    public HashMap<IWidget, DynamicWindow> getWindowOwner() {
        return this.windowOwner;
    }
    
    public LinkedHashMultimap<DynamicWindow, IWidget> getWindowWidgets() {
        return this.windowWidgets;
    }
    
    public List<IWidgetKeyInput> getWidgetKeyInputs() {
        return (List<IWidgetKeyInput>)ImmutableList.copyOf((Collection)this.widgetKeyInputs);
    }
    
    public List<IWidgetMouseInput> getWidgetMouseInputs() {
        return (List<IWidgetMouseInput>)ImmutableList.copyOf((Collection)this.widgetMouseInputs);
    }
    
    public List<IWidget> getWidgets() {
        return (List<IWidget>)ImmutableList.copyOf((Collection)this.widgets);
    }
    
    void addSlot(final Slot slot) {
        this.func_75146_a(slot);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        if (listener instanceof EntityPlayerMP) {
            this.entityPlayerMPs.add((EntityPlayerMP)listener);
        }
        this.changesOnly = false;
        super.func_75132_a(listener);
    }
    
    public void func_82847_b(@Nonnull final IContainerListener listener) {
        if (listener instanceof EntityPlayerMP) {
            this.entityPlayerMPs.remove(listener);
        }
        super.func_82847_b(listener);
    }
    
    public void func_75142_b() {
        if (!this.isClient) {
            super.func_75142_b();
            final ByteBuf buffer = Unpooled.buffer();
            final XUPacketBuffer packetBuffer = new XUPacketBuffer(buffer);
            for (final IWidgetServerNetwork widget : this.widgetNetworks) {
                widget.addToDescription(packetBuffer);
            }
            this.previousPacket.setIndex(0, this.previousPacket.writerIndex());
            if (!ByteBufUtil.equals(buffer, this.previousPacket)) {
                this.previousPacket = Unpooled.copiedBuffer(buffer);
                for (final EntityPlayerMP player : this.entityPlayerMPs) {
                    NetworkHandler.sendPacketToPlayer(new PacketGUIData(super.field_75152_c, packetBuffer), (EntityPlayer)player);
                }
            }
        }
    }
    
    protected void validate() {
        boolean flag = false;
        for (final IWidget widget : this.widgets) {
            widget.addToContainer(this);
            if (!flag && widget instanceof ITransferPriority) {
                flag = true;
            }
        }
        this.fixed = true;
        if (flag) {
            super.field_75151_b.sort((o1, o2) -> {
                final int p2 = (o1 instanceof ITransferPriority) ? ((ITransferPriority)o1).getTransferPriority() : 0;
                final int p3 = (o2 instanceof ITransferPriority) ? ((ITransferPriority)o2).getTransferPriority() : 0;
                final int compare = -Integer.compare(p2, p3);
                return (compare != 0) ? compare : Integer.compare(o1.field_75222_d, o2.field_75222_d);
            });
            Slot inventorySlot;
            for (int i = 0; i < super.field_75151_b.size(); inventorySlot.field_75222_d = i++) {
                inventorySlot = super.field_75151_b.get(i);
            }
        }
    }
    
    public void addPlayerSlotsToBottom(final IInventory inventory) {
        this.addPlayerSlots(inventory, (this.width - 162) / 2, this.height - 95);
    }
    
    public void crop() {
        this.crop(4);
    }
    
    public void crop(final int border) {
        int maxX = 18;
        int maxY = 18;
        for (final IWidget widget : this.windowWidgets.get((Object)null)) {
            maxX = Math.max(maxX, widget.getX() + widget.getW());
            maxY = Math.max(maxY, widget.getY() + widget.getH());
        }
        this.width = maxX + border;
        this.height = maxY + border;
    }
    
    public void cropForPlayerSlots() {
        this.crop(4);
        if (this.width < 170) {
            this.width = 170;
        }
    }
    
    public void cropAndAddPlayerSlots(final InventoryPlayer inventory) {
        this.crop(4);
        this.height += 95;
        if (this.width < 170) {
            this.width = 170;
        }
        this.addPlayerSlotsToBottom((IInventory)inventory);
    }
    
    public void addPlayerSlots(final IInventory inventory, final int x, final int y) {
        this.playerSlotsStart = 0;
        for (final IWidget widget : this.widgets) {
            if (widget instanceof Slot) {
                ++this.playerSlotsStart;
            }
        }
        this.addWidget(new WidgetTextTranslate(x, y, inventory.func_70005_c_(), 162));
        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                final WidgetSlot w = new WidgetSlot(inventory, k + j * 9 + 9, x + k * 18, y + 14 + j * 18);
                this.playerSlots.add(w);
                this.addWidget(w);
            }
        }
        for (int j = 0; j < 9; ++j) {
            final WidgetSlot w2 = new WidgetSlot(inventory, j, x + j * 18, y + 14 + 58);
            this.playerSlots.add(w2);
            this.addWidget(w2);
        }
    }
    
    public void addWidget(final IWidget w) {
        this.addWidget(w, null);
    }
    
    public void addWidgetClientTick(final IWidgetClientTick w) {
        this.widgetClientTick.add(w);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        for (final IWidget widget : this.widgets) {
            widget.onContainerClosed(this, playerIn);
        }
    }
    
    public void addWidget(final IWidget w, @Nullable final DynamicWindow dynamicWindow) {
        if (this.fixed) {
            throw new IllegalStateException();
        }
        this.widgets.add(w);
        if (dynamicWindow != null) {
            this.windows.add(dynamicWindow);
        }
        this.windowWidgets.put((Object)dynamicWindow, (Object)w);
        this.windowOwner.put(w, dynamicWindow);
        if (w instanceof IWidgetKeyInput) {
            this.widgetKeyInputs.add((IWidgetKeyInput)w);
        }
        if (w instanceof IWidgetMouseInput) {
            this.widgetMouseInputs.add((IWidgetMouseInput)w);
        }
        if (w instanceof IWidgetClientNetwork) {
            this.widgetReceivers.add((IWidgetClientNetwork)w);
        }
        if (w instanceof IWidgetServerNetwork) {
            this.widgetNetworks.add((IWidgetServerNetwork)w);
        }
        if (w instanceof IWidgetClientTick) {
            this.widgetClientTick.add((IWidgetClientTick)w);
        }
        if (w instanceof IAdditionalWidgets) {
            for (final IWidget iWidget : ((IAdditionalWidgets)w).getAdditionalWidgets()) {
                this.addWidget(iWidget, dynamicWindow);
            }
        }
    }
    
    @ItemStackNonNull
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        ItemStack itemstack = StackHelper.empty();
        final Slot slot = super.field_75151_b.get(index);
        if (slot instanceof SlotCrafting) {
            final ItemStack itemStack = slot.func_75211_c();
            if (slot.func_75216_d() && StackHelper.isNonNull(itemStack)) {
                itemstack = itemStack.func_77946_l();
                if (!this.func_75135_a(itemStack, this.playerSlotsStart, super.field_75151_b.size(), true)) {
                    return StackHelper.empty();
                }
                slot.func_75220_a(itemStack, itemstack);
                if (StackHelper.isEmpty(itemStack)) {
                    slot.func_75215_d(StackHelper.empty());
                }
                else {
                    slot.func_75218_e();
                }
                if (StackHelper.getStacksize(itemStack) == StackHelper.getStacksize(itemstack)) {
                    return StackHelper.empty();
                }
                CompatHelper.setSlot(slot, player, itemStack);
            }
        }
        else if (this.playerSlotsStart > 0 && slot != null && slot.func_75216_d()) {
            final ItemStack otherItemStack = slot.func_75211_c();
            if (StackHelper.isNull(otherItemStack)) {
                return StackHelper.empty();
            }
            itemstack = otherItemStack.func_77946_l();
            if (index < this.playerSlotsStart) {
                if (!this.func_75135_a(otherItemStack, this.playerSlotsStart, super.field_75151_b.size(), true)) {
                    return StackHelper.empty();
                }
            }
            else if (!this.func_75135_a(otherItemStack, 0, this.playerSlotsStart, false)) {
                return StackHelper.empty();
            }
            if (StackHelper.isEmpty(otherItemStack)) {
                slot.func_75215_d(StackHelper.empty());
            }
            else {
                slot.func_75215_d(otherItemStack);
            }
            slot.func_75218_e();
        }
        return itemstack;
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int startIndex, final int endIndex, final boolean reverseDirection) {
        boolean flag = false;
        if (stack.func_77985_e()) {
            for (int i = reverseDirection ? (endIndex - 1) : startIndex; (reverseDirection && i >= startIndex) || (!reverseDirection && i < endIndex); i += (reverseDirection ? -1 : 1)) {
                final Slot slot = super.field_75151_b.get(i);
                if (this.isValidForMerging(slot)) {
                    final ItemStack currentSlotStack = slot.func_75211_c();
                    if (!StackHelper.isEmpty(currentSlotStack) && ItemHandlerHelper.canItemStacksStack(stack, currentSlotStack) && slot.func_75214_a(stack)) {
                        final int j = StackHelper.getStacksize(currentSlotStack) + StackHelper.getStacksize(stack);
                        final int maxSize = Math.min(slot.func_75219_a(), stack.func_77976_d());
                        if (j <= maxSize) {
                            StackHelper.setStackSize(stack, 0);
                            slot.func_75215_d(ItemHandlerHelper.copyStackWithSize(currentSlotStack, j));
                            slot.func_75218_e();
                            flag = true;
                            break;
                        }
                        if (StackHelper.getStacksize(currentSlotStack) < maxSize) {
                            final int remove = maxSize - StackHelper.getStacksize(currentSlotStack);
                            StackHelper.setStackSize(stack, StackHelper.getStacksize(stack) - remove);
                            slot.func_75215_d(ItemHandlerHelper.copyStackWithSize(currentSlotStack, maxSize));
                            slot.func_75218_e();
                            flag = true;
                        }
                    }
                }
            }
        }
        if (!StackHelper.isEmpty(stack)) {
            for (int i = reverseDirection ? (endIndex - 1) : startIndex; (reverseDirection && i >= startIndex) || (!reverseDirection && i < endIndex); i += (reverseDirection ? -1 : 1)) {
                final Slot slot = super.field_75151_b.get(i);
                if (this.isValidForMerging(slot) && !slot.func_75216_d() && StackHelper.isEmpty(slot.func_75211_c()) && slot.func_75214_a(stack)) {
                    if (StackHelper.getStacksize(stack) > slot.func_75219_a()) {
                        final int toRemove = Math.min(slot.func_75219_a(), StackHelper.getStacksize(stack));
                        final ItemStack otherStack = stack.func_77946_l();
                        StackHelper.setStackSize(otherStack, toRemove);
                        StackHelper.decrease(stack, toRemove);
                        slot.func_75215_d(otherStack);
                    }
                    else {
                        slot.func_75215_d(StackHelper.safeCopy(stack));
                        StackHelper.setStackSize(stack, 0);
                    }
                    slot.func_75218_e();
                    flag = true;
                    break;
                }
            }
        }
        return flag;
    }
    
    public boolean isValidForMerging(final Slot slot) {
        return !(slot instanceof WidgetCraftingMatrix.WidgetSlotIngredients) && !(slot instanceof WidgetCraftingMatrix.WidgetSlotCrafting);
    }
    
    public int getStringWidth(final String text) {
        return ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, text);
    }
    
    public void addTitle(final String name) {
        this.addTitle(Lang.translate(name), false);
    }
    
    public void addTitle(final XUTile tile) {
        this.addTitle(tile.getBlockState());
    }
    
    public void addTitle(final XUBlockState blockState) {
        this.addTitle(new ItemStack(blockState.func_177230_c(), 1, blockState.dropMeta).func_82833_r());
    }
    
    public void addTitle(final String name, final boolean translate) {
        WidgetText e;
        if (translate) {
            e = new WidgetTextTranslate(5, 5, name, this.getStringWidth(I18n.func_74838_a(name)));
        }
        else {
            e = new WidgetText(5, 5, name, this.getStringWidth(name));
        }
        this.addWidget(e);
    }
    
    public ItemStack func_184996_a(final int slotId, final int clickedButton, final ClickType clickTypeIn, final EntityPlayer playerIn) {
        if (slotId >= 0 && slotId < super.field_75151_b.size()) {
            final Slot slot = super.field_75151_b.get(slotId);
            if (slot instanceof ISlotClick) {
                return ((ISlotClick)slot).slotClick(this, slotId, clickedButton, clickTypeIn, playerIn);
            }
        }
        return super.func_184996_a(slotId, clickedButton, clickTypeIn, playerIn);
    }
    
    @SideOnly(Side.CLIENT)
    public void sendInputPacket(final IWidgetClientNetwork widget, final XUPacketBuffer buffer) {
        final int i = this.widgetReceivers.indexOf(widget);
        if (i < 0) {
            throw new RuntimeException("Unable to find widget");
        }
        NetworkHandler.sendPacketToServer(new PacketGUIInput(super.field_75152_c, i, buffer));
    }
    
    public HashSet<DynamicWindow> getWindows() {
        return this.windows;
    }
    
    public void onSlotChanged(final int index) {
        super.field_75153_a.set(index, (Object)DynamicContainer.genericItemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void loadGuiDimensions(final DynamicGui dynamicGui) {
        dynamicGui.setWidthHeight(this.width, this.height);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean drawBackgroundOverride(final DynamicGui gui) {
        return false;
    }
    
    static {
        STRING_WIDTH_FUNCTION = new ISidedFunction<String, Integer>() {
            @SideOnly(Side.SERVER)
            @Override
            public Integer applyServer(final String input) {
                return (input != null) ? input.length() : 0;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public Integer applyClient(final String input) {
                return (input != null) ? Minecraft.func_71410_x().field_71466_p.func_78256_a(input) : 0;
            }
        };
        STRING_HEIGHTS = new ISidedFunction<Pair<String, Integer>, Integer>() {
            @Override
            public Integer applyServer(final Pair<String, Integer> input) {
                int w = 0;
                final String[] split2;
                final String[] split = split2 = ((String)input.getKey()).split("\n");
                for (final String s : split2) {
                    final float sw = DynamicContainer.STRING_WIDTH_FUNCTION.applyServer(s);
                    w += MathHelper.func_76123_f(sw / w);
                }
                return w * 9;
            }
            
            @Override
            public Integer applyClient(final Pair<String, Integer> input) {
                final List<String> strings = Minecraft.func_71410_x().field_71466_p.func_78271_c((String)input.getKey(), (int)input.getValue());
                return strings.size() * 9;
            }
        };
        texBackground = new ResourceLocation("extrautils2", "textures/gui_base.png");
        texBackgroundBlack = new ResourceLocation("extrautils2", "textures/gui_base_black.png");
        texBackgroundIndentation = new ResourceLocation("extrautils2", "textures/gui_base_indent.png");
        texBackgroundBorder = new ResourceLocation("extrautils2", "textures/gui_base_invisible.png");
        genericItemStack = new ItemStack(Blocks.field_150347_e, 65);
    }
    
    @NetworkHandler.XUPacket
    public static class PacketGUIData extends XUPacketServerToClient
    {
        private int windowId;
        private XUPacketBuffer packetBuffer;
        
        public PacketGUIData() {
        }
        
        public PacketGUIData(final int windowId, final XUPacketBuffer packetBuffer) {
            this.windowId = windowId;
            this.packetBuffer = packetBuffer;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.windowId);
            this.writePacketBuffer(this.packetBuffer);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.windowId = this.readInt();
            this.packetBuffer = this.readPacketBuffer();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return () -> {
                final Container openContainer = Minecraft.func_71410_x().field_71439_g.field_71070_bA;
                if (this.windowId != 0 && openContainer.field_75152_c == this.windowId) {
                    final DynamicContainer dynamicContainer = (DynamicContainer)openContainer;
                    dynamicContainer.widgetNetworks.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final IWidgetServerNetwork widget = iterator.next();
                        widget.handleDescriptionPacket(this.packetBuffer);
                    }
                }
            };
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketGUIInput extends XUPacketClientToServer
    {
        private int windowId;
        private int widgetId;
        private XUPacketBuffer packetBuffer;
        private EntityPlayer player;
        
        public PacketGUIInput() {
        }
        
        public PacketGUIInput(final int windowId, final int widgetId, final XUPacketBuffer packetBuffer) {
            this.windowId = windowId;
            this.widgetId = widgetId;
            this.packetBuffer = packetBuffer;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.windowId);
            this.writeShort(this.widgetId);
            if (this.packetBuffer == null) {
                this.writeInt(0);
            }
            else {
                this.writePacketBuffer(this.packetBuffer);
            }
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.player = player;
            this.windowId = this.readInt();
            this.widgetId = this.readUnsignedShort();
            this.packetBuffer = this.readPacketBuffer();
        }
        
        @Override
        public Runnable doStuffServer() {
            return () -> {
                final Container openContainer = this.player.field_71070_bA;
                if (this.windowId != 0 && openContainer.field_75152_c == this.windowId && openContainer.func_75145_c(this.player)) {
                    final DynamicContainer dynamicContainer = (DynamicContainer)openContainer;
                    final List receivers = dynamicContainer.widgetReceivers;
                    if (this.widgetId >= 0 && this.widgetId < receivers.size()) {
                        ((IWidgetClientNetwork)receivers.get(this.widgetId)).receiveClientPacket(this.packetBuffer);
                    }
                }
            };
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketSetGhost extends XUPacketClientToServer
    {
        private int windowId;
        private EntityPlayer player;
        private int slot;
        private ItemStack stack;
        
        public PacketSetGhost(final int windowId, final int slot, final ItemStack stack) {
            this.windowId = windowId;
            this.slot = slot;
            this.stack = stack;
        }
        
        public PacketSetGhost() {
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.player = player;
            this.windowId = this.readInt();
            this.slot = this.readInt();
            this.stack = this.readItemStack();
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.windowId);
            this.writeInt(this.slot);
            this.writeItemStack(this.stack);
        }
        
        @Override
        public Runnable doStuffServer() {
            return () -> {
                final Container openContainer = this.player.field_71070_bA;
                if (this.windowId != 0 && openContainer.field_75152_c == this.windowId && openContainer.func_75145_c(this.player)) {
                    final DynamicContainer dynamicContainer = (DynamicContainer)openContainer;
                    final List widgets1 = dynamicContainer.widgets;
                    final IWidget iWidget = (IWidget)widgets1.get(this.slot);
                    if (iWidget instanceof WidgetSlotGhost) {
                        ((WidgetSlotGhost)iWidget).func_75215_d(this.stack);
                    }
                }
            };
        }
    }
}
