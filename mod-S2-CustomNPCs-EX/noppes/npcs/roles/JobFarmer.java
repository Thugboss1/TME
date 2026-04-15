// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.constants.AiMutex;
import noppes.npcs.controllers.data.BlockData;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockStem;
import net.minecraft.block.NpcBlockHelper;
import net.minecraft.block.BlockCrops;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.block.BlockChest;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import noppes.npcs.api.entity.data.role.IJobFarmer;
import noppes.npcs.controllers.MassBlockController;

public class JobFarmer extends JobInterface implements MassBlockController.IMassBlock, IJobFarmer
{
    public int chestMode;
    private List<BlockPos> trackedBlocks;
    private int ticks;
    private int walkTicks;
    private int blockTicks;
    private boolean waitingForBlocks;
    private BlockPos ripe;
    private BlockPos chest;
    private ItemStack holding;
    
    public JobFarmer(final EntityNPCInterface npc) {
        super(npc);
        this.chestMode = 1;
        this.trackedBlocks = new ArrayList<BlockPos>();
        this.ticks = 0;
        this.walkTicks = 0;
        this.blockTicks = 800;
        this.waitingForBlocks = false;
        this.ripe = null;
        this.chest = null;
        this.holding = ItemStack.field_190927_a;
        this.overrideMainHand = true;
    }
    
    @Override
    public IItemStack getMainhand() {
        final String name = this.npc.getJobData();
        final ItemStack item = this.stringToItem(name);
        if (item.func_190926_b()) {
            return this.npc.inventory.weapons.get(0);
        }
        return NpcAPI.Instance().getIItemStack(item);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a("JobChestMode", this.chestMode);
        if (!this.holding.func_190926_b()) {
            compound.func_74782_a("JobHolding", (NBTBase)this.holding.func_77955_b(new NBTTagCompound()));
        }
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.chestMode = compound.func_74762_e("JobChestMode");
        this.holding = new ItemStack(compound.func_74775_l("JobHolding"));
        this.blockTicks = 1100;
    }
    
    public void setHolding(final ItemStack item) {
        this.holding = item;
        this.npc.setJobData(this.itemToString(this.holding));
    }
    
    @Override
    public boolean aiShouldExecute() {
        if (!this.holding.func_190926_b()) {
            if (this.chestMode == 0) {
                this.setHolding(ItemStack.field_190927_a);
            }
            else if (this.chestMode == 1) {
                if (this.chest == null) {
                    this.dropItem(this.holding);
                    this.setHolding(ItemStack.field_190927_a);
                }
                else {
                    this.chest();
                }
            }
            else if (this.chestMode == 2) {
                this.dropItem(this.holding);
                this.setHolding(ItemStack.field_190927_a);
            }
            return false;
        }
        if (this.ripe != null) {
            this.pluck();
            return false;
        }
        if (!this.waitingForBlocks && this.blockTicks++ > 1200) {
            this.blockTicks = 0;
            this.waitingForBlocks = true;
            MassBlockController.Queue(this);
        }
        if (this.ticks++ < 100) {
            return false;
        }
        this.ticks = 0;
        return true;
    }
    
    private void dropItem(final ItemStack item) {
        final EntityItem entityitem = new EntityItem(this.npc.field_70170_p, this.npc.field_70165_t, this.npc.field_70163_u, this.npc.field_70161_v, item);
        entityitem.func_174869_p();
        this.npc.field_70170_p.func_72838_d((Entity)entityitem);
    }
    
    private void chest() {
        final BlockPos pos = this.chest;
        this.npc.func_70661_as().func_75492_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 1.0);
        this.npc.func_70671_ap().func_75650_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 10.0f, (float)this.npc.func_70646_bf());
        if (this.npc.nearPosition(pos) || this.walkTicks++ > 400) {
            if (this.walkTicks < 400) {
                this.npc.func_184609_a(EnumHand.MAIN_HAND);
            }
            this.npc.func_70661_as().func_75499_g();
            this.ticks = 100;
            this.walkTicks = 0;
            final IBlockState state = this.npc.field_70170_p.func_180495_p(pos);
            if (state.func_177230_c() instanceof BlockChest) {
                final TileEntityChest tile = (TileEntityChest)this.npc.field_70170_p.func_175625_s(pos);
                for (int i = 0; !this.holding.func_190926_b() && i < tile.func_70302_i_(); ++i) {
                    this.holding = this.mergeStack((IInventory)tile, i, this.holding);
                }
                for (int i = 0; !this.holding.func_190926_b() && i < tile.func_70302_i_(); ++i) {
                    final ItemStack item = tile.func_70301_a(i);
                    if (item.func_190926_b()) {
                        tile.func_70299_a(i, this.holding);
                        this.holding = ItemStack.field_190927_a;
                    }
                }
                if (!this.holding.func_190926_b()) {
                    this.dropItem(this.holding);
                    this.holding = ItemStack.field_190927_a;
                }
            }
            else {
                this.chest = null;
            }
            this.setHolding(this.holding);
        }
    }
    
    private ItemStack mergeStack(final IInventory inventory, final int slot, final ItemStack item) {
        final ItemStack item2 = inventory.func_70301_a(slot);
        if (!NoppesUtilPlayer.compareItems(item, item2, false, false)) {
            return item;
        }
        final int size = item2.func_77976_d() - item2.func_190916_E();
        if (size >= item.func_190916_E()) {
            item2.func_190920_e(item2.func_190916_E() + item.func_190916_E());
            return ItemStack.field_190927_a;
        }
        item2.func_190920_e(item2.func_77976_d());
        item.func_190920_e(item.func_190916_E() - size);
        if (item.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return item;
    }
    
    private void pluck() {
        BlockPos pos = this.ripe;
        this.npc.func_70661_as().func_75492_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 1.0);
        this.npc.func_70671_ap().func_75650_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 10.0f, (float)this.npc.func_70646_bf());
        if (this.npc.nearPosition(pos) || this.walkTicks++ > 400) {
            if (this.walkTicks > 400) {
                pos = NoppesUtilServer.GetClosePos(pos, this.npc.field_70170_p);
                this.npc.func_70634_a(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5);
            }
            this.ripe = null;
            this.npc.func_70661_as().func_75499_g();
            this.ticks = 90;
            this.walkTicks = 0;
            this.npc.func_184609_a(EnumHand.MAIN_HAND);
            IBlockState state = this.npc.field_70170_p.func_180495_p(pos);
            Block b = state.func_177230_c();
            if (b instanceof BlockCrops && ((BlockCrops)b).func_185525_y(state)) {
                final BlockCrops crop = (BlockCrops)b;
                this.npc.field_70170_p.func_175656_a(pos, crop.func_185528_e(0));
                this.holding = new ItemStack(NpcBlockHelper.getCrop((BlockCrops)b));
            }
            if (b instanceof BlockStem) {
                state = b.func_176221_a(state, (IBlockAccess)this.npc.field_70170_p, pos);
                final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockStem.field_176483_b);
                if (facing == EnumFacing.UP || facing == EnumFacing.DOWN) {
                    return;
                }
                pos = pos.func_177971_a(facing.func_176730_m());
                b = this.npc.field_70170_p.func_180495_p(pos).func_177230_c();
                this.npc.field_70170_p.func_175698_g(pos);
                if (b != Blocks.field_150350_a) {
                    this.holding = new ItemStack(b);
                }
            }
            this.setHolding(this.holding);
        }
    }
    
    @Override
    public boolean aiContinueExecute() {
        return false;
    }
    
    @Override
    public void aiUpdateTask() {
        final Iterator<BlockPos> ite = this.trackedBlocks.iterator();
        while (ite.hasNext() && this.ripe == null) {
            final BlockPos pos = ite.next();
            IBlockState state = this.npc.field_70170_p.func_180495_p(pos);
            final Block b = state.func_177230_c();
            if (b instanceof BlockCrops) {
                if (!((BlockCrops)b).func_185525_y(state)) {
                    continue;
                }
                this.ripe = pos;
            }
            else if (b instanceof BlockStem) {
                state = b.func_176221_a(state, (IBlockAccess)this.npc.field_70170_p, pos);
                final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockStem.field_176483_b);
                if (facing == EnumFacing.UP) {
                    continue;
                }
                this.ripe = pos;
            }
            else {
                ite.remove();
            }
        }
        this.npc.ais.returnToStart = (this.ripe == null);
        if (this.ripe != null) {
            this.npc.func_70661_as().func_75499_g();
            this.npc.func_70671_ap().func_75650_a((double)this.ripe.func_177958_n(), (double)this.ripe.func_177956_o(), (double)this.ripe.func_177952_p(), 10.0f, (float)this.npc.func_70646_bf());
        }
    }
    
    @Override
    public boolean isPlucking() {
        return this.ripe != null || !this.holding.func_190926_b();
    }
    
    @Override
    public EntityNPCInterface getNpc() {
        return this.npc;
    }
    
    @Override
    public int getRange() {
        return 16;
    }
    
    @Override
    public void processed(final List<BlockData> list) {
        final List<BlockPos> trackedBlocks = new ArrayList<BlockPos>();
        BlockPos chest = null;
        for (final BlockData data : list) {
            final Block b = data.state.func_177230_c();
            if (b instanceof BlockChest) {
                if (chest != null && this.npc.func_174818_b(chest) <= this.npc.func_174818_b(data.pos)) {
                    continue;
                }
                chest = data.pos;
            }
            else {
                if (!(b instanceof BlockCrops) && !(b instanceof BlockStem)) {
                    continue;
                }
                if (trackedBlocks.contains(data.pos)) {
                    continue;
                }
                trackedBlocks.add(data.pos);
            }
        }
        this.chest = chest;
        this.trackedBlocks = trackedBlocks;
        this.waitingForBlocks = false;
    }
    
    @Override
    public int getMutexBits() {
        return this.npc.func_70661_as().func_75500_f() ? 0 : AiMutex.LOOK;
    }
}
