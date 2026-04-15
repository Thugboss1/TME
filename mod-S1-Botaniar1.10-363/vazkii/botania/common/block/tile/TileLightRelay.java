// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import java.awt.Color;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.state.enums.LuminizerVariant;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.wand.IWandBindable;
import net.minecraft.util.ITickable;

public class TileLightRelay extends TileMod implements ITickable, IWandBindable
{
    private static final int MAX_DIST = 20;
    private static final String TAG_BIND_X = "bindX";
    private static final String TAG_BIND_Y = "bindY";
    private static final String TAG_BIND_Z = "bindZ";
    private BlockPos bindPos;
    private int ticksElapsed;
    
    public TileLightRelay() {
        this.bindPos = new BlockPos(0, -1, 0);
        this.ticksElapsed = 0;
    }
    
    public void mountEntity(final Entity e) {
        final BlockPos nextDest = this.getNextDestination();
        if (e.func_184218_aH() || this.field_145850_b.field_72995_K || nextDest == null || !this.isValidBinding()) {
            return;
        }
        final EntityPlayerMover mover = new EntityPlayerMover(this.field_145850_b, this.field_174879_c, nextDest);
        this.field_145850_b.func_72838_d((Entity)mover);
        e.func_184220_m((Entity)mover);
        if (!(e instanceof EntityItem)) {
            mover.func_184185_a(ModSounds.lightRelay, 0.2f, (float)Math.random() * 0.3f + 0.7f);
        }
        if (e instanceof EntityPlayerMP) {
            PlayerHelper.grantCriterion((EntityPlayerMP)e, new ResourceLocation("botania", "main/luminizer_ride"), "code_triggered");
        }
    }
    
    public void func_73660_a() {
        ++this.ticksElapsed;
        final BlockPos nextDest = this.getNextDestination();
        if (nextDest != null && nextDest.func_177956_o() > -1 && this.isValidBinding()) {
            if (this.field_145850_b.field_72995_K) {
                final Vector3 vec = this.getMovementVector();
                if (vec != null) {
                    final double dist = 0.1;
                    final int size = (int)(vec.mag() / dist);
                    final int count = 10;
                    final int start = this.ticksElapsed % size;
                    final Vector3 vecMag = vec.normalize().multiply(dist);
                    Vector3 vecTip = vecMag.multiply(start).add(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
                    final double radPer = 0.19634954084936207;
                    float mul = 0.5f;
                    final float mulPer = 0.4f;
                    final float maxMul = 2.0f;
                    for (int i = start; i < start + count; ++i) {
                        mul = Math.min(maxMul, mul + mulPer);
                        final double rad = radPer * (i + this.ticksElapsed * 0.4);
                        final Vector3 vecRot = vecMag.crossProduct(Vector3.ONE).multiply(mul).rotate(rad, vecMag).add(vecTip);
                        Botania.proxy.wispFX(vecRot.x, vecRot.y, vecRot.z, 0.4f, 0.4f, 1.0f, 0.1f, (float)(-vecMag.x), (float)(-vecMag.y), (float)(-vecMag.z), 1.0f);
                        vecTip = vecTip.add(vecMag);
                    }
                }
            }
            else {
                final BlockPos endpoint = this.getEndpoint();
                if (endpoint != null) {
                    final AxisAlignedBB aabb = ModBlocks.lightRelay.func_185496_a(this.field_145850_b.func_180495_p(this.field_174879_c), (IBlockAccess)this.field_145850_b, this.field_174879_c).func_186670_a(this.field_174879_c);
                    final float range = 0.5f;
                    final List<EntityEnderPearl> enderPearls = this.field_145850_b.func_72872_a((Class)EntityEnderPearl.class, aabb.func_186662_g((double)range));
                    for (final EntityEnderPearl pearl : enderPearls) {
                        pearl.func_70634_a(endpoint.func_177958_n() + pearl.field_70165_t - this.field_174879_c.func_177958_n(), endpoint.func_177956_o() + pearl.field_70163_u - this.field_174879_c.func_177956_o(), endpoint.func_177952_p() + pearl.field_70161_v - this.field_174879_c.func_177952_p());
                    }
                }
            }
        }
    }
    
    private boolean isValidBinding() {
        final BlockPos nextDest = this.getNextDestination();
        if (nextDest == null) {
            return false;
        }
        final Block block = this.field_145850_b.func_180495_p(nextDest).func_177230_c();
        return block == ModBlocks.lightRelay;
    }
    
    private BlockPos getEndpoint() {
        final List<TileLightRelay> pointsPassed = new ArrayList<TileLightRelay>();
        TileLightRelay relay = this;
        BlockPos lastCoords = null;
        final boolean run = true;
        while (run) {
            if (pointsPassed.contains(relay)) {
                return null;
            }
            pointsPassed.add(relay);
            final BlockPos coords = relay.getNextDestination();
            if (coords == null) {
                return lastCoords;
            }
            final TileEntity tile = this.field_145850_b.func_175625_s(coords);
            if (tile == null || !(tile instanceof TileLightRelay)) {
                return lastCoords;
            }
            relay = (TileLightRelay)tile;
            lastCoords = coords;
        }
        return null;
    }
    
    public Vector3 getMovementVector() {
        final BlockPos dest = this.getNextDestination();
        if (dest == null) {
            return null;
        }
        return new Vector3(dest.func_177958_n() - this.field_174879_c.func_177958_n(), dest.func_177956_o() - this.field_174879_c.func_177956_o(), dest.func_177952_p() - this.field_174879_c.func_177952_p());
    }
    
    public BlockPos getBinding() {
        return this.bindPos;
    }
    
    public BlockPos getNextDestination() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.TOGGLE && (boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) {
            return null;
        }
        if (state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.FORK) {
            BlockPos torchPos = null;
            for (int i = -2; i < 3; ++i) {
                final BlockPos testPos = this.field_174879_c.func_177982_a(0, i, 0);
                final IBlockState testState = this.field_145850_b.func_180495_p(testPos);
                if (testState.func_177230_c() == ModBlocks.animatedTorch) {
                    torchPos = testPos;
                    break;
                }
            }
            if (torchPos != null) {
                final TileAnimatedTorch torch = (TileAnimatedTorch)this.field_145850_b.func_175625_s(torchPos);
                final EnumFacing side = TileAnimatedTorch.SIDES[torch.side].func_176734_d();
                for (int j = 1; j < 20; ++j) {
                    final BlockPos testPos2 = this.field_174879_c.func_177967_a(side, j);
                    final IBlockState testState2 = this.field_145850_b.func_180495_p(testPos2);
                    if (testState2.func_177230_c() == ModBlocks.lightRelay) {
                        return testPos2;
                    }
                }
            }
        }
        return this.getBinding();
    }
    
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        if (player.field_70170_p.func_180495_p(pos).func_177230_c() != ModBlocks.lightRelay || pos.func_177951_i((Vec3i)this.func_174877_v()) > 400.0) {
            return false;
        }
        this.bindPos = pos;
        return true;
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.bindPos = new BlockPos(cmp.func_74762_e("bindX"), cmp.func_74762_e("bindY"), cmp.func_74762_e("bindZ"));
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("bindX", this.bindPos.func_177958_n());
        cmp.func_74768_a("bindY", this.bindPos.func_177956_o());
        cmp.func_74768_a("bindZ", this.bindPos.func_177952_p());
    }
    
    public static class EntityPlayerMover extends Entity
    {
        private static final String TAG_EXIT_X = "exitX";
        private static final String TAG_EXIT_Y = "exitY";
        private static final String TAG_EXIT_Z = "exitZ";
        private static final DataParameter<BlockPos> EXIT_POS;
        
        public EntityPlayerMover(final World world) {
            super(world);
        }
        
        public EntityPlayerMover(final World world, final BlockPos pos, final BlockPos exitPos) {
            this(world);
            this.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
            this.setExit(exitPos);
        }
        
        protected void func_70088_a() {
            this.func_70105_a(0.0f, 0.0f);
            this.field_70145_X = true;
            this.field_70180_af.func_187214_a((DataParameter)EntityPlayerMover.EXIT_POS, (Object)BlockPos.field_177992_a);
        }
        
        public void func_70071_h_() {
            super.func_70071_h_();
            if (this.func_184188_bt().isEmpty() && !this.field_70170_p.field_72995_K) {
                this.func_70106_y();
                return;
            }
            final boolean isItem = this.func_184187_bx() instanceof EntityItem;
            if (!isItem && this.field_70173_aa % 30 == 0) {
                this.func_184185_a(ModSounds.lightRelay, 0.05f, (float)Math.random() * 0.3f + 0.7f);
            }
            final BlockPos pos = new BlockPos((Entity)this);
            final BlockPos exitPos = this.getExitPos();
            if (pos.equals((Object)exitPos)) {
                final TileEntity tile = this.field_70170_p.func_175625_s(pos);
                if (tile != null && tile instanceof TileLightRelay) {
                    if (this.field_70170_p.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.DETECTOR) {
                        this.field_70170_p.func_180501_a(pos, this.field_70170_p.func_180495_p(pos).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
                        this.field_70170_p.func_175684_a(pos, tile.func_145838_q(), tile.func_145838_q().func_149738_a(this.field_70170_p));
                    }
                    final TileLightRelay relay = (TileLightRelay)tile;
                    final BlockPos bind = relay.getNextDestination();
                    if (bind != null && relay.isValidBinding()) {
                        this.setExit(bind);
                        return;
                    }
                }
                for (final Entity e : this.func_184188_bt()) {
                    e.func_184210_p();
                    if (e instanceof EntityPlayerMP) {
                        ((EntityPlayerMP)e).field_71135_a.func_147364_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, e.field_70177_z, e.field_70125_A);
                    }
                    else {
                        e.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                    }
                }
                this.func_70106_y();
            }
            else {
                final Vector3 thisVec = Vector3.fromEntity(this);
                final Vector3 motVec = thisVec.negate().add(exitPos.func_177958_n() + 0.5, exitPos.func_177956_o() + 0.5, exitPos.func_177952_p() + 0.5).normalize().multiply(0.5);
                for (int count = 4, i = 0; i < count; ++i) {
                    final Color color = Color.getHSBColor(this.field_70173_aa / 36.0f + 1.0f / count * i, 1.0f, 1.0f);
                    final double rad = 6.283185307179586 / count * i + this.field_70173_aa / 3.141592653589793;
                    final double cos = Math.cos(rad);
                    final double sin = Math.sin(rad);
                    final double s = 0.4;
                    Botania.proxy.sparkleFX(this.field_70165_t + cos * s, this.field_70163_u - 0.5, this.field_70161_v + sin * s, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.2f, 10);
                }
                this.field_70165_t += motVec.x;
                this.field_70163_u += motVec.y;
                this.field_70161_v += motVec.z;
            }
        }
        
        public boolean shouldRiderSit() {
            return false;
        }
        
        public boolean func_70097_a(@Nonnull final DamageSource source, final float damage) {
            return false;
        }
        
        protected void func_70037_a(@Nonnull final NBTTagCompound cmp) {
            this.setExit(new BlockPos(cmp.func_74762_e("exitX"), cmp.func_74762_e("exitY"), cmp.func_74762_e("exitZ")));
        }
        
        protected void func_70014_b(@Nonnull final NBTTagCompound cmp) {
            final BlockPos exit = this.getExitPos();
            cmp.func_74768_a("exitX", exit.func_177958_n());
            cmp.func_74768_a("exitY", exit.func_177956_o());
            cmp.func_74768_a("exitZ", exit.func_177952_p());
        }
        
        public BlockPos getExitPos() {
            return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntityPlayerMover.EXIT_POS);
        }
        
        public void setExit(final BlockPos pos) {
            this.field_70180_af.func_187227_b((DataParameter)EntityPlayerMover.EXIT_POS, (Object)pos);
        }
        
        static {
            EXIT_POS = EntityDataManager.func_187226_a((Class)EntityPlayerMover.class, DataSerializers.field_187200_j);
        }
    }
}
