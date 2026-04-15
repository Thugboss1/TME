// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.Mekanism;
import mekanism.common.tile.TileEntityInductionCell;
import mekanism.common.tile.TileEntityBin;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.ItemDataUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import net.minecraft.client.settings.GameSettings;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tier.BinTier;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.inventory.InventoryBin;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.tier.BaseTier;
import mekanism.common.tier.InductionProviderTier;
import mekanism.common.MekanismBlocks;
import mekanism.common.tier.InductionCellTier;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import mekanism.common.base.ITierItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.item.ItemBlock;

public class ItemBlockBasic extends ItemBlock implements IEnergizedItem, ITierItem
{
    public Block metaBlock;
    
    public ItemBlockBasic(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        if (BlockStateBasic.BasicBlockType.get(stack) == BlockStateBasic.BasicBlockType.BIN) {
            return 1;
        }
        return super.getItemStackLimit(stack);
    }
    
    public ItemStack getUnchargedCell(final InductionCellTier tier) {
        final ItemStack stack = new ItemStack(MekanismBlocks.BasicBlock2, 1, 3);
        this.setBaseTier(stack, tier.getBaseTier());
        return stack;
    }
    
    public ItemStack getUnchargedProvider(final InductionProviderTier tier) {
        final ItemStack stack = new ItemStack(MekanismBlocks.BasicBlock2, 1, 4);
        this.setBaseTier(stack, tier.getBaseTier());
        return stack;
    }
    
    public BaseTier getBaseTier(final ItemStack itemstack) {
        if (itemstack.func_77978_p() == null) {
            return BaseTier.BASIC;
        }
        return BaseTier.values()[itemstack.func_77978_p().func_74762_e("tier")];
    }
    
    public void setBaseTier(final ItemStack itemstack, final BaseTier tier) {
        if (itemstack.func_77978_p() == null) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        itemstack.func_77978_p().func_74768_a("tier", tier.ordinal());
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(itemstack);
        if (type != null && type.hasDescription) {
            if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
                if (type == BlockStateBasic.BasicBlockType.BIN) {
                    final InventoryBin inv = new InventoryBin(itemstack);
                    if (inv.getItemCount() > 0) {
                        list.add(EnumColor.BRIGHT_GREEN + inv.getItemType().func_82833_r());
                        final String amountStr = (inv.getItemCount() == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : ("" + inv.getItemCount());
                        list.add(EnumColor.PURPLE + LangUtils.localize("tooltip.itemAmount") + ": " + EnumColor.GREY + amountStr);
                    }
                    else {
                        list.add(EnumColor.DARK_RED + LangUtils.localize("gui.empty"));
                    }
                    final int cap = BinTier.values()[this.getBaseTier(itemstack).ordinal()].getStorage();
                    list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + ((cap == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : Integer.valueOf(cap)) + " " + LangUtils.localize("transmission.Items"));
                }
                else if (type == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
                    final InductionCellTier tier = InductionCellTier.values()[this.getBaseTier(itemstack).ordinal()];
                    list.add(tier.getBaseTier().getColor() + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(tier.getMaxEnergy()));
                }
                else if (type == BlockStateBasic.BasicBlockType.INDUCTION_PROVIDER) {
                    final InductionProviderTier tier2 = InductionProviderTier.values()[this.getBaseTier(itemstack).ordinal()];
                    list.add(tier2.getBaseTier().getColor() + LangUtils.localize("tooltip.outputRate") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(tier2.getOutput()));
                }
                if (this.getMaxEnergy(itemstack) > 0.0) {
                    list.add(EnumColor.BRIGHT_GREEN + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack)));
                }
                list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
            }
            else {
                list.addAll(MekanismUtils.splitTooltip(type.getDescription(), itemstack));
            }
        }
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return BlockStateBasic.BasicBlockType.get(stack) == BlockStateBasic.BasicBlockType.BIN && ItemDataUtils.hasData(stack, "newCount");
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack stack) {
        if (BlockStateBasic.BasicBlockType.get(stack) != BlockStateBasic.BasicBlockType.BIN) {
            return ItemStack.field_190927_a;
        }
        if (!ItemDataUtils.hasData(stack, "newCount")) {
            return ItemStack.field_190927_a;
        }
        final int newCount = ItemDataUtils.getInt(stack, "newCount");
        ItemDataUtils.removeData(stack, "newCount");
        final ItemStack ret = stack.func_77946_l();
        ItemDataUtils.setInt(ret, "itemCount", newCount);
        return ret;
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        boolean place = true;
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(stack);
        if (type == BlockStateBasic.BasicBlockType.SECURITY_DESK && (world.func_189509_E(pos.func_177984_a()) || !world.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177984_a()))) {
            place = false;
        }
        if (place && super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state)) {
            if (type == BlockStateBasic.BasicBlockType.BIN && stack.func_77978_p() != null) {
                final TileEntityBin tileEntity = (TileEntityBin)world.func_175625_s(pos);
                final InventoryBin inv = new InventoryBin(stack);
                tileEntity.tier = BinTier.values()[this.getBaseTier(stack).ordinal()];
                if (!inv.getItemType().func_190926_b()) {
                    tileEntity.setItemType(inv.getItemType());
                }
                tileEntity.setItemCount(inv.getItemCount());
            }
            else if (type == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
                final TileEntityInductionCell tileEntity2 = (TileEntityInductionCell)world.func_175625_s(pos);
                tileEntity2.tier = InductionCellTier.values()[this.getBaseTier(stack).ordinal()];
                if (!world.field_72995_K) {
                    Mekanism.packetHandler.sendUpdatePacket(tileEntity2);
                }
            }
            else if (type == BlockStateBasic.BasicBlockType.INDUCTION_PROVIDER) {
                final TileEntityInductionProvider tileEntity3 = (TileEntityInductionProvider)world.func_175625_s(pos);
                tileEntity3.tier = InductionProviderTier.values()[this.getBaseTier(stack).ordinal()];
                if (!world.field_72995_K) {
                    Mekanism.packetHandler.sendUpdatePacket(tileEntity3);
                }
            }
            final TileEntity tileEntity4 = world.func_175625_s(pos);
            if (tileEntity4 instanceof IStrictEnergyStorage && !(tileEntity4 instanceof TileEntityMultiblock)) {
                ((IStrictEnergyStorage)tileEntity4).setEnergy(this.getEnergy(stack));
            }
        }
        return place;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack itemstack) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(itemstack);
        if (type != null) {
            String name = this.func_77658_a() + "." + type.name;
            if (type == BlockStateBasic.BasicBlockType.BIN || type == BlockStateBasic.BasicBlockType.INDUCTION_CELL || type == BlockStateBasic.BasicBlockType.INDUCTION_PROVIDER) {
                name += this.getBaseTier(itemstack).getSimpleName();
            }
            return name;
        }
        return "Invalid Basic Block";
    }
    
    public double getEnergy(final ItemStack itemStack) {
        if (BlockStateBasic.BasicBlockType.get(itemStack) == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
            return ItemDataUtils.getDouble(itemStack, "energyStored");
        }
        return 0.0;
    }
    
    public void setEnergy(final ItemStack itemStack, final double amount) {
        if (BlockStateBasic.BasicBlockType.get(itemStack) == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
            ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
        }
    }
    
    public double getMaxEnergy(final ItemStack itemStack) {
        if (BlockStateBasic.BasicBlockType.get(itemStack) == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
            return InductionCellTier.values()[this.getBaseTier(itemStack).ordinal()].getMaxEnergy();
        }
        return 0.0;
    }
    
    public double getMaxTransfer(final ItemStack itemStack) {
        return 0.0;
    }
    
    public boolean canReceive(final ItemStack itemStack) {
        return false;
    }
    
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        if (this.metaBlock == MekanismBlocks.BasicBlock && itemStack.func_77960_j() == 3) {
            return 16000;
        }
        return super.getItemBurnTime(itemStack);
    }
}
