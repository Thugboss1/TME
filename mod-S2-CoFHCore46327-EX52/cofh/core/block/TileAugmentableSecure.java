// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraft.util.text.TextComponentString;
import cofh.api.item.IUpgradeItem;
import cofh.core.network.PacketCore;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraftforge.fml.common.FMLCommonHandler;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.util.helpers.ItemHelper;
import cofh.api.item.IAugmentItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import com.google.common.base.Strings;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import cofh.core.util.helpers.SecurityHelper;
import cofh.core.init.CoreProps;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IWorldNameable;
import cofh.api.tileentity.IUpgradeable;
import cofh.api.tileentity.ITransferControl;
import cofh.api.core.ISecurable;
import cofh.api.core.IAugmentable;

public abstract class TileAugmentableSecure extends TileRSControl implements IAugmentable, ISecurable, ITransferControl, IUpgradeable, IWorldNameable
{
    public static final int BASE_AUGMENTS = 0;
    protected boolean[] augmentStatus;
    protected ItemStack[] augments;
    protected GameProfile owner;
    protected AccessMode access;
    protected boolean canAccess;
    protected byte level;
    protected boolean hasAutoInput;
    protected boolean hasAutoOutput;
    protected boolean hasRedstoneControl;
    public boolean isCreative;
    protected boolean enableAutoInput;
    protected boolean enableAutoOutput;
    protected static final int[] FLUID_TRANSFER;
    protected static final int[] ITEM_TRANSFER;
    
    public TileAugmentableSecure() {
        this.augmentStatus = new boolean[this.getNumAugmentSlots(0)];
        this.augments = new ItemStack[this.getNumAugmentSlots(0)];
        this.owner = CoreProps.DEFAULT_OWNER;
        this.access = AccessMode.PUBLIC;
        this.canAccess = true;
        this.level = 0;
        this.hasAutoInput = false;
        this.hasAutoOutput = false;
        this.hasRedstoneControl = false;
        this.isCreative = false;
        this.enableAutoInput = false;
        this.enableAutoOutput = false;
    }
    
    public boolean isAugmentable() {
        return this.augments.length > 0;
    }
    
    public boolean isSecured() {
        return !SecurityHelper.isDefaultUUID(this.owner.getId());
    }
    
    public boolean enableSecurity() {
        return true;
    }
    
    public final boolean hasRedstoneControl() {
        return this.hasRedstoneControl;
    }
    
    protected boolean setLevel(int level) {
        if (level >= 0) {
            if (level > 4) {
                level = 4;
            }
            this.level = (byte)level;
        }
        if (this.augments.length > 0) {
            final ItemStack[] tempAugments = new ItemStack[this.augments.length];
            for (int i = 0; i < this.augments.length; ++i) {
                tempAugments[i] = (this.augments[i].func_190926_b() ? ItemStack.field_190927_a : this.augments[i].func_77946_l());
            }
            Arrays.fill(this.augments = new ItemStack[this.getNumAugmentSlots(level)], ItemStack.field_190927_a);
            for (int i = 0; i < tempAugments.length; ++i) {
                this.augments[i] = (tempAugments[i].func_190926_b() ? ItemStack.field_190927_a : tempAugments[i].func_77946_l());
            }
            this.augmentStatus = new boolean[this.getNumAugmentSlots(level)];
        }
        else {
            Arrays.fill(this.augments = new ItemStack[this.getNumAugmentSlots(level)], ItemStack.field_190927_a);
            this.augmentStatus = new boolean[this.getNumAugmentSlots(level)];
        }
        this.setLevelFlags();
        return true;
    }
    
    protected int getFluidTransfer(final int level) {
        return TileAugmentableSecure.FLUID_TRANSFER[MathHelper.clamp(level, 0, 4)];
    }
    
    protected int getNumAugmentSlots(final int level) {
        return 0 + level;
    }
    
    protected void setLevelFlags() {
        this.hasAutoInput = false;
        this.hasAutoOutput = false;
        this.hasRedstoneControl = false;
        if (this.level >= this.getLevelAutoInput()) {
            this.hasAutoInput = true;
        }
        if (this.level >= this.getLevelAutoOutput()) {
            this.hasAutoOutput = true;
        }
        if (this.level >= this.getLevelRSControl()) {
            this.hasRedstoneControl = true;
        }
    }
    
    protected int getLevelAutoInput() {
        return 0;
    }
    
    protected int getLevelAutoOutput() {
        return 0;
    }
    
    protected int getLevelRSControl() {
        return 0;
    }
    
    public void receiveGuiNetworkData(final int id, final int data) {
        if (data == 0) {
            this.canAccess = false;
        }
        else {
            this.canAccess = true;
        }
    }
    
    public void sendGuiNetworkData(final Container container, final IContainerListener listener) {
        super.sendGuiNetworkData(container, listener);
        if (listener instanceof EntityPlayer) {
            listener.func_71112_a(container, 0, (int)(this.canPlayerAccess((EntityPlayer)listener) ? 1 : 0));
        }
    }
    
    public boolean canAccess() {
        return this.canAccess;
    }
    
    public boolean openGui(final EntityPlayer player) {
        if (this.canPlayerAccess(player)) {
            if (this.hasGui()) {
                player.openGui(this.getMod(), 0, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
            }
            return this.hasGui();
        }
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.secure.warning", new Object[] { this.getOwnerName() }));
        }
        return this.hasGui();
    }
    
    public boolean openConfigGui(final EntityPlayer player) {
        if (this.canPlayerAccess(player)) {
            if (this.hasConfigGui()) {
                player.openGui(this.getMod(), 1, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
            }
            return this.hasConfigGui();
        }
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.secure.warning", new Object[] { this.getOwnerName() }));
        }
        return this.hasConfigGui();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.owner = CoreProps.DEFAULT_OWNER;
        this.access = AccessMode.values()[nbt.func_74771_c("Access")];
        final String uuid = nbt.func_74779_i("OwnerUUID");
        final String name = nbt.func_74779_i("Owner");
        final GameProfile profile = new GameProfile(UUID.fromString(uuid), name);
        if (!CoreProps.DEFAULT_OWNER.equals((Object)profile)) {
            if (!Strings.isNullOrEmpty(uuid)) {
                this.setOwner(profile);
            }
            else if (!Strings.isNullOrEmpty(name)) {
                this.setOwnerName(name);
            }
        }
        if (!this.enableSecurity()) {
            this.access = AccessMode.PUBLIC;
        }
        this.level = nbt.func_74771_c("Level");
        this.isCreative = nbt.func_74767_n("Creative");
        this.enableAutoInput = nbt.func_74767_n("EnableIn");
        this.enableAutoOutput = nbt.func_74767_n("EnableOut");
        this.setLevel(this.level);
        this.readAugmentsFromNBT(nbt);
        this.updateAugmentStatus();
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("Access", (byte)this.access.ordinal());
        nbt.func_74778_a("OwnerUUID", this.owner.getId().toString());
        nbt.func_74778_a("Owner", this.owner.getName());
        nbt.func_74774_a("Level", this.level);
        nbt.func_74757_a("Creative", this.isCreative);
        nbt.func_74757_a("EnableIn", this.enableAutoInput);
        nbt.func_74757_a("EnableOut", this.enableAutoOutput);
        this.writeAugmentsToNBT(nbt);
        return nbt;
    }
    
    public void readAugmentsFromNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Augments", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final int slot = tag.func_74762_e("Slot");
            if (slot >= 0 && slot < this.augments.length) {
                this.augments[slot] = new ItemStack(tag);
            }
        }
    }
    
    public void writeAugmentsToNBT(final NBTTagCompound nbt) {
        if (this.augments.length <= 0) {
            return;
        }
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.augments.length; ++i) {
            if (!this.augments[i].func_190926_b()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("Slot", i);
                this.augments[i].func_77955_b(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("Augments", (NBTBase)list);
    }
    
    public PacketBase getAccessPacket() {
        final PacketBase payload = super.getAccessPacket();
        payload.addByte((byte)this.access.ordinal());
        return payload;
    }
    
    protected void handleAccessPacket(final PacketBase payload) {
        super.handleAccessPacket(payload);
        this.access = AccessMode.values()[payload.getByte()];
        this.callBlockUpdate();
    }
    
    @Override
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addByte((byte)this.access.ordinal());
        payload.addUUID(this.owner.getId());
        payload.addString(this.owner.getName());
        payload.addByte(this.level);
        payload.addBool(this.isCreative);
        payload.addBool(this.hasAutoInput);
        payload.addBool(this.hasAutoOutput);
        payload.addBool(this.hasRedstoneControl);
        payload.addBool(this.enableAutoInput);
        payload.addBool(this.enableAutoOutput);
        return payload;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.access = AccessMode.values()[payload.getByte()];
        this.owner = CoreProps.DEFAULT_OWNER;
        this.setOwner(new GameProfile(payload.getUUID(), payload.getString()));
        final byte tmpLevel = payload.getByte();
        this.isCreative = payload.getBool();
        this.hasAutoInput = payload.getBool();
        this.hasAutoOutput = payload.getBool();
        this.hasRedstoneControl = payload.getBool();
        this.enableAutoInput = payload.getBool();
        this.enableAutoOutput = payload.getBool();
        if (tmpLevel != this.level) {
            this.setLevel(tmpLevel);
        }
    }
    
    protected void preAugmentInstall() {
    }
    
    protected void postAugmentInstall() {
    }
    
    protected boolean isValidAugment(final IAugmentItem.AugmentType type, final String id) {
        return false;
    }
    
    protected boolean installAugmentToSlot(final int slot) {
        return false;
    }
    
    @Override
    public boolean installAugment(final ItemStack augment) {
        if (!this.isValidAugment(augment)) {
            return false;
        }
        for (int i = 0; i < this.augments.length; ++i) {
            if (this.augments[i].func_190926_b()) {
                this.augments[i] = ItemHelper.cloneStack(augment, 1);
                this.updateAugmentStatus();
                this.markChunkDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isValidAugment(final ItemStack augment) {
        return AugmentHelper.isAugmentItem(augment) && this.isValidAugment(AugmentHelper.getAugmentType(augment), AugmentHelper.getAugmentIdentifier(augment));
    }
    
    @Override
    public ItemStack[] getAugmentSlots() {
        return this.augments;
    }
    
    @Override
    public void updateAugmentStatus() {
        this.preAugmentInstall();
        for (int i = 0; i < this.augments.length; ++i) {
            this.augmentStatus[i] = false;
            if (AugmentHelper.isAugmentItem(this.augments[i])) {
                this.augmentStatus[i] = this.installAugmentToSlot(i);
            }
        }
        this.postAugmentInstall();
    }
    
    @Override
    public boolean setAccess(final AccessMode access) {
        this.access = access;
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            this.sendAccessPacket();
        }
        return true;
    }
    
    @Override
    public boolean setOwnerName(final String name) {
        if (this.owner != CoreProps.DEFAULT_OWNER) {
            return false;
        }
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) {
            return false;
        }
        if (Strings.isNullOrEmpty(name) || CoreProps.DEFAULT_OWNER.getName().equalsIgnoreCase(name)) {
            return false;
        }
        final String uuid = PreYggdrasilConverter.func_187473_a(server, name);
        return !Strings.isNullOrEmpty(uuid) && this.setOwner(new GameProfile(UUID.fromString(uuid), name));
    }
    
    @Override
    public boolean setOwner(final GameProfile profile) {
        if (this.owner != CoreProps.DEFAULT_OWNER) {
            return false;
        }
        if (SecurityHelper.isDefaultUUID(this.owner.getId())) {
            this.owner = profile;
            if (!SecurityHelper.isDefaultUUID(this.owner.getId())) {
                if (FMLCommonHandler.instance().getMinecraftServerInstance() != null) {
                    new Thread("CoFH User Loader") {
                        @Override
                        public void run() {
                            TileAugmentableSecure.this.owner = SecurityHelper.getProfile(TileAugmentableSecure.this.owner.getId(), TileAugmentableSecure.this.owner.getName());
                        }
                    }.start();
                }
                if (this.field_145850_b != null) {
                    this.markChunkDirty();
                    this.sendTilePacket(Side.CLIENT);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public AccessMode getAccess() {
        return this.access;
    }
    
    @Override
    public String getOwnerName() {
        final String name = this.owner.getName();
        if (name == null) {
            return StringHelper.localize("info.cofh.anotherplayer");
        }
        return name;
    }
    
    @Override
    public GameProfile getOwner() {
        return this.owner;
    }
    
    @Override
    public boolean hasTransferIn() {
        return this.hasAutoInput;
    }
    
    @Override
    public boolean hasTransferOut() {
        return this.hasAutoOutput;
    }
    
    @Override
    public boolean getTransferIn() {
        return this.hasTransferIn() && this.enableAutoInput;
    }
    
    @Override
    public boolean getTransferOut() {
        return this.hasTransferOut() && this.enableAutoOutput;
    }
    
    @Override
    public boolean setTransferIn(final boolean input) {
        if (!this.hasAutoInput) {
            return false;
        }
        this.enableAutoInput = input;
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketCore.sendTransferUpdatePacketToServer(this, this.field_174879_c);
        }
        else {
            this.sendTilePacket(Side.CLIENT);
        }
        return true;
    }
    
    @Override
    public boolean setTransferOut(final boolean output) {
        if (!this.hasAutoOutput) {
            return false;
        }
        this.enableAutoOutput = output;
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketCore.sendTransferUpdatePacketToServer(this, this.field_174879_c);
        }
        else {
            this.sendTilePacket(Side.CLIENT);
        }
        return true;
    }
    
    @Override
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade)) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return true;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return true;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative;
            }
        }
        return false;
    }
    
    @Override
    public boolean installUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade)) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    this.setLevel(uLevel);
                    break;
                }
                return false;
            }
            case FULL: {
                if (uLevel > this.level) {
                    this.setLevel(uLevel);
                    break;
                }
                return false;
            }
            case ENDER: {
                return false;
            }
            case CREATIVE: {
                if (this.isCreative) {
                    return false;
                }
                if (this.level >= 0) {
                    this.isCreative = true;
                    this.setLevel(4);
                    break;
                }
                return false;
            }
        }
        this.updateAugmentStatus();
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    @Override
    public int getLevel() {
        return this.level;
    }
    
    public String func_70005_c_() {
        return this.customName.isEmpty() ? this.getTileName() : this.customName;
    }
    
    public boolean func_145818_k_() {
        return !this.customName.isEmpty();
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    static {
        FLUID_TRANSFER = new int[] { 1000, 1000, 3000, 6000, 10000 };
        ITEM_TRANSFER = new int[] { 16, 16, 28, 44, 64 };
    }
}
