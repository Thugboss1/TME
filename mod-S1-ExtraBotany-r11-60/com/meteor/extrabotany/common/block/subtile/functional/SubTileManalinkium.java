// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import net.minecraft.item.EnumDyeColor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.math.Vec3i;
import net.minecraft.init.Blocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import vazkii.botania.api.mana.IManaPool;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.item.equipment.tool.ItemBinder;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileManalinkium extends SubTileFunctional
{
    private static final int COST = 2000;
    private static final int RANGE = 1;
    private static final String TAG_X = "Posx";
    private static final String TAG_Y = "Posy";
    private static final String TAG_Z = "Posz";
    private static final String TAG_DIM = "dim";
    int x;
    int y;
    int z;
    int dim;
    private static final DummyPool fallbackPool;
    private static final BlockPos[] QUARTZ_LOCATIONS;
    private static final BlockPos[] LAMP_LOCATIONS;
    private static final BlockPos[] PILLAR_LOCATIONS;
    
    public SubTileManalinkium() {
        this.dim = 0;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("Posx", this.x);
        cmp.func_74768_a("Posy", this.y);
        cmp.func_74768_a("Posz", this.z);
        cmp.func_74768_a("dim", this.dim);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.x = cmp.func_74762_e("Posx");
        this.y = cmp.func_74762_e("Posy");
        this.z = cmp.func_74762_e("Posz");
        this.dim = cmp.func_74762_e("dim");
    }
    
    public boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_184586_b(hand).func_77973_b() instanceof ItemBinder) {
            final ItemBinder bind = (ItemBinder)player.func_184586_b(hand).func_77973_b();
            this.x = bind.getPosX(player.func_184586_b(hand));
            this.y = bind.getPosY(player.func_184586_b(hand));
            this.z = bind.getPosZ(player.func_184586_b(hand));
            this.dim = bind.getDim(player.func_184586_b(hand));
            ExtraBotanyAPI.unlockAdvancement(player, "manalinkiumUse");
        }
        return true;
    }
    
    public void onUpdate() {
        super.onUpdate();
        final int posx = this.supertile.func_174877_v().func_177958_n();
        final int posy = this.supertile.func_174877_v().func_177956_o();
        final int posz = this.supertile.func_174877_v().func_177952_p();
        if (!canTPExist(this.getWorld(), this.getPos()) || this.redstoneSignal > 0) {
            return;
        }
        final IManaPool pool = this.getManaPool(new BlockPos(this.x, this.y, this.z), this.dim);
        if (!(pool instanceof DummyPool) && pool != null && !this.supertile.func_145831_w().field_72995_K && this.mana >= ConfigHandler.SPEED && !pool.isFull()) {
            this.mana -= ConfigHandler.SPEED;
            pool.recieveMana(ConfigHandler.SPEED);
        }
    }
    
    public IManaPool getManaPool(final BlockPos pos, final int dim) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) {
            return (IManaPool)SubTileManalinkium.fallbackPool;
        }
        final BlockPos coords = pos;
        if (coords.func_177956_o() == -1) {
            return null;
        }
        World world = null;
        for (final World w : server.field_71305_c) {
            if (w.field_73011_w.getDimension() == dim) {
                world = w;
                break;
            }
        }
        if (world != null) {
            final TileEntity tile = world.func_175625_s(coords);
            if (tile != null && tile instanceof IManaPool) {
                return (IManaPool)tile;
            }
        }
        return null;
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos o : SubTileManalinkium.QUARTZ_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150371_ca.func_176223_P());
        }
        for (final BlockPos o : SubTileManalinkium.LAMP_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150368_y.func_176223_P());
        }
        for (final BlockPos o : SubTileManalinkium.PILLAR_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150343_Z.func_176223_P());
        }
        return mb.makeSet();
    }
    
    public static boolean canTPExist(final World world, final BlockPos pos) {
        for (final BlockPos o : SubTileManalinkium.QUARTZ_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_150371_ca) {
                return false;
            }
        }
        for (final BlockPos o : SubTileManalinkium.LAMP_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_150368_y) {
                return false;
            }
        }
        for (final BlockPos o : SubTileManalinkium.PILLAR_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_150343_Z) {
                return false;
            }
        }
        return true;
    }
    
    public int getMaxMana() {
        return 10000;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.manalinkium;
    }
    
    public int getColor() {
        return 65535;
    }
    
    static {
        fallbackPool = new DummyPool();
        QUARTZ_LOCATIONS = new BlockPos[] { new BlockPos(2, -1, 2), new BlockPos(2, -1, 1), new BlockPos(2, -1, 0), new BlockPos(2, -1, -1), new BlockPos(2, -1, -2), new BlockPos(1, -1, 2), new BlockPos(1, -1, -2), new BlockPos(0, -1, 2), new BlockPos(0, -1, -2), new BlockPos(-1, -1, 2), new BlockPos(-1, -1, -2), new BlockPos(-2, -1, 2), new BlockPos(-2, -1, 1), new BlockPos(-2, -1, 0), new BlockPos(-2, -1, -1), new BlockPos(-2, -1, -2) };
        LAMP_LOCATIONS = new BlockPos[] { new BlockPos(1, -1, 1), new BlockPos(-1, -1, 1), new BlockPos(1, -1, -1), new BlockPos(-1, -1, -1) };
        PILLAR_LOCATIONS = new BlockPos[] { new BlockPos(1, -1, 0), new BlockPos(0, -1, 1), new BlockPos(-1, -1, 0), new BlockPos(0, -1, -1) };
    }
    
    private static class DummyPool implements IManaPool
    {
        public boolean isFull() {
            return false;
        }
        
        public void recieveMana(final int mana) {
        }
        
        public boolean canRecieveManaFromBursts() {
            return false;
        }
        
        public int getCurrentMana() {
            return 0;
        }
        
        public boolean isOutputtingPower() {
            return false;
        }
        
        public EnumDyeColor getColor() {
            return EnumDyeColor.WHITE;
        }
        
        public void setColor(final EnumDyeColor color) {
        }
    }
}
