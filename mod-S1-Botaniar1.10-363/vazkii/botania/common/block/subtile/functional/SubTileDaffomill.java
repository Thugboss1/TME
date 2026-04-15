// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketItemAge;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileDaffomill extends SubTileFunctional
{
    private static final String TAG_ORIENTATION = "orientation";
    private static final String TAG_WIND_TICKS = "windTicks";
    private int windTicks;
    private EnumFacing orientation;
    
    public SubTileDaffomill() {
        this.windTicks = 0;
        this.orientation = EnumFacing.NORTH;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_73012_v.nextInt(4) == 0) {
            Botania.proxy.wispFX(this.supertile.func_174877_v().func_177958_n() + Math.random(), this.supertile.func_174877_v().func_177956_o() + Math.random(), this.supertile.func_174877_v().func_177952_p() + Math.random(), 0.05f, 0.05f, 0.05f, 0.25f + (float)Math.random() * 0.15f, this.orientation.func_82601_c() * 0.1f, this.orientation.func_96559_d() * 0.1f, this.orientation.func_82599_e() * 0.1f);
        }
        if (this.windTicks == 0 && this.mana > 0) {
            this.windTicks = 20;
            --this.mana;
        }
        if (this.windTicks > 0 && this.redstoneSignal == 0) {
            final AxisAlignedBB axis = this.aabbForOrientation();
            if (axis != null) {
                final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, axis);
                final int slowdown = this.getSlowdownFactor();
                for (final EntityItem item : items) {
                    if (!item.field_70128_L && item.field_70292_b >= slowdown) {
                        final EntityItem entityItem = item;
                        entityItem.field_70159_w += this.orientation.func_82601_c() * 0.05;
                        final EntityItem entityItem2 = item;
                        entityItem2.field_70181_x += this.orientation.func_96559_d() * 0.05;
                        final EntityItem entityItem3 = item;
                        entityItem3.field_70179_y += this.orientation.func_82599_e() * 0.05;
                    }
                }
            }
            --this.windTicks;
        }
    }
    
    private AxisAlignedBB aabbForOrientation() {
        final int x = this.supertile.func_174877_v().func_177958_n();
        final int y = this.supertile.func_174877_v().func_177956_o();
        final int z = this.supertile.func_174877_v().func_177952_p();
        final int w = 2;
        final int h = 3;
        final int l = 16;
        AxisAlignedBB axis = null;
        switch (this.orientation) {
            case NORTH: {
                axis = new AxisAlignedBB((double)(x - w), (double)(y - h), (double)(z - l), (double)(x + w + 1), (double)(y + h), (double)z);
                break;
            }
            case SOUTH: {
                axis = new AxisAlignedBB((double)(x - w), (double)(y - h), (double)(z + 1), (double)(x + w + 1), (double)(y + h), (double)(z + l + 1));
                break;
            }
            case WEST: {
                axis = new AxisAlignedBB((double)(x - l), (double)(y - h), (double)(z - w), (double)x, (double)(y + h), (double)(z + w + 1));
                break;
            }
            case EAST: {
                axis = new AxisAlignedBB((double)(x + 1), (double)(y - h), (double)(z - w), (double)(x + l + 1), (double)(y + h), (double)(z + w + 1));
                break;
            }
        }
        return axis;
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
            if (!player.field_70170_p.field_72995_K) {
                this.orientation = this.orientation.func_176746_e();
                this.sync();
            }
            return true;
        }
        return super.onWanded(player, wand);
    }
    
    @Override
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        if (entity != null) {
            this.orientation = entity.func_174811_aO();
        }
        super.onBlockPlacedBy(world, pos, state, entity, stack);
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        AxisAlignedBB aabb = this.aabbForOrientation();
        aabb = new AxisAlignedBB(aabb.field_72340_a, (double)this.supertile.func_174877_v().func_177956_o(), aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f);
        return new RadiusDescriptor.Rectangle(this.toBlockPos(), aabb);
    }
    
    @Override
    public int getColor() {
        return 14203392;
    }
    
    @Override
    public int getMaxMana() {
        return 100;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.daffomill;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("orientation", this.orientation.func_176745_a() - 2);
        cmp.func_74768_a("windTicks", this.windTicks);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.orientation = EnumFacing.func_82600_a(cmp.func_74762_e("orientation") + 2);
        this.windTicks = cmp.func_74762_e("windTicks");
    }
    
    @SubscribeEvent
    public static void onItemTrack(final PlayerEvent.StartTracking evt) {
        if (evt.getTarget() instanceof EntityItem) {
            final int entityId = evt.getTarget().func_145782_y();
            final int age = ((EntityItem)evt.getTarget()).field_70292_b;
            PacketHandler.sendTo((EntityPlayerMP)evt.getEntityPlayer(), (IMessage)new PacketItemAge(entityId, age));
        }
    }
}
