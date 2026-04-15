// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.common.block.tile.mana.TilePump;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.awt.Color;
import vazkii.botania.common.Botania;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.item.EntityMinecart;

public class EntityPoolMinecart extends EntityMinecart
{
    private static final int TRANSFER_RATE = 10000;
    private static final String TAG_MANA = "mana";
    private static final DataParameter<Integer> MANA;
    
    public EntityPoolMinecart(final World world) {
        super(world);
    }
    
    public EntityPoolMinecart(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityPoolMinecart.MANA, (Object)0);
    }
    
    @Nonnull
    public IBlockState func_174897_t() {
        return ModBlocks.pool.func_176223_P();
    }
    
    @Nonnull
    public ItemStack getCartItem() {
        return new ItemStack(ModItems.poolMinecart);
    }
    
    @Nonnull
    public EntityMinecart.Type func_184264_v() {
        return EntityMinecart.Type.RIDEABLE;
    }
    
    public boolean canBeRidden() {
        return false;
    }
    
    protected void func_94101_h() {
        final float f = 0.98f;
        this.field_70159_w *= f;
        this.field_70181_x *= 0.0;
        this.field_70179_y *= f;
    }
    
    @Nonnull
    public ItemStack getPickedResult(final RayTraceResult target) {
        return new ItemStack(ModItems.poolMinecart);
    }
    
    public void func_94095_a(final DamageSource source) {
        super.func_94095_a(source);
        this.func_145778_a(Item.func_150898_a(ModBlocks.pool), 1, 0.0f);
    }
    
    public int func_94085_r() {
        return 8;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            final double particleChance = 1.0 - this.getMana() / 1000000.0 * 0.1;
            final Color color = TilePool.PARTICLE_COLOR;
            final double x = MathHelper.func_76128_c(this.field_70165_t);
            final double y = MathHelper.func_76128_c(this.field_70163_u);
            final double z = MathHelper.func_76128_c(this.field_70161_v);
            if (Math.random() > particleChance) {
                Botania.proxy.wispFX(x + 0.3 + Math.random() * 0.5, y + 0.85 + Math.random() * 0.25, z + Math.random(), (float)color.getRed(), color.getGreen() / 255.0f, color.getBlue() / 255.0f, (float)Math.random() / 3.0f, (float)(-Math.random()) / 25.0f, 2.0f);
            }
        }
    }
    
    public void moveMinecartOnRail(final BlockPos pos) {
        super.moveMinecartOnRail(pos);
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final BlockPos posP = pos.func_177972_a(dir);
            final Block block = this.field_70170_p.func_180495_p(posP).func_177230_c();
            if (block == ModBlocks.pump) {
                final BlockPos posP_ = posP.func_177972_a(dir);
                final TileEntity tile = this.field_70170_p.func_175625_s(posP_);
                final TileEntity tile_ = this.field_70170_p.func_175625_s(posP);
                final TilePump pump = (TilePump)tile_;
                if (tile != null && tile instanceof IManaPool) {
                    final IManaPool pool = (IManaPool)tile;
                    final EnumFacing pumpDir = (EnumFacing)this.field_70170_p.func_180495_p(posP).func_177229_b((IProperty)BotaniaStateProps.CARDINALS);
                    boolean did = false;
                    boolean can = false;
                    if (pumpDir == dir) {
                        can = true;
                        if (!pump.hasRedstone) {
                            final int cartMana = this.getMana();
                            final int poolMana = pool.getCurrentMana();
                            final int transfer = Math.min(10000, poolMana);
                            final int actualTransfer = Math.min(1000000 - cartMana, transfer);
                            if (actualTransfer > 0) {
                                pool.recieveMana(-transfer);
                                this.setMana(cartMana + actualTransfer);
                                did = true;
                            }
                        }
                    }
                    else if (pumpDir == dir.func_176734_d()) {
                        can = true;
                        if (!pump.hasRedstone && !pool.isFull()) {
                            final int cartMana = this.getMana();
                            final int transfer2 = Math.min(10000, cartMana);
                            if (transfer2 > 0) {
                                pool.recieveMana(transfer2);
                                this.setMana(cartMana - transfer2);
                                did = true;
                            }
                        }
                    }
                    if (did) {
                        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_70170_p, posP_);
                        pump.hasCart = true;
                        if (!pump.active) {
                            pump.setActive(true);
                        }
                    }
                    if (can) {
                        pump.hasCartOnTop = true;
                        pump.comparator = (int)(this.getMana() / 1000000.0 * 15.0);
                    }
                }
            }
        }
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("mana", this.getMana());
    }
    
    protected void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setMana(cmp.func_74762_e("mana"));
    }
    
    public int getComparatorLevel() {
        return TilePool.calculateComparatorLevel(this.getMana(), 1000000);
    }
    
    public int getMana() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityPoolMinecart.MANA);
    }
    
    public void setMana(final int mana) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPoolMinecart.MANA, (Object)mana);
    }
    
    static {
        MANA = EntityDataManager.func_187226_a((Class)EntityPoolMinecart.class, DataSerializers.field_187192_b);
    }
}
