// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.storage.GuiStrongbox;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import cofh.thermalexpansion.gui.container.storage.ContainerStrongbox;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.core.util.helpers.ServerHelper;
import java.util.Arrays;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.init.CoreProps;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import cofh.core.util.helpers.MathHelper;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Optional;
import vazkii.quark.api.IDropoffManager;
import cofh.api.tileentity.IInventoryRetainer;
import cofh.api.tileentity.IReconfigurableFacing;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.ITickable;
import cofh.core.block.TileInventory;

@Optional.Interface(iface = "vazkii.quark.api.IDropoffManager", modid = "quark")
public class TileStrongbox extends TileInventory implements ITickable, ISidedInventory, IReconfigurableFacing, IInventoryRetainer, IDropoffManager
{
    private static final int TIME_CONSTANT = 200;
    byte facing;
    public byte enchantHolding;
    private int offset;
    public float prevLidAngle;
    public float lidAngle;
    public int numUsingPlayers;
    
    public static void initialize() {
        GameRegistry.registerTileEntity((Class)TileStrongbox.class, "thermalexpansion:storage_strongbox");
        config();
    }
    
    public static void config() {
        final String category = "Storage.Strongbox";
        String comment = "If TRUE, Strongboxes are enabled.";
        BlockStrongbox.enable = ThermalExpansion.CONFIG.get(category, "Enable", BlockStrongbox.enable, comment);
        comment = "If TRUE, Strongboxes may be turned into Creative versions using a Creative Conversion Kit.";
        BlockStrongbox.enableCreative = ThermalExpansion.CONFIG.get(category, "Creative", BlockStrongbox.enableCreative, comment);
        comment = "If TRUE, Strongboxes are securable.";
        BlockStrongbox.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", BlockStrongbox.enableSecurity, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        BlockStrongbox.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", BlockStrongbox.enableClassicRecipes, comment);
        comment = "If TRUE, Strongboxes can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        BlockStrongbox.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", BlockStrongbox.enableUpgradeKitCrafting, comment);
    }
    
    public TileStrongbox() {
        this.facing = 3;
        this.offset = MathHelper.RANDOM.nextInt(200);
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.storage.strongbox.name";
    }
    
    public int getComparatorInputOverride() {
        return this.getAccess().isPublic() ? Container.func_94526_b((IInventory)this) : 0;
    }
    
    public boolean enableSecurity() {
        return BlockStrongbox.enableSecurity;
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade)) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return !BlockStrongbox.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !BlockStrongbox.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && BlockStrongbox.enableCreative;
            }
        }
        return false;
    }
    
    protected boolean setLevel(final int level) {
        if (super.setLevel(level)) {
            if (this.inventory.length != CoreProps.STORAGE_SIZE[this.getStorageIndex()]) {
                final ItemStack[] tempInv = new ItemStack[this.inventory.length];
                for (int i = 0; i < tempInv.length && i < this.inventory.length; ++i) {
                    tempInv[i] = (this.inventory[i].func_190926_b() ? ItemStack.field_190927_a : this.inventory[i].func_77946_l());
                }
                this.createInventory();
                for (int i = 0; i < tempInv.length && i < this.inventory.length; ++i) {
                    this.inventory[i] = (tempInv[i].func_190926_b() ? ItemStack.field_190927_a : tempInv[i].func_77946_l());
                }
            }
            return true;
        }
        return false;
    }
    
    protected int getNumAugmentSlots(final int level) {
        return 0;
    }
    
    public boolean hasClientUpdate() {
        return true;
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        return this.rotateBlock();
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 1) {
            this.numUsingPlayers = type;
            return true;
        }
        return false;
    }
    
    public void func_73660_a() {
        this.getNumPlayers();
        if (this.numUsingPlayers > 0 && !this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 200L == 0L) {
            this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, this.numUsingPlayers);
        }
        this.prevLidAngle = this.lidAngle;
        this.lidAngle = MathHelper.approachLinear(this.lidAngle, (this.numUsingPlayers > 0) ? 1.0f : 0.0f, 0.1f);
        if (this.prevLidAngle >= 0.5 && this.lidAngle < 0.5) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187651_T, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
        else if (this.prevLidAngle == 0.0f && this.lidAngle > 0.0f) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187657_V, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
    }
    
    public static int getCapacity(final int level, final int enchant) {
        return CoreProps.STORAGE_SIZE[Math.min(2 * (1 + level) + enchant, CoreProps.STORAGE_SIZE.length - 1)];
    }
    
    public void createInventory() {
        Arrays.fill(this.inventory = new ItemStack[CoreProps.STORAGE_SIZE[this.getStorageIndex()]], ItemStack.field_190927_a);
    }
    
    public void getNumPlayers() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        if (this.numUsingPlayers != 0 && (this.field_145850_b.func_82737_E() + this.offset) % 200L == 0L) {
            this.numUsingPlayers = 0;
            final float dist = 5.0f;
            for (final EntityPlayer player : this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - dist), (double)(this.field_174879_c.func_177956_o() - dist), (double)(this.field_174879_c.func_177952_p() - dist), (double)(this.field_174879_c.func_177958_n() + 1 + dist), (double)(this.field_174879_c.func_177956_o() + 1 + dist), (double)(this.field_174879_c.func_177952_p() + 1 + dist)))) {
                if (player.field_71070_bA instanceof ContainerStrongbox) {
                    final TileStrongbox box = ((ContainerStrongbox)player.field_71070_bA).getTile();
                    if (box != this) {
                        continue;
                    }
                    ++this.numUsingPlayers;
                }
            }
        }
    }
    
    public int getStorageIndex() {
        if (this.isCreative) {
            return 0;
        }
        return Math.min(2 * (1 + this.level) + this.enchantHolding, CoreProps.STORAGE_SIZE.length - 1);
    }
    
    public double getRadianLidAngle(final float f) {
        float angle = MathHelper.interpolate(this.prevLidAngle, this.lidAngle, f);
        angle = 1.0f - angle;
        angle = 1.0f - angle * angle * angle;
        return angle * 3.141592653589793 * -0.5;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBreakTexture() {
        if (this.isCreative) {
            return TETextures.STRONGBOX_TOP_C;
        }
        return TETextures.STRONGBOX_TOP[this.level];
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiStrongbox(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerStrongbox(inventory, (TileEntity)this);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        this.enchantHolding = nbt.func_74771_c("EncHolding");
        super.func_145839_a(nbt);
        this.facing = nbt.func_74771_c("Facing");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("Facing", this.facing);
        nbt.func_74774_a("EncHolding", this.enchantHolding);
        return nbt;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addByte(this.facing);
        payload.addByte(this.enchantHolding);
        return payload;
    }
    
    public PacketBase getGuiPacket() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.facing = payload.getByte();
        final byte tempEnchant = this.enchantHolding;
        this.enchantHolding = payload.getByte();
        if (this.inventory.length <= 0 || this.enchantHolding != tempEnchant) {
            this.createInventory();
        }
    }
    
    public ItemStack func_70298_a(final int slot, final int amount) {
        if (this.isCreative) {
            return ItemHelper.cloneStack(this.inventory[slot], amount);
        }
        return super.func_70298_a(slot, amount);
    }
    
    public ItemStack func_70301_a(final int slot) {
        if (this.isCreative) {
            return ItemHelper.cloneStack(this.inventory[slot]);
        }
        return super.func_70301_a(slot);
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (!this.isCreative) {
            super.func_70299_a(slot, stack);
            return;
        }
        if (stack.func_190926_b()) {
            return;
        }
        (this.inventory[slot] = stack).func_190920_e(stack.func_77976_d());
    }
    
    public void func_174889_b(final EntityPlayer player) {
        if (player.func_175149_v()) {
            return;
        }
        if (this.numUsingPlayers < 0) {
            this.numUsingPlayers = 0;
        }
        ++this.numUsingPlayers;
        this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, this.numUsingPlayers);
        this.callNeighborStateChange();
    }
    
    public void func_174886_c(final EntityPlayer player) {
        if (player.func_175149_v()) {
            return;
        }
        if (this.func_145838_q() instanceof BlockStrongbox) {
            --this.numUsingPlayers;
            this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, this.numUsingPlayers);
            this.callNeighborStateChange();
        }
    }
    
    public int getFacing() {
        return this.facing;
    }
    
    public boolean allowYAxisFacing() {
        return false;
    }
    
    public boolean rotateBlock() {
        this.facing = BlockHelper.SIDE_LEFT[this.facing];
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 2 || side > 5) {
            return false;
        }
        this.facing = (byte)side;
        this.func_70296_d();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.access.isPublic() ? CoreProps.SLOTS[this.getStorageIndex()] : CoreProps.EMPTY_INVENTORY;
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.access.isPublic();
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.access.isPublic();
    }
    
    public boolean retainInventory() {
        return true;
    }
    
    public boolean acceptsDropoff(final EntityPlayer player) {
        return player != null && this.canPlayerAccess(player);
    }
}
