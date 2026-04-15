// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.client.renderer.texture.TextureManager;
import com.zuxelus.energycontrol.api.IHasBars;
import net.minecraft.item.Item;
import com.zuxelus.energycontrol.api.ITouchAction;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.blocks.HoloPanelExtender;
import com.zuxelus.energycontrol.blocks.InfoPanelExtender;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import com.zuxelus.zlib.blocks.FacingBlockActive;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.utils.StringUtils;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import java.util.Collection;
import com.zuxelus.energycontrol.api.CardState;
import java.util.LinkedList;
import net.minecraft.util.NonNullList;
import com.zuxelus.energycontrol.api.ICardReader;
import com.zuxelus.energycontrol.api.IItemCard;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.EnergyControlConfig;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import java.util.Map;
import com.zuxelus.zlib.containers.slots.ISlotItemFilter;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityInventory;

public class TileEntityInfoPanel extends TileEntityInventory implements ITickable, ITilePacketHandler, IScreenPart, ISlotItemFilter
{
    public static final String NAME = "info_panel";
    public static final int DISPLAY_DEFAULT = 2147482623;
    public static final int GREEN = -16724992;
    private static final byte SLOT_CARD = 0;
    private static final byte SLOT_UPGRADE_RANGE = 1;
    private static final byte SLOT_UPGRADE_COLOR = 2;
    private static final byte SLOT_UPGRADE_TOUCH = 3;
    private final Map<Integer, List<PanelString>> cardData;
    protected final Map<Integer, Map<String, Integer>> displaySettings;
    protected Screen screen;
    public NBTTagCompound screenData;
    public boolean init;
    protected int updateTicker;
    protected int dataTicker;
    protected int tickRate;
    public boolean showLabels;
    public int colorBackground;
    public int colorText;
    protected boolean colored;
    public boolean powered;
    
    public TileEntityInfoPanel() {
        super("tile.info_panel.name");
        this.cardData = new HashMap<Integer, List<PanelString>>();
        (this.displaySettings = new HashMap<Integer, Map<String, Integer>>(1)).put(0, new HashMap<String, Integer>());
        this.tickRate = EnergyControlConfig.infoPanelRefreshPeriod;
        this.updateTicker = this.tickRate - 1;
        this.dataTicker = 4;
        this.showLabels = true;
        this.colorBackground = -16724992;
        this.colored = false;
    }
    
    private void initData() {
        this.init = true;
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.updateBlockState(this.field_145850_b.func_180495_p(this.field_174879_c));
        if (this.screenData == null) {
            EnergyControl.instance.screenManager.registerInfoPanel(this);
        }
        else {
            this.screen = EnergyControl.instance.screenManager.loadScreen(this);
            if (this.screen != null) {
                this.screen.init(true, this.field_145850_b);
            }
        }
        this.notifyBlockUpdate();
    }
    
    public void setFacing(final int meta) {
        final EnumFacing newFacing = EnumFacing.func_82600_a(meta);
        if (this.facing == newFacing) {
            return;
        }
        this.facing = newFacing;
        if (this.init) {
            EnergyControl.instance.screenManager.unregisterScreenPart(this);
            EnergyControl.instance.screenManager.registerInfoPanel(this);
        }
    }
    
    public boolean getShowLabels() {
        return this.showLabels;
    }
    
    public void setShowLabels(final boolean newShowLabels) {
        if (!this.field_145850_b.field_72995_K && this.showLabels != newShowLabels) {
            this.notifyBlockUpdate();
        }
        this.showLabels = newShowLabels;
    }
    
    public int getTickRate() {
        return this.tickRate;
    }
    
    public void setTickRate(final int newValue) {
        if (!this.field_145850_b.field_72995_K && this.tickRate != newValue) {
            this.notifyBlockUpdate();
        }
        this.tickRate = newValue;
    }
    
    public boolean getColored() {
        return this.colored;
    }
    
    public void setColored(final boolean newColored) {
        if (!this.field_145850_b.field_72995_K && this.colored != newColored) {
            this.notifyBlockUpdate();
        }
        this.colored = newColored;
    }
    
    public int getColorBackground() {
        return this.colorBackground;
    }
    
    public void setColorBackground(final int c) {
        if (!this.field_145850_b.field_72995_K && this.colorBackground != c) {
            this.notifyBlockUpdate();
        }
        this.colorBackground = c;
    }
    
    public int getColorText() {
        return this.colorText;
    }
    
    public void setColorText(final int c) {
        if (!this.field_145850_b.field_72995_K && this.colorText != c) {
            this.notifyBlockUpdate();
        }
        this.colorText = c;
    }
    
    public boolean getPowered() {
        return this.powered;
    }
    
    public void setPowered(final boolean value) {
        this.powered = value;
    }
    
    public void setScreenData(final NBTTagCompound nbtTagCompound) {
        this.screenData = nbtTagCompound;
        if (this.screen != null && this.field_145850_b.field_72995_K) {
            this.screen.destroy(true, this.field_145850_b);
        }
        if (this.screenData != null) {
            this.screen = EnergyControl.instance.screenManager.loadScreen(this);
            if (this.screen != null) {
                this.screen.init(true, this.field_145850_b);
            }
        }
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        final ItemStack stack;
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("slot") && tag.func_74764_b("value")) {
                    this.setDisplaySettings(tag.func_74762_e("slot"), tag.func_74762_e("value"));
                    break;
                }
                break;
            }
            case 3: {
                if (tag.func_74764_b("value")) {
                    this.setShowLabels(tag.func_74762_e("value") == 1);
                    break;
                }
                break;
            }
            case 4:
                Label_0185: {
                    if (!tag.func_74764_b("slot") || !tag.func_74764_b("title")) {
                        break Label_0185;
                    }
                    stack = this.func_70301_a(tag.func_74762_e("slot"));
                    if (ItemCardMain.isCard(stack)) {
                        new ItemCardReader(stack).setTitle(tag.func_74779_i("title"));
                        this.resetCardData();
                    }
                    break Label_0185;
                }
            case 5: {
                if (tag.func_74764_b("value")) {
                    this.setTickRate(tag.func_74762_e("value"));
                    break;
                }
                break;
            }
            case 6: {
                if (tag.func_74764_b("value")) {
                    this.setColorBackground(tag.func_74762_e("value"));
                    break;
                }
                break;
            }
            case 7: {
                if (tag.func_74764_b("value")) {
                    this.setColorText(tag.func_74762_e("value"));
                    break;
                }
                break;
            }
        }
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        tag.func_74757_a("powered", this.powered);
        tag.func_74757_a("colored", this.colored = this.isColoredEval());
        return tag;
    }
    
    protected void deserializeDisplaySettings(final NBTTagCompound tag) {
        this.deserializeSlotSettings(tag, "dSettings", 0);
    }
    
    protected void deserializeSlotSettings(final NBTTagCompound tag, final String tagName, final int slot) {
        if (!tag.func_74764_b(tagName)) {
            return;
        }
        final NBTTagList settingsList = tag.func_150295_c(tagName, 10);
        for (int i = 0; i < settingsList.func_74745_c(); ++i) {
            final NBTTagCompound compound = settingsList.func_150305_b(i);
            try {
                this.getDisplaySettingsForSlot(slot).put(compound.func_74779_i("key"), compound.func_74762_e("value"));
            }
            catch (final IllegalArgumentException e) {
                EnergyControl.logger.warn("Invalid display settings for Information Panel");
            }
        }
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("tickRate")) {
            this.tickRate = tag.func_74762_e("tickRate");
        }
        if (tag.func_74764_b("showLabels")) {
            this.showLabels = tag.func_74767_n("showLabels");
        }
        if (tag.func_74764_b("colorText")) {
            this.colorText = tag.func_74762_e("colorText");
        }
        if (tag.func_74764_b("colorBackground")) {
            this.colorBackground = tag.func_74762_e("colorBackground");
        }
        if (tag.func_74764_b("colored")) {
            this.setColored(tag.func_74767_n("colored"));
        }
        if (tag.func_74764_b("screenData")) {
            if (this.field_145850_b != null) {
                this.setScreenData((NBTTagCompound)tag.func_74781_a("screenData"));
            }
            else {
                this.screenData = (NBTTagCompound)tag.func_74781_a("screenData");
            }
        }
        else {
            this.screenData = null;
        }
        this.deserializeDisplaySettings(tag);
        if (tag.func_74764_b("powered") && this.field_145850_b.field_72995_K) {
            final boolean newPowered = tag.func_74767_n("powered");
            if (this.powered != newPowered) {
                this.powered = newPowered;
                this.field_145850_b.func_175664_x(this.field_174879_c);
            }
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    protected void serializeDisplaySettings(final NBTTagCompound tag) {
        tag.func_74782_a("dSettings", (NBTBase)this.serializeSlotSettings(0));
    }
    
    protected NBTTagList serializeSlotSettings(final int slot) {
        final NBTTagList settingsList = new NBTTagList();
        for (final Map.Entry<String, Integer> item : this.getDisplaySettingsForSlot(slot).entrySet()) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("key", (String)item.getKey());
            tag.func_74768_a("value", (int)item.getValue());
            settingsList.func_74742_a((NBTBase)tag);
        }
        return settingsList;
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74768_a("tickRate", this.tickRate);
        tag.func_74757_a("showLabels", this.getShowLabels());
        tag.func_74768_a("colorBackground", this.colorBackground);
        tag.func_74768_a("colorText", this.colorText);
        this.serializeDisplaySettings(tag);
        if (this.screen != null) {
            tag.func_74782_a("screenData", (NBTBase)(this.screenData = this.screen.toTag()));
        }
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void func_145843_s() {
        if (!this.field_145850_b.field_72995_K) {
            EnergyControl.instance.screenManager.unregisterScreenPart(this);
        }
        super.func_145843_s();
    }
    
    public void func_73660_a() {
        if (!this.init) {
            this.initData();
        }
        if (!this.powered) {
            return;
        }
        --this.dataTicker;
        if (this.dataTicker <= 0) {
            this.resetCardData();
            this.dataTicker = 4;
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.updateTicker-- > 0) {
                return;
            }
            this.updateTicker = this.tickRate - 1;
            if (this.hasCards()) {
                this.func_70296_d();
            }
        }
    }
    
    private boolean hasCards() {
        for (final ItemStack card : this.getCards()) {
            if (!card.func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    public void updateTileEntity() {
        this.notifyBlockUpdate();
    }
    
    public void resetCardData() {
        this.cardData.clear();
    }
    
    public List<PanelString> getCardData(final int settings, final ItemStack cardStack, final ItemCardReader reader, final boolean isServer, final boolean showLabels) {
        final int slot = this.getCardSlot(cardStack);
        List<PanelString> data = this.cardData.get(slot);
        if (data == null) {
            data = ((IItemCard)cardStack.func_77973_b()).getStringData(settings, reader, isServer, showLabels);
            this.cardData.put(slot, data);
        }
        return data;
    }
    
    protected boolean hasRotation() {
        return true;
    }
    
    public NonNullList<ItemStack> getCards() {
        final NonNullList<ItemStack> data = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        data.add((Object)this.func_70301_a(0));
        return data;
    }
    
    public List<PanelString> getPanelStringList(final boolean isServer, final boolean showLabels) {
        final List<ItemStack> cards = (List<ItemStack>)this.getCards();
        boolean anyCardFound = false;
        final List<PanelString> joinedData = new LinkedList<PanelString>();
        for (final ItemStack card : cards) {
            if (card.func_190926_b()) {
                continue;
            }
            final int settings = this.getDisplaySettingsByCard(card);
            if (settings == 0) {
                continue;
            }
            final ItemCardReader reader = new ItemCardReader(card);
            final CardState state = reader.getState();
            List<PanelString> data;
            if (state != CardState.OK && state != CardState.CUSTOM_ERROR) {
                data = ItemCardReader.getStateMessage(state);
            }
            else {
                data = this.getCardData(settings, card, reader, isServer, showLabels);
            }
            if (data == null) {
                continue;
            }
            joinedData.addAll(data);
            anyCardFound = true;
        }
        if (anyCardFound) {
            return joinedData;
        }
        return null;
    }
    
    public List<String> getPanelStringList(final boolean isRaw) {
        final List<PanelString> joinedData = this.getPanelStringList(true, false);
        final List<String> list = (List<String>)NonNullList.func_191196_a();
        if (joinedData == null || joinedData.size() == 0) {
            return list;
        }
        for (final PanelString panelString : joinedData) {
            if (panelString.textLeft != null) {
                list.add(this.formatString(panelString.textLeft, isRaw));
            }
            if (panelString.textCenter != null) {
                list.add(this.formatString(panelString.textCenter, isRaw));
            }
            if (panelString.textRight != null) {
                list.add(this.formatString(panelString.textRight, isRaw));
            }
        }
        return list;
    }
    
    private String formatString(final String text, final boolean isRaw) {
        return isRaw ? text : text.replaceAll("\\u00a7[1-9,a-f]", "");
    }
    
    public int getCardSlot(final ItemStack card) {
        if (card.func_190926_b()) {
            return 0;
        }
        int slot = 0;
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            final ItemStack stack = this.func_70301_a(i);
            if (!stack.func_190926_b() && stack.equals(card)) {
                slot = i;
                break;
            }
        }
        return slot;
    }
    
    private void processCard(final ItemStack card, final int slot, final ItemStack stack) {
        if (ItemCardMain.isCard(card)) {
            final ItemCardReader reader = new ItemCardReader(card);
            ItemCardMain.updateCardNBT(card, this.field_145850_b, this.field_174879_c, reader, stack);
            ItemCardMain.sendCardToWS(this.getPanelStringList(true, this.getShowLabels()), reader);
            reader.updateClient(card, this, slot);
        }
    }
    
    public boolean isColoredEval() {
        final ItemStack stack = this.func_70301_a(2);
        return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 1;
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (!this.field_145850_b.field_72995_K) {
            this.setColored(this.isColoredEval());
            if (this.powered) {
                final ItemStack itemStack = this.func_70301_a(this.getSlotUpgradeRange());
                for (final ItemStack card : this.getCards()) {
                    this.processCard(card, this.getCardSlot(card), itemStack);
                }
            }
        }
    }
    
    public byte getSlotUpgradeRange() {
        return 1;
    }
    
    public boolean isCardSlot(final int slot) {
        return slot == 0;
    }
    
    public Map<String, Integer> getDisplaySettingsForSlot(final int slot) {
        if (!this.displaySettings.containsKey(slot)) {
            this.displaySettings.put(slot, new HashMap<String, Integer>());
        }
        return this.displaySettings.get(slot);
    }
    
    public int getDisplaySettingsForCardInSlot(final int slot) {
        final ItemStack card = this.func_70301_a(slot);
        if (card.func_190926_b()) {
            return 0;
        }
        return this.getDisplaySettingsByCard(card);
    }
    
    public int getDisplaySettingsByCard(final ItemStack card) {
        final int slot = this.getCardSlot(card);
        if (card.func_190926_b()) {
            return 0;
        }
        if (this.displaySettings.containsKey(slot)) {
            for (final Map.Entry<String, Integer> entry : this.displaySettings.get(slot).entrySet()) {
                if (StringUtils.getItemId(card).equals(entry.getKey())) {
                    return entry.getValue();
                }
            }
        }
        return 2147482623;
    }
    
    public void setDisplaySettings(final int slot, final int settings) {
        if (!this.isCardSlot(slot)) {
            return;
        }
        final ItemStack stack = this.func_70301_a(slot);
        if (!ItemCardMain.isCard(stack)) {
            return;
        }
        if (!this.displaySettings.containsKey(slot)) {
            this.displaySettings.put(slot, new HashMap<String, Integer>());
        }
        this.displaySettings.get(slot).put(StringUtils.getItemId(stack), settings);
        if (!this.field_145850_b.field_72995_K) {
            this.notifyBlockUpdate();
        }
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int index, final ItemStack stack) {
        switch (index) {
            case 0: {
                return ItemCardMain.isCard(stack);
            }
            case 1: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 0;
            }
            case 2: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 1;
            }
            case 3: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 2;
            }
            default: {
                return false;
            }
        }
    }
    
    public void setScreen(final Screen screen) {
        this.screen = screen;
    }
    
    public Screen getScreen() {
        return this.screen;
    }
    
    public void updateData() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.screen == null) {
            this.screenData = null;
        }
        else {
            this.screenData = this.screen.toTag();
        }
        this.notifyBlockUpdate();
    }
    
    public void updateBlockState(final IBlockState state) {
        final boolean flag = this.field_145850_b.func_175640_z(this.field_174879_c);
        this.powered = flag;
        if (flag == (boolean)state.func_177229_b((IProperty)FacingBlockActive.ACTIVE)) {
            return;
        }
        if (flag) {
            this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 4);
        }
        else {
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177231_a((IProperty)FacingBlockActive.ACTIVE), 2);
            this.updateExtenders(false);
        }
    }
    
    public void updateExtenders(final Boolean active) {
        if (this.screen == null) {
            return;
        }
        for (int x = this.screen.minX; x <= this.screen.maxX; ++x) {
            for (int y = this.screen.minY; y <= this.screen.maxY; ++y) {
                for (int z = this.screen.minZ; z <= this.screen.maxZ; ++z) {
                    final BlockPos pos = new BlockPos(x, y, z);
                    final IBlockState state = this.field_145850_b.func_180495_p(pos);
                    if (state.func_177230_c() instanceof InfoPanelExtender || state.func_177230_c() instanceof HoloPanelExtender) {
                        this.field_145850_b.func_180501_a(pos, state.func_177226_a((IProperty)FacingBlockActive.ACTIVE, (Comparable)active), 2);
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.screen == null) {
            return new AxisAlignedBB(this.field_174879_c.func_177982_a(0, 0, 0), this.field_174879_c.func_177982_a(1, 1, 1));
        }
        return new AxisAlignedBB(new BlockPos(this.screen.minX, this.screen.minY, this.screen.minZ), new BlockPos(this.screen.maxX + 1, this.screen.maxY + 1, this.screen.maxZ + 1));
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    @SideOnly(Side.CLIENT)
    public int findTexture() {
        final Screen scr = this.getScreen();
        Label_1263: {
            if (scr != null) {
                final BlockPos pos = this.func_174877_v();
                switch (this.getFacing()) {
                    case UP: {
                        switch (this.getRotation()) {
                            case NORTH: {
                                return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 4 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case SOUTH: {
                                return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 4 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 8 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case WEST: {
                                return 8 * this.boolToInt(pos.func_177958_n() == scr.minX) + 4 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case EAST: {
                                return 4 * this.boolToInt(pos.func_177958_n() == scr.minX) + 8 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            default: {
                                break Label_1263;
                            }
                        }
                        break;
                    }
                    case DOWN: {
                        switch (this.getRotation()) {
                            case NORTH: {
                                return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 4 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case SOUTH: {
                                return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 4 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 8 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case WEST: {
                                return 8 * this.boolToInt(pos.func_177958_n() == scr.minX) + 4 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case EAST: {
                                return 4 * this.boolToInt(pos.func_177958_n() == scr.minX) + 8 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            default: {
                                break Label_1263;
                            }
                        }
                        break;
                    }
                    case NORTH: {
                        return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case SOUTH: {
                        return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case WEST: {
                        return 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case EAST: {
                        return 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                }
            }
        }
        return 15;
    }
    
    protected int boolToInt(final boolean b) {
        return b ? 1 : 0;
    }
    
    public boolean runTouchAction(final ItemStack stack, final BlockPos pos, final float hitX, final float hitY, final float hitZ) {
        if (this.field_145850_b.field_72995_K) {
            return false;
        }
        final ItemStack card = this.func_70301_a(0);
        this.runTouchAction(this, card, stack, 0, true);
        return true;
    }
    
    public boolean isTouchCard() {
        return this.isTouchCard(this.func_70301_a(0));
    }
    
    public boolean isTouchCard(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return !stack.func_190926_b() && item instanceof ITouchAction && ((ITouchAction)item).enableTouch(stack);
    }
    
    public boolean hasBars() {
        return this.hasBars(this.func_70301_a(0));
    }
    
    public boolean hasBars(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return !stack.func_190926_b() && item instanceof IHasBars && ((IHasBars)item).enableBars(stack) && (this.getDisplaySettingsForCardInSlot(0) & 0x400) > 0;
    }
    
    public void renderImage(final TextureManager manager, final double displayWidth, final double displayHeight) {
        final ItemStack stack = this.func_70301_a(0);
        final Item card = stack.func_77973_b();
        if (this.isTouchCard()) {
            ((ITouchAction)card).renderImage(manager, new ItemCardReader(stack));
        }
        if (this.hasBars()) {
            ((IHasBars)card).renderBars(manager, displayWidth, displayHeight, new ItemCardReader(stack));
        }
    }
    
    protected void runTouchAction(final TileEntityInfoPanel panel, final ItemStack cardStack, final ItemStack stack, final int slot, final boolean needsTouchUpgrade) {
        if (this.isTouchCard(cardStack) && (!needsTouchUpgrade || !this.func_70301_a(3).func_190926_b())) {
            final ICardReader reader = new ItemCardReader(cardStack);
            if (((ITouchAction)cardStack.func_77973_b()).runTouchAction(panel.func_145831_w(), reader, stack)) {
                reader.updateClient(cardStack, panel, slot);
            }
        }
    }
}
