// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.tiles.essentia.TileAlembic;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Items;
import thaumcraft.common.tiles.essentia.TileSmelter;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.common.tiles.devices.TileBellows;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import net.minecraft.block.state.IBlockState;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.blocks.essentia.BlockSmelter;
import net.minecraft.tileentity.TileEntityFurnace;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.EnumFacing;
import com.zeitheron.thaumicadditions.inventory.container.ContainerAbstractSmelter;
import com.zeitheron.thaumicadditions.inventory.gui.GuiAbstractSmelter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import net.minecraft.inventory.ISidedInventory;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public abstract class TileAbstractSmelter extends TileSyncableTickable implements ISidedInventory
{
    private static final int[] slots_bottom;
    private static final int[] slots_top;
    private static final int[] slots_sides;
    public InventoryDummy inv;
    public AspectList aspects;
    public int vis;
    public int smeltTime;
    boolean speedBoost;
    public int furnaceBurnTime;
    public int currentItemBurnTime;
    public int furnaceCookTime;
    int count;
    int bellows;
    
    public TileAbstractSmelter() {
        this.inv = new InventoryDummy(2);
        this.aspects = new AspectList();
        this.smeltTime = 100;
        this.speedBoost = false;
        this.count = 0;
        this.bellows = -1;
    }
    
    public abstract float getEfficiency();
    
    public abstract int getSpeed();
    
    public abstract int getCapacity();
    
    public void readNBT(final NBTTagCompound nbt) {
        this.speedBoost = nbt.func_74767_n("speedBoost");
        this.furnaceCookTime = nbt.func_74765_d("CookTime");
        this.aspects.readFromNBT(nbt);
        this.vis = this.aspects.visSize();
        this.furnaceBurnTime = nbt.func_74765_d("BurnTime");
        this.currentItemBurnTime = nbt.func_74765_d("CurrentBurnTime");
        this.inv.readFromNBT(nbt.func_74775_l("Items"));
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74777_a("BurnTime", (short)this.furnaceBurnTime);
        nbt.func_74777_a("CurrentBurnTime", (short)this.currentItemBurnTime);
        nbt.func_74757_a("speedBoost", this.speedBoost);
        nbt.func_74777_a("CookTime", (short)this.furnaceCookTime);
        this.aspects.writeToNBT(nbt);
        nbt.func_74782_a("Items", (NBTBase)this.inv.writeToNBT(new NBTTagCompound()));
    }
    
    public boolean hasGui() {
        return true;
    }
    
    public Object getClientGuiElement(final EntityPlayer player) {
        return new GuiAbstractSmelter(player.field_71071_by, this);
    }
    
    public Object getServerGuiElement(final EntityPlayer player) {
        return new ContainerAbstractSmelter(player.field_71071_by, this);
    }
    
    public void tick() {
        final boolean flag = this.furnaceBurnTime > 0;
        boolean flag2 = false;
        ++this.count;
        if (this.furnaceBurnTime > 0) {
            --this.furnaceBurnTime;
        }
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            if (this.bellows < 0) {
                this.checkNeighbours();
            }
            int speed = this.getSpeed();
            if (this.speedBoost) {
                speed *= (int)0.8;
            }
            if (this.count % (speed / 2) == 0 && this.aspects.size() > 0) {
                for (final Aspect aspect : this.aspects.getAspects()) {
                    if (this.aspects.getAmount(aspect) > 0 && processAlembics(this.func_145831_w(), this.func_174877_v(), aspect)) {
                        this.takeFromContainer(aspect, 1);
                        break;
                    }
                }
                for (final EnumFacing face : EnumFacing.field_176754_o) {
                    final IBlockState aux = this.field_145850_b.func_180495_p(this.func_174877_v().func_177972_a(face));
                    if (aux.func_177230_c() == BlocksTC.smelterAux) {
                        if (BlockStateUtils.getFacing(aux) == face.func_176734_d()) {
                            for (final Aspect aspect2 : this.aspects.getAspects()) {
                                if (this.aspects.getAmount(aspect2) > 0 && processAlembics(this.func_145831_w(), this.func_174877_v().func_177972_a(face), aspect2)) {
                                    this.takeFromContainer(aspect2, 1);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (this.furnaceBurnTime == 0) {
                if (this.canSmelt()) {
                    final int func_145952_a = TileEntityFurnace.func_145952_a(this.func_70301_a(1));
                    this.furnaceBurnTime = func_145952_a;
                    this.currentItemBurnTime = func_145952_a;
                    if (this.furnaceBurnTime > 0) {
                        BlockSmelter.setFurnaceState(this.field_145850_b, this.func_174877_v(), true);
                        flag2 = true;
                        this.speedBoost = false;
                        if (this.func_70301_a(1) != null) {
                            if (this.func_70301_a(1).func_77969_a(new ItemStack(ItemsTC.alumentum))) {
                                this.speedBoost = true;
                            }
                            final ItemStack b4 = this.func_70301_a(1).func_77946_l();
                            this.func_70301_a(1).func_190918_g(1);
                            if (this.func_70301_a(1).func_190916_E() == 0) {
                                this.func_70299_a(1, b4.func_77973_b().getContainerItem(b4));
                            }
                        }
                    }
                    else {
                        BlockSmelter.setFurnaceState(this.field_145850_b, this.func_174877_v(), false);
                    }
                }
                else {
                    BlockSmelter.setFurnaceState(this.field_145850_b, this.func_174877_v(), false);
                }
            }
            if (BlockStateUtils.isEnabled(this.func_145832_p()) && this.canSmelt()) {
                ++this.furnaceCookTime;
                if (this.furnaceCookTime >= this.smeltTime) {
                    this.furnaceCookTime = 0;
                    this.smeltItem();
                    flag2 = true;
                }
            }
            else {
                this.furnaceCookTime = 0;
            }
            if (flag != this.furnaceBurnTime > 0) {
                flag2 = true;
            }
        }
        if (flag2) {
            this.func_70296_d();
        }
    }
    
    private boolean canSmelt() {
        if (this.func_70301_a(0).func_190926_b()) {
            return false;
        }
        final AspectList al = ThaumcraftCraftingManager.getObjectTags(this.func_70301_a(0));
        if (al == null || al.size() == 0) {
            return false;
        }
        final int vs = al.visSize();
        if (vs > this.getCapacity() - this.vis) {
            return false;
        }
        this.smeltTime = (int)(vs * 2 * (1.0f - 0.125f * this.bellows));
        return true;
    }
    
    public void checkNeighbours() {
        EnumFacing[] faces = EnumFacing.field_176754_o;
        try {
            if (BlockStateUtils.getFacing(this.func_145832_p()) == EnumFacing.NORTH) {
                faces = new EnumFacing[] { EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST };
            }
            if (BlockStateUtils.getFacing(this.func_145832_p()) == EnumFacing.SOUTH) {
                faces = new EnumFacing[] { EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.WEST };
            }
            if (BlockStateUtils.getFacing(this.func_145832_p()) == EnumFacing.EAST) {
                faces = new EnumFacing[] { EnumFacing.SOUTH, EnumFacing.NORTH, EnumFacing.WEST };
            }
            if (BlockStateUtils.getFacing(this.func_145832_p()) == EnumFacing.WEST) {
                faces = new EnumFacing[] { EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.NORTH };
            }
        }
        catch (final Exception ex) {}
        this.bellows = TileBellows.getBellows(this.field_145850_b, this.field_174879_c, faces);
    }
    
    public void smeltItem() {
        if (this.canSmelt()) {
            int flux = 0;
            final AspectList al = ThaumcraftCraftingManager.getObjectTags(this.func_70301_a(0));
            for (final Aspect a : al.getAspects()) {
                if (this.getEfficiency() < 1.0f) {
                    for (int qq = al.getAmount(a), q = 0; q < qq; ++q) {
                        if (this.field_145850_b.field_73012_v.nextFloat() > ((a == Aspect.FLUX) ? (this.getEfficiency() * 0.66f) : this.getEfficiency())) {
                            al.reduce(a, 1);
                            ++flux;
                        }
                    }
                }
                else if (this.getEfficiency() > 1.0f) {
                    for (int qq = al.getAmount(a), q = 0; q < qq; ++q) {
                        if (this.field_145850_b.field_73012_v.nextFloat() + 1.0f < ((a == Aspect.FLUX) ? (this.getEfficiency() * 0.66f) : this.getEfficiency())) {
                            al.add(a, 1);
                        }
                    }
                }
                this.aspects.add(a, al.getAmount(a));
            }
            if (flux > 0) {
                int pp = 0;
                int c = 0;
            Label_0244:
                while (c < flux) {
                    while (true) {
                        for (final EnumFacing face : EnumFacing.field_176754_o) {
                            final IBlockState vent = this.field_145850_b.func_180495_p(this.func_174877_v().func_177972_a(face));
                            if (vent.func_177230_c() == BlocksTC.smelterVent && BlockStateUtils.getFacing(vent) == face.func_176734_d() && this.field_145850_b.field_73012_v.nextFloat() < 0.333) {
                                this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, face.func_176734_d().ordinal());
                                ++c;
                                continue Label_0244;
                            }
                        }
                        ++pp;
                        continue;
                    }
                }
                AuraHelper.polluteAura(this.func_145831_w(), this.func_174877_v(), (float)pp, true);
            }
            this.vis = this.aspects.visSize();
            this.func_70301_a(0).func_190918_g(1);
            if (this.func_70301_a(0).func_190916_E() <= 0) {
                this.func_70299_a(0, ItemStack.field_190927_a);
            }
        }
    }
    
    public static boolean isItemFuel(final ItemStack par0ItemStack) {
        return TileEntityFurnace.func_145952_a(par0ItemStack) > 0;
    }
    
    public boolean func_94041_b(final int par1, final ItemStack stack2) {
        final AspectList al;
        return (par1 == 0 && (al = ThaumcraftCraftingManager.getObjectTags(stack2)) != null && al.size() > 0) || (par1 == 1 && TileSmelter.isItemFuel(stack2));
    }
    
    public int[] func_180463_a(final EnumFacing par1) {
        return (par1 == EnumFacing.DOWN) ? TileAbstractSmelter.slots_bottom : ((par1 == EnumFacing.UP) ? TileAbstractSmelter.slots_top : TileAbstractSmelter.slots_sides);
    }
    
    public boolean func_180462_a(final int par1, final ItemStack stack2, final EnumFacing par3) {
        return par3 != EnumFacing.UP && this.func_94041_b(par1, stack2);
    }
    
    public boolean func_180461_b(final int par1, final ItemStack stack2, final EnumFacing par3) {
        return par3 != EnumFacing.UP || par1 != 1 || stack2.func_77973_b() == Items.field_151133_ar;
    }
    
    public boolean takeFromContainer(final Aspect tag, final int amount) {
        if (this.aspects != null && this.aspects.getAmount(tag) >= amount) {
            this.aspects.remove(tag, amount);
            this.vis = this.aspects.visSize();
            this.sendChangesToNearby();
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public float getCookProgressScaled(final int par1) {
        if (this.smeltTime <= 0) {
            this.smeltTime = 1;
        }
        return this.furnaceCookTime * par1 / (float)this.smeltTime;
    }
    
    @SideOnly(Side.CLIENT)
    public float getVisScaled(final int par1) {
        if (this.getCapacity() == 0) {
            return 0.0f;
        }
        return this.vis * par1 / (float)this.getCapacity();
    }
    
    @SideOnly(Side.CLIENT)
    public float getBurnTimeRemainingScaled(final int par1) {
        if (this.currentItemBurnTime == 0) {
            this.currentItemBurnTime = 200;
        }
        return this.furnaceBurnTime * par1 / (float)this.currentItemBurnTime;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        if (this.field_145850_b != null) {
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c);
        }
    }
    
    public boolean func_145842_c(final int i, final int j) {
        if (i == 1) {
            if (this.field_145850_b.field_72995_K) {
                final EnumFacing d = EnumFacing.field_82609_l[j];
                this.field_145850_b.func_184134_a(this.func_174877_v().func_177958_n() + 0.5 + d.func_176734_d().func_82601_c(), this.func_174877_v().func_177956_o() + 0.5, this.func_174877_v().func_177952_p() + 0.5 + d.func_176734_d().func_82599_e(), SoundEvents.field_187659_cY, SoundCategory.BLOCKS, 0.25f, 2.6f + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.8f, true);
                for (int a = 0; a < 4; ++a) {
                    final float fx = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final float fz = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final float fy = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final float fx2 = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final float fz2 = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final float fy2 = 0.1f - this.field_145850_b.field_73012_v.nextFloat() * 0.2f;
                    final int color = 11184810;
                    FXDispatcher.INSTANCE.drawVentParticles((double)(this.func_174877_v().func_177958_n() + 0.5f + fx + d.func_176734_d().func_82601_c()), (double)(this.func_174877_v().func_177956_o() + 0.5f + fy), (double)(this.func_174877_v().func_177952_p() + 0.5f + fz + d.func_176734_d().func_82599_e()), (double)(d.func_176734_d().func_82601_c() / 4.0f + fx2), (double)(d.func_176734_d().func_96559_d() / 4.0f + fy2), (double)(d.func_176734_d().func_82599_e() / 4.0f + fz2), color);
                }
            }
            return true;
        }
        return super.func_145842_c(i, j);
    }
    
    public static boolean processAlembics(final World world, final BlockPos pos, final Aspect aspect) {
        TileEntity te;
        for (int deep = 1; (te = world.func_175625_s(pos.func_177981_b(deep))) != null && te instanceof TileAlembic; ++deep) {
            final TileAlembic alembic = (TileAlembic)te;
            if (alembic.amount > 0 && alembic.aspect == aspect && alembic.addToContainer(aspect, 1) == 0) {
                return true;
            }
        }
        for (int deep = 1; (te = world.func_175625_s(pos.func_177981_b(deep))) != null && te instanceof TileAlembic; ++deep) {
            final TileAlembic alembic = (TileAlembic)te;
            if ((alembic.aspectFilter == null || alembic.aspectFilter == aspect) && alembic.addToContainer(aspect, 1) == 0) {
                return true;
            }
        }
        return false;
    }
    
    public int func_70302_i_() {
        return this.inv.func_70302_i_();
    }
    
    public boolean func_191420_l() {
        return this.inv.func_191420_l();
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.inv.func_70301_a(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return this.inv.func_70298_a(index, count);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.inv.func_70304_b(index);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inv.func_70299_a(index, stack);
    }
    
    public int func_70297_j_() {
        return this.inv.func_70297_j_();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.inv.isUsableByPlayer(player, this.field_174879_c);
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
        this.inv.func_174888_l();
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    static {
        slots_bottom = new int[] { 1 };
        slots_top = new int[0];
        slots_sides = new int[] { 0 };
    }
}
