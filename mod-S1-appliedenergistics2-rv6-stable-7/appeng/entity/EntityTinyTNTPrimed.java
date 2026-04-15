// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.item.ItemStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketMockExplosion;
import appeng.core.AppEng;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.Explosion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import appeng.api.AEApi;
import appeng.util.Platform;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.entity.item.EntityTNTPrimed;

public final class EntityTinyTNTPrimed extends EntityTNTPrimed implements IEntityAdditionalSpawnData
{
    private static final float SIZE = 0.5f;
    
    public EntityTinyTNTPrimed(final World w) {
        super(w);
        this.func_70105_a(0.5f, 0.5f);
    }
    
    public EntityTinyTNTPrimed(final World w, final double x, final double y, final double z, final EntityLivingBase igniter) {
        super(w, x, y, z, igniter);
        this.func_70105_a(0.5f, 0.5f);
    }
    
    public void func_70071_h_() {
        this.func_70072_I();
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70181_x -= 0.03999999910593033;
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.9800000190734863;
        this.field_70181_x *= 0.9800000190734863;
        this.field_70179_y *= 0.9800000190734863;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.699999988079071;
            this.field_70179_y *= 0.699999988079071;
            this.field_70181_x *= -0.5;
        }
        if (this.func_70090_H() && Platform.isServer()) {
            AEApi.instance().definitions().blocks().tinyTNT().maybeStack(1).ifPresent(tntStack -> {
                final EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, tntStack);
                item.field_70159_w = this.field_70159_w;
                item.field_70181_x = this.field_70181_x;
                item.field_70179_y = this.field_70179_y;
                item.field_70169_q = this.field_70169_q;
                item.field_70167_r = this.field_70167_r;
                item.field_70166_s = this.field_70166_s;
                this.field_70170_p.func_72838_d((Entity)item);
                this.func_70106_y();
                return;
            });
        }
        if (this.func_184536_l() <= 0) {
            this.func_70106_y();
            if (!this.field_70170_p.field_72995_K) {
                this.func_70515_d();
            }
        }
        else {
            this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
        this.func_184534_a(this.func_184536_l() - 1);
    }
    
    void func_70515_d() {
        this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 4.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 32.9f);
        if (this.func_70090_H()) {
            return;
        }
        final Explosion ex = new Explosion(this.field_70170_p, (Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.2f, false, false);
        final AxisAlignedBB area = new AxisAlignedBB(this.field_70165_t - 1.5, this.field_70163_u - 1.5, this.field_70161_v - 1.5, this.field_70165_t + 1.5, this.field_70163_u + 1.5, this.field_70161_v + 1.5);
        final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, area);
        ForgeEventFactory.onExplosionDetonate(this.field_70170_p, ex, (List)list, 0.4000000059604645);
        for (final Entity e : list) {
            e.func_70097_a(DamageSource.func_94539_a(ex), 6.0f);
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.TINY_TNT_BLOCK_DAMAGE)) {
            this.field_70163_u -= 0.25;
            for (int x = (int)(this.field_70165_t - 2.0); x <= this.field_70165_t + 2.0; ++x) {
                for (int y = (int)(this.field_70163_u - 2.0); y <= this.field_70163_u + 2.0; ++y) {
                    for (int z = (int)(this.field_70161_v - 2.0); z <= this.field_70161_v + 2.0; ++z) {
                        final BlockPos point = new BlockPos(x, y, z);
                        final IBlockState state = this.field_70170_p.func_180495_p(point);
                        final Block block = state.func_177230_c();
                        if (block != null && !block.isAir(state, (IBlockAccess)this.field_70170_p, point)) {
                            float strength = (float)(2.299999952316284 - ((x + 0.5f - this.field_70165_t) * (x + 0.5f - this.field_70165_t) + (y + 0.5f - this.field_70163_u) * (y + 0.5f - this.field_70163_u) + (z + 0.5f - this.field_70161_v) * (z + 0.5f - this.field_70161_v)));
                            final float resistance = block.getExplosionResistance(this.field_70170_p, point, (Entity)this, ex);
                            strength -= (resistance + 0.3f) * 0.11f;
                            if (strength > 0.01 && block.func_149688_o(state) != Material.field_151579_a) {
                                if (block.func_149659_a(ex)) {
                                    block.func_180653_a(this.field_70170_p, point, state, 1.0f, 0);
                                }
                                block.onBlockExploded(this.field_70170_p, point, ex);
                            }
                        }
                    }
                }
            }
        }
        AppEng.proxy.sendToAllNearExcept(null, this.field_70165_t, this.field_70163_u, this.field_70161_v, 64.0, this.field_70170_p, new PacketMockExplosion(this.field_70165_t, this.field_70163_u, this.field_70161_v));
    }
    
    public void writeSpawnData(final ByteBuf data) {
        data.writeByte(this.func_184536_l());
    }
    
    public void readSpawnData(final ByteBuf data) {
        this.func_184534_a((int)data.readByte());
    }
}
