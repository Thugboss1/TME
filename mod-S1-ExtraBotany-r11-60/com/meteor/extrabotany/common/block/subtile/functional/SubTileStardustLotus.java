// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.math.Vec3i;
import net.minecraft.init.Blocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import java.util.Iterator;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.Botania;
import net.minecraft.init.Items;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import com.meteor.extrabotany.common.item.equipment.tool.ItemBinder;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.meteor.extrabotany.api.subtile.SubTileFunctionalNature;

public class SubTileStardustLotus extends SubTileFunctionalNature
{
    private static final int RANGE = 1;
    private static final String TAG_MANA = "consumed";
    private static final String TAG_COST = "cost";
    private static final String TAG_X = "Posx";
    private static final String TAG_Y = "Posy";
    private static final String TAG_Z = "Posz";
    private static final String TAG_DIM = "dim";
    private static final String TAG_PAPER = "haspaper";
    private int dim;
    private int consumed;
    private int shouldCost;
    private int x;
    private int z;
    private int y;
    boolean hasPaper;
    private static final BlockPos[] QUARTZ_LOCATIONS;
    private static final BlockPos[] LAMP_LOCATIONS;
    private static final BlockPos[] PILLAR_LOCATIONS;
    
    public SubTileStardustLotus() {
        this.dim = 0;
        this.consumed = 0;
        this.shouldCost = 0;
        this.z = 0;
        this.y = -1;
        this.hasPaper = false;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("consumed", this.consumed);
        cmp.func_74768_a("cost", this.shouldCost);
        cmp.func_74768_a("Posx", this.x);
        cmp.func_74768_a("Posy", this.y);
        cmp.func_74768_a("Posz", this.z);
        cmp.func_74757_a("haspaper", this.hasPaper);
        cmp.func_74768_a("dim", this.dim);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.consumed = cmp.func_74762_e("consumed");
        this.shouldCost = cmp.func_74762_e("cost");
        this.x = cmp.func_74762_e("Posx");
        this.y = cmp.func_74762_e("Posy");
        this.z = cmp.func_74762_e("Posz");
        this.hasPaper = cmp.func_74767_n("haspaper");
        this.dim = cmp.func_74762_e("dim");
    }
    
    public boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_184586_b(hand).func_77973_b() instanceof ItemBinder) {
            final ItemBinder bind = (ItemBinder)player.func_184586_b(hand).func_77973_b();
            if (bind.getPosY(player.func_184586_b(hand)) == -1 || bind.getDim(player.func_184586_b(hand)) != player.field_71093_bK) {
                if (!world.field_72995_K) {
                    player.func_145747_a(new TextComponentTranslation("extrabotanymisc.bindingwrong", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_RED)));
                }
                return false;
            }
            this.x = bind.getPosX(player.func_184586_b(hand));
            this.y = bind.getPosY(player.func_184586_b(hand));
            this.z = bind.getPosZ(player.func_184586_b(hand));
            this.dim = bind.getDim(player.func_184586_b(hand));
        }
        return true;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        final int posx = this.supertile.func_174877_v().func_177958_n();
        final int posy = this.supertile.func_174877_v().func_177956_o();
        final int posz = this.supertile.func_174877_v().func_177952_p();
        if (!canTPExist(this.getWorld(), this.getPos()) || this.redstoneSignal > 0 || this.y == -1) {
            return;
        }
        this.shouldCost = (int)((ConfigHandler.BASECOST + Math.sqrt(Math.pow(this.x - posx, 2.0) + Math.pow(this.y - posy, 2.0) + Math.pow(this.z - posz, 2.0)) * ConfigHandler.PERCOST) * (this.isEnabled() ? 0.8f : 1.0f));
        if (!this.hasPaper) {
            for (final EntityItem item : this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)))) {
                if (item.func_92059_d().func_77973_b() == Items.field_151121_aF && item.func_92059_d().func_190916_E() > 0) {
                    item.func_92059_d().func_190918_g(1);
                    this.hasPaper = true;
                }
            }
        }
        if (this.hasPaper && this.consumed < this.shouldCost && this.mana > ConfigHandler.CONSUMESPEED) {
            this.mana -= ConfigHandler.CONSUMESPEED;
            this.consumed += ConfigHandler.CONSUMESPEED;
        }
        if (this.consumed > 0) {
            for (int imax = 360 * this.consumed / this.shouldCost, i = 0; i < imax; i += 15) {
                final float rad = i * 3.1415927f / 180.0f;
                final double x = posx + 0.5 - Math.cos(rad) * 2.0;
                final double y = posy + 0.2;
                final double z = posz + 0.5 - Math.sin(rad) * 2.0;
                Botania.proxy.sparkleFX(x, y, z, 1.0f, 0.1f, 1.0f, 1.0f, 10);
            }
        }
        if (this.consumed >= this.shouldCost) {
            Botania.proxy.sparkleFX((double)(posx + 0.5f), (double)(posy + 1.0f), (double)(posz + 0.5f), 1.0f, 0.1f, 1.0f, 5.0f, 10);
            for (final EntityLivingBase living : this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)))) {
                living.func_70107_b((double)this.x, (double)(this.y + 1.0f), (double)this.z);
                if (living instanceof EntityPlayer) {
                    ExtraBotanyAPI.unlockAdvancement((EntityPlayer)living, "stardustlotusTeleport");
                }
            }
        }
    }
    
    @Override
    public int getRate() {
        return 60;
    }
    
    @Override
    public boolean willConsume() {
        return true;
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos o : SubTileStardustLotus.QUARTZ_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150371_ca.func_176223_P());
        }
        for (final BlockPos o : SubTileStardustLotus.LAMP_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_180398_cJ.func_176223_P());
        }
        for (final BlockPos o : SubTileStardustLotus.PILLAR_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150368_y.func_176223_P());
        }
        return mb.makeSet();
    }
    
    public static boolean canTPExist(final World world, final BlockPos pos) {
        for (final BlockPos o : SubTileStardustLotus.QUARTZ_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_150371_ca) {
                return false;
            }
        }
        for (final BlockPos o : SubTileStardustLotus.LAMP_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_180398_cJ) {
                return false;
            }
        }
        for (final BlockPos o : SubTileStardustLotus.PILLAR_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)o)).func_177230_c() != Blocks.field_150368_y) {
                return false;
            }
        }
        return true;
    }
    
    public int getMaxMana() {
        return 100000;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.stardustlotus;
    }
    
    public int getColor() {
        return 8388736;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    static {
        QUARTZ_LOCATIONS = new BlockPos[] { new BlockPos(2, -1, 2), new BlockPos(2, -1, 1), new BlockPos(2, -1, 0), new BlockPos(2, -1, -1), new BlockPos(2, -1, -2), new BlockPos(1, -1, 2), new BlockPos(1, -1, -2), new BlockPos(0, -1, 2), new BlockPos(0, -1, -2), new BlockPos(-1, -1, 2), new BlockPos(-1, -1, -2), new BlockPos(-2, -1, 2), new BlockPos(-2, -1, 1), new BlockPos(-2, -1, 0), new BlockPos(-2, -1, -1), new BlockPos(-2, -1, -2) };
        LAMP_LOCATIONS = new BlockPos[] { new BlockPos(2, 2, 2), new BlockPos(-2, 2, 2), new BlockPos(2, 2, -2), new BlockPos(-2, 2, -2) };
        PILLAR_LOCATIONS = new BlockPos[] { new BlockPos(2, 1, 2), new BlockPos(-2, 1, 2), new BlockPos(2, 1, -2), new BlockPos(-2, 1, -2), new BlockPos(2, 0, 2), new BlockPos(-2, 0, 2), new BlockPos(2, 0, -2), new BlockPos(-2, 0, -2) };
    }
}
