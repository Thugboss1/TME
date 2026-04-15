// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.state.enums.PylonVariant;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.world.World;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.common.Botania;
import com.meteor.extrabotany.api.item.INatureOrb;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;

public class TilePedestal extends TileInventoryBase implements ITickable
{
    private int rot;
    private boolean isDirty;
    public int strikes;
    private int solar;
    public static final BlockPos[] PYLON_LOCATIONS;
    public static final BlockPos[] PYLON2_LOCATIONS;
    public static final BlockPos[] POOL_LOCATIONS;
    public static final BlockPos[] ROCK_LOCATIONS;
    
    public TilePedestal() {
        super(1, 1);
        this.strikes = 0;
        this.solar = 0;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.rot = nbttagcompound.func_74762_e("Rot");
        this.strikes = nbttagcompound.func_74762_e("strikes");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbttagcompound) {
        super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("Rot", this.rot);
        nbttagcompound.func_74768_a("strikes", this.strikes);
        return nbttagcompound;
    }
    
    public void func_73660_a() {
        if (this.isDirty) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
            this.isDirty = false;
        }
        if (this.rot == 360) {
            this.rot = 0;
        }
        if (!this.getItem().func_190926_b()) {
            ++this.rot;
        }
        if (this.getItem().func_77973_b() instanceof INatureOrb) {
            final INatureOrb o = (INatureOrb)this.getItem().func_77973_b();
            if (canInfuse2(this.field_145850_b, this.field_174879_c)) {
                if (!this.func_145831_w().field_72995_K) {
                    o.addXP(this.getItem(), 9);
                }
                Botania.proxy.sparkleFX((double)(this.field_174879_c.func_177958_n() + 0.5f), (double)(this.field_174879_c.func_177956_o() + 1.3f), (double)(this.field_174879_c.func_177952_p() + 0.5f), 0.1f, 1.0f, 0.1f, 4.0f, 10);
                for (final BlockPos pos : TilePedestal.POOL_LOCATIONS) {
                    final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)pos));
                    if (te != null && te instanceof TilePool) {
                        final TilePool pool = (TilePool)te;
                        if (!this.field_145850_b.field_72995_K && pool.getCurrentMana() >= 10) {
                            pool.recieveMana(-10);
                            o.addXP(this.getItem(), 2);
                        }
                    }
                }
            }
            else if (canInfuse(this.field_145850_b, this.field_174879_c)) {
                if (!this.func_145831_w().field_72995_K) {
                    o.addXP(this.getItem(), 4);
                }
                Botania.proxy.sparkleFX((double)(this.field_174879_c.func_177958_n() + 0.5f), (double)(this.field_174879_c.func_177956_o() + 1.3f), (double)(this.field_174879_c.func_177952_p() + 0.5f), 0.15f, 0.8f, 0.15f, 3.0f, 10);
            }
        }
        if (this.getItem().func_77973_b() == ModItems.nightmareFuel) {
            if (this.field_145850_b.func_72935_r()) {
                ++this.solar;
                if (this.solar >= 6000) {
                    this.setItem(new ItemStack(ModItems.spiritFuel));
                    this.markForUpdate();
                }
            }
        }
        else {
            this.solar = 0;
        }
        if (this.getStrikes() >= ConfigHandler.CRAFTING_STRIKES) {
            final ItemStack input = this.getItem();
            final Iterator<RecipePedestal> iterator = ExtraBotanyAPI.pedestalRecipes.iterator();
            if (iterator.hasNext()) {
                final RecipePedestal rp = iterator.next();
                final ItemStack output = RecipePedestal.getOutput(this.getItem());
                if (output.func_190926_b() || output.equals(input)) {
                    this.setStrikes(0);
                    return;
                }
                this.setStrikes(0);
                this.setItem(output);
                final EntityXPOrb orb = new EntityXPOrb(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 1);
                if (!this.field_145850_b.field_72995_K) {
                    this.field_145850_b.func_72838_d((Entity)orb);
                }
            }
        }
    }
    
    @Override
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    @Override
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }
    
    public static MultiblockSet makeMultiblockSet2() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos o : TilePedestal.PYLON2_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), ModBlocks.pylon.func_176203_a(1));
        }
        for (final BlockPos o : TilePedestal.POOL_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), ModBlocks.pool.func_176223_P());
        }
        for (final BlockPos o : TilePedestal.ROCK_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), ModBlocks.shimmerrock.func_176223_P());
        }
        mb.addComponent(new BlockPos(0, 0, 0).func_177984_a(), com.meteor.extrabotany.common.block.ModBlocks.pedestal.func_176223_P());
        return mb.makeSet();
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos o : TilePedestal.PYLON_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), ModBlocks.pylon.func_176203_a(1));
        }
        mb.addComponent(new BlockPos(0, 0, 0).func_177984_a(), com.meteor.extrabotany.common.block.ModBlocks.pedestal.func_176223_P());
        return mb.makeSet();
    }
    
    public static boolean canInfuse(final World world, final BlockPos pos) {
        for (final BlockPos o : TilePedestal.PYLON_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != ModBlocks.pylon || world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT) != PylonVariant.NATURA) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean canInfuse2(final World world, final BlockPos pos) {
        for (final BlockPos o : TilePedestal.PYLON2_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != ModBlocks.pylon || world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT) != PylonVariant.NATURA) {
                return false;
            }
        }
        for (final BlockPos o : TilePedestal.POOL_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != ModBlocks.pool) {
                return false;
            }
        }
        for (final BlockPos o : TilePedestal.ROCK_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != ModBlocks.shimmerrock) {
                return false;
            }
        }
        return true;
    }
    
    public void markForUpdate() {
        final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
        this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
    }
    
    public void setStrikes(final int strikes) {
        this.strikes = strikes;
        this.markForUpdate();
    }
    
    public int getStrikes() {
        return this.strikes;
    }
    
    public int getRotation() {
        return this.rot;
    }
    
    public ItemStack getItem() {
        return this.stacks.getStackInSlot(0);
    }
    
    public void setItem(final ItemStack item) {
        this.stacks.setStackInSlot(0, item);
        this.isDirty = true;
    }
    
    static {
        PYLON_LOCATIONS = new BlockPos[] { new BlockPos(2, 0, 2), new BlockPos(-2, 0, 2), new BlockPos(2, 0, -2), new BlockPos(-2, 0, -2) };
        PYLON2_LOCATIONS = new BlockPos[] { new BlockPos(3, 1, 3), new BlockPos(-3, 1, 3), new BlockPos(3, 1, -3), new BlockPos(-3, 1, -3), new BlockPos(2, 0, 2), new BlockPos(-2, 0, 2), new BlockPos(2, 0, -2), new BlockPos(-2, 0, -2) };
        POOL_LOCATIONS = new BlockPos[] { new BlockPos(3, 0, 3), new BlockPos(-3, 0, 3), new BlockPos(3, 0, -3), new BlockPos(-3, 0, -3) };
        ROCK_LOCATIONS = new BlockPos[] { new BlockPos(2, -1, 2), new BlockPos(2, -1, 1), new BlockPos(2, -1, 0), new BlockPos(2, -1, -1), new BlockPos(2, -1, -2), new BlockPos(1, -1, 2), new BlockPos(1, -1, -2), new BlockPos(0, -1, 2), new BlockPos(0, -1, -2), new BlockPos(-1, -1, 2), new BlockPos(-1, -1, -2), new BlockPos(-2, -1, 2), new BlockPos(-2, -1, 1), new BlockPos(-2, -1, 0), new BlockPos(-2, -1, -1), new BlockPos(-2, -1, -2) };
    }
}
