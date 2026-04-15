// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.item.EntityItemFrame;
import java.util.Collection;
import net.minecraft.tileentity.TileEntityChest;
import java.util.ArrayList;
import vazkii.botania.api.mana.IManaItem;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraftforge.items.ItemHandlerHelper;
import vazkii.botania.common.core.helper.InventoryHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileHopperhock extends SubTileFunctional
{
    private static final String TAG_FILTER_TYPE = "filterType";
    private static final int RANGE_MANA = 10;
    private static final int RANGE = 6;
    private static final int RANGE_MANA_MINI = 2;
    private static final int RANGE_MINI = 1;
    private int filterType;
    
    public SubTileHopperhock() {
        this.filterType = 0;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0) {
            return;
        }
        boolean pulledAny = false;
        final int range = this.getRange();
        final BlockPos pos = this.supertile.func_174877_v();
        final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range + 1, range + 1, range + 1)));
        final int slowdown = this.getSlowdownFactor();
        for (final EntityItem item : items) {
            if (item.field_70292_b >= 60 + slowdown && (item.field_70292_b < 105 || item.field_70292_b >= 110) && !item.field_70128_L) {
                if (item.func_92059_d().func_190926_b()) {
                    continue;
                }
                final ItemStack stack = item.func_92059_d();
                IItemHandler invToPutItemIn = null;
                boolean priorityInv = false;
                int amountToPutIn = 0;
                for (final EnumFacing dir : EnumFacing.field_82609_l) {
                    final BlockPos pos_ = pos.func_177972_a(dir);
                    final InvWithLocation inv = InventoryHelper.getInventoryWithLocation(this.supertile.func_145831_w(), pos_, dir.func_176734_d());
                    if (inv != null) {
                        final List<ItemStack> filter = this.getFilterForInventory(pos_, true);
                        boolean canAccept = this.canAcceptItem(stack, filter, this.filterType);
                        final ItemStack simulate = ItemHandlerHelper.insertItem(inv.handler, stack, true);
                        final int availablePut = stack.func_190916_E() - simulate.func_190916_E();
                        canAccept &= (availablePut > 0);
                        if (canAccept) {
                            final boolean priority = !filter.isEmpty();
                            if (!priorityInv || priority) {
                                invToPutItemIn = inv.handler;
                                priorityInv = priority;
                                amountToPutIn = availablePut;
                            }
                        }
                    }
                }
                if (invToPutItemIn == null || item.field_70128_L) {
                    continue;
                }
                SubTileSpectranthemum.spawnExplosionParticles((Entity)item, 3);
                ItemHandlerHelper.insertItem(invToPutItemIn, stack.func_77979_a(amountToPutIn), false);
                item.func_92058_a(stack);
                pulledAny = true;
            }
        }
        if (pulledAny && this.mana > 0) {
            --this.mana;
        }
    }
    
    public boolean canAcceptItem(final ItemStack stack, final List<ItemStack> filter, final int filterType) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (filter.isEmpty()) {
            return true;
        }
        switch (filterType) {
            case 0: {
                boolean anyFilter = false;
                for (final ItemStack filterEntry : filter) {
                    if (filterEntry == null) {
                        continue;
                    }
                    anyFilter = true;
                    final boolean itemEqual = stack.func_77973_b() == filterEntry.func_77973_b();
                    final boolean damageEqual = stack.func_77952_i() == filterEntry.func_77952_i();
                    final boolean nbtEqual = ItemStack.func_77970_a(filterEntry, stack);
                    if (itemEqual && damageEqual && nbtEqual) {
                        return true;
                    }
                    if (!stack.func_77981_g() && stack.func_77984_f() && stack.func_77976_d() == 1 && itemEqual && nbtEqual) {
                        return true;
                    }
                    if (stack.func_77973_b() instanceof IManaItem && itemEqual) {
                        return true;
                    }
                }
                return !anyFilter;
            }
            case 1: {
                return !this.canAcceptItem(stack, filter, 0);
            }
            default: {
                return true;
            }
        }
    }
    
    public List<ItemStack> getFilterForInventory(final BlockPos pos, final boolean recursiveForDoubleChests) {
        final List<ItemStack> filter = new ArrayList<ItemStack>();
        if (recursiveForDoubleChests) {
            final TileEntity tileEntity = this.supertile.func_145831_w().func_175625_s(pos);
            final Block chest = this.supertile.func_145831_w().func_180495_p(pos).func_177230_c();
            if (tileEntity instanceof TileEntityChest) {
                for (final EnumFacing dir : EnumFacing.field_176754_o) {
                    if (this.supertile.func_145831_w().func_180495_p(pos.func_177972_a(dir)).func_177230_c() == chest) {
                        filter.addAll(this.getFilterForInventory(pos.func_177972_a(dir), false));
                        break;
                    }
                }
            }
        }
        for (final EnumFacing dir2 : EnumFacing.field_176754_o) {
            final AxisAlignedBB aabb = new AxisAlignedBB(pos.func_177972_a(dir2), pos.func_177972_a(dir2).func_177982_a(1, 1, 1));
            final List<EntityItemFrame> frames = this.supertile.func_145831_w().func_72872_a((Class)EntityItemFrame.class, aabb);
            for (final EntityItemFrame frame : frames) {
                if (frame.field_174860_b == dir2) {
                    filter.add(frame.func_82335_i());
                }
            }
        }
        return filter;
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public boolean onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return false;
        }
        if (player.func_70093_af()) {
            this.filterType = ((this.filterType == 2) ? 0 : (this.filterType + 1));
            this.sync();
            return true;
        }
        return super.onWanded(player, wand);
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), this.getRange());
    }
    
    public int getRange() {
        return (this.mana > 0) ? 10 : 6;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("filterType", this.filterType);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.filterType = cmp.func_74762_e("filterType");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        super.renderHUD(mc, res);
        final int color = this.getColor();
        final String filter = I18n.func_135052_a("botaniamisc.filter" + this.filterType, new Object[0]);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final int x = res.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(filter) / 2;
        final int y = res.func_78328_b() / 2 + 30;
        mc.field_71466_p.func_175063_a(filter, (float)x, (float)y, color);
        GlStateManager.func_179084_k();
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.hopperhock;
    }
    
    @Override
    public int getMaxMana() {
        return 20;
    }
    
    @Override
    public int getColor() {
        return 4144959;
    }
    
    public static class Mini extends SubTileHopperhock
    {
        @Override
        public int getRange() {
            return (this.mana > 0) ? 2 : 1;
        }
    }
}
