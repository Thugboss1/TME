// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.security.ISecurityTile;
import java.util.UUID;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import mekanism.common.tier.BaseTier;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasRegistry;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fml.relauncher.Side;
import mekanism.common.util.SecurityUtils;
import mekanism.client.MekanismClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.tier.GasTankTier;
import mekanism.common.tile.TileEntityGasTank;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.LangUtils;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.Block;
import mekanism.common.security.ISecurityItem;
import mekanism.common.base.ITierItem;
import mekanism.common.base.ISustainedInventory;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemBlock;

public class ItemBlockGasTank extends ItemBlock implements IGasItem, ISustainedInventory, ITierItem, ISecurityItem
{
    public static final int TRANSFER_RATE = 256;
    public Block metaBlock;
    public int MAX_GAS;
    
    public ItemBlockGasTank(final Block block) {
        super(block);
        this.MAX_GAS = 96000;
        this.metaBlock = block;
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack itemstack) {
        return LangUtils.localize("tile.GasTank" + this.getBaseTier(itemstack).getSimpleName() + ".name");
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        final boolean place = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
        if (place) {
            final TileEntityGasTank tileEntity = (TileEntityGasTank)world.func_175625_s(pos);
            tileEntity.tier = GasTankTier.values()[this.getBaseTier(stack).ordinal()];
            tileEntity.gasTank.setMaxGas(tileEntity.tier.getStorage());
            tileEntity.gasTank.setGas(this.getGas(stack));
            tileEntity.getSecurity().setOwnerUUID(this.getOwnerUUID(stack));
            if (this.hasSecurity(stack)) {
                tileEntity.getSecurity().setMode(this.getSecurity(stack));
            }
            if (this.getOwnerUUID(stack) == null) {
                tileEntity.getSecurity().setOwnerUUID(player.func_110124_au());
            }
            if (ItemDataUtils.hasData(stack, "sideDataStored")) {
                tileEntity.getConfig().read(ItemDataUtils.getDataMap(stack));
                tileEntity.getEjector().read(ItemDataUtils.getDataMap(stack));
            }
            tileEntity.setInventory(this.getInventory(stack), new Object[0]);
            if (!world.field_72995_K) {
                Mekanism.packetHandler.sendUpdatePacket(tileEntity);
            }
        }
        return place;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        final GasStack gasStack = this.getGas(itemstack);
        if (gasStack == null) {
            list.add(EnumColor.DARK_RED + LangUtils.localize("gui.empty") + ".");
        }
        else {
            final String amount = (gasStack.amount == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : Integer.toString(gasStack.amount);
            list.add(EnumColor.ORANGE + gasStack.getGas().getLocalizedName() + ": " + EnumColor.GREY + amount);
        }
        final int cap = GasTankTier.values()[this.getBaseTier(itemstack).ordinal()].getStorage();
        list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + ((cap == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : Integer.valueOf(cap)));
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
        }
        else {
            if (this.hasSecurity(itemstack)) {
                list.add(SecurityUtils.getOwnerDisplay((EntityPlayer)Minecraft.func_71410_x().field_71439_g, MekanismClient.clientUUIDMap.get(this.getOwnerUUID(itemstack))));
                list.add(EnumColor.GREY + LangUtils.localize("gui.security") + ": " + SecurityUtils.getSecurityDisplay(itemstack, Side.CLIENT));
                if (SecurityUtils.isOverridden(itemstack, Side.CLIENT)) {
                    list.add(EnumColor.RED + "(" + LangUtils.localize("gui.overridden") + ")");
                }
            }
            list.add(EnumColor.AQUA + LangUtils.localize("tooltip.inventory") + ": " + EnumColor.GREY + LangUtils.transYesNo(this.getInventory(itemstack) != null && this.getInventory(itemstack).func_74745_c() != 0));
        }
    }
    
    public GasStack getGas(final ItemStack itemstack) {
        return GasStack.readFromNBT(ItemDataUtils.getCompound(itemstack, "stored"));
    }
    
    public void setGas(final ItemStack itemstack, final GasStack stack) {
        if (stack == null || stack.amount == 0) {
            ItemDataUtils.removeData(itemstack, "stored");
        }
        else {
            final int amount = Math.max(0, Math.min(stack.amount, this.getMaxGas(itemstack)));
            final GasStack gasStack = new GasStack(stack.getGas(), amount);
            ItemDataUtils.setCompound(itemstack, "stored", gasStack.write(new NBTTagCompound()));
        }
    }
    
    public ItemStack getEmptyItem(final GasTankTier tier) {
        final ItemStack empty = new ItemStack((Item)this);
        this.setBaseTier(empty, tier.getBaseTier());
        this.setGas(empty, null);
        return empty;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        for (final GasTankTier tier : GasTankTier.values()) {
            final ItemStack empty = new ItemStack((Item)this);
            this.setBaseTier(empty, tier.getBaseTier());
            list.add((Object)empty);
        }
        if (MekanismConfig.current().general.prefilledGasTanks.val()) {
            for (final Gas type : GasRegistry.getRegisteredGasses()) {
                if (type.isVisible()) {
                    final ItemStack filled = new ItemStack((Item)this);
                    this.setBaseTier(filled, BaseTier.CREATIVE);
                    this.setGas(filled, new GasStack(type, ((IGasItem)filled.func_77973_b()).getMaxGas(filled)));
                    list.add((Object)filled);
                }
            }
        }
    }
    
    public BaseTier getBaseTier(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return BaseTier.BASIC;
        }
        return BaseTier.values()[itemstack.func_77978_p().func_74762_e("tier")];
    }
    
    public void setBaseTier(final ItemStack itemstack, final BaseTier tier) {
        if (!itemstack.func_77942_o()) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        itemstack.func_77978_p().func_74768_a("tier", tier.ordinal());
    }
    
    public int getMaxGas(final ItemStack itemstack) {
        return GasTankTier.values()[this.getBaseTier(itemstack).ordinal()].getStorage();
    }
    
    public int getRate(final ItemStack itemstack) {
        return GasTankTier.values()[this.getBaseTier(itemstack).ordinal()].getOutput();
    }
    
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        if (this.getBaseTier(itemstack) == BaseTier.CREATIVE) {
            this.setGas(itemstack, new GasStack(stack.getGas(), Integer.MAX_VALUE));
            return stack.amount;
        }
        final int toUse = Math.min(this.getMaxGas(itemstack) - this.getStored(itemstack), Math.min(this.getRate(itemstack), stack.amount));
        this.setGas(itemstack, new GasStack(stack.getGas(), this.getStored(itemstack) + toUse));
        return toUse;
    }
    
    public GasStack removeGas(final ItemStack itemstack, final int amount) {
        if (this.getGas(itemstack) == null) {
            return null;
        }
        final Gas type = this.getGas(itemstack).getGas();
        final int gasToUse = Math.min(this.getStored(itemstack), Math.min(this.getRate(itemstack), amount));
        if (this.getBaseTier(itemstack) != BaseTier.CREATIVE) {
            this.setGas(itemstack, new GasStack(type, this.getStored(itemstack) - gasToUse));
        }
        return new GasStack(type, gasToUse);
    }
    
    private int getStored(final ItemStack itemstack) {
        return (this.getGas(itemstack) != null) ? this.getGas(itemstack).amount : 0;
    }
    
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return this.getGas(itemstack) == null || this.getGas(itemstack).getGas() == type;
    }
    
    public boolean canProvideGas(final ItemStack itemstack, final Gas type) {
        return this.getGas(itemstack) != null && (type == null || this.getGas(itemstack).getGas() == type);
    }
    
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (data[0] instanceof ItemStack) {
            ItemDataUtils.setList((ItemStack)data[0], "Items", nbtTags);
        }
    }
    
    public NBTTagList getInventory(final Object... data) {
        if (data[0] instanceof ItemStack) {
            return ItemDataUtils.getList((ItemStack)data[0], "Items");
        }
        return null;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getGas(stack) != null;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - ((this.getGas(stack) != null) ? this.getGas(stack).amount : 0.0) / this.getMaxGas(stack);
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    public UUID getOwnerUUID(final ItemStack stack) {
        if (ItemDataUtils.hasData(stack, "ownerUUID")) {
            return UUID.fromString(ItemDataUtils.getString(stack, "ownerUUID"));
        }
        return null;
    }
    
    public void setOwnerUUID(final ItemStack stack, final UUID owner) {
        if (owner == null) {
            ItemDataUtils.removeData(stack, "ownerUUID");
        }
        else {
            ItemDataUtils.setString(stack, "ownerUUID", owner.toString());
        }
    }
    
    public ISecurityTile.SecurityMode getSecurity(final ItemStack stack) {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return ISecurityTile.SecurityMode.PUBLIC;
        }
        return ISecurityTile.SecurityMode.values()[ItemDataUtils.getInt(stack, "security")];
    }
    
    public void setSecurity(final ItemStack stack, final ISecurityTile.SecurityMode mode) {
        ItemDataUtils.setInt(stack, "security", mode.ordinal());
    }
    
    public boolean hasSecurity(final ItemStack stack) {
        return true;
    }
    
    public boolean hasOwner(final ItemStack stack) {
        return this.hasSecurity(stack);
    }
}
