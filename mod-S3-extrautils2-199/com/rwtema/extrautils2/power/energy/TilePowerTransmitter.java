// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.particles.PacketParticleSplineCurve;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import java.util.Collection;
import java.util.Collections;
import java.util.TreeSet;
import net.minecraft.tileentity.TileEntity;
import java.util.Comparator;
import com.rwtema.extrautils2.utils.helpers.VecHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import com.rwtema.extrautils2.power.IPowerSubType;
import com.rwtema.extrautils2.tile.TilePower;

public class TilePowerTransmitter extends TilePower implements IPowerSubType
{
    public static final int VELOCITY = 4;
    public static final int RANGE = 4;
    List<BlockPos> nearbyEnergyTiles;
    
    public List<BlockPos> getTargets(final boolean rebuild) {
        if (rebuild || this.nearbyEnergyTiles == null) {
            return this.refreshTiles();
        }
        return this.nearbyEnergyTiles;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final List<BlockPos> list = this.refreshTiles();
            ITextComponent chat;
            if (list == null || list.isEmpty()) {
                chat = (ITextComponent)Lang.chat("No nearby tiles", new Object[0]);
            }
            else {
                chat = (ITextComponent)Lang.chat("Serving %s tiles", list.size());
                final EnumFacing s = (EnumFacing)this.getBlockState().func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
                final Vec3d start = VecHelper.addSide(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5), s, 0.375);
                final Vec3d startVel = VecHelper.addSide(Vec3d.field_186680_a, s, -4.0);
                for (final BlockPos blockPos : list) {
                    final TileEntity tileEntity = worldIn.func_175625_s(blockPos);
                    if (tileEntity != null && EnergyTransfer.isValidOutput(tileEntity)) {
                        final TreeSet<EnumFacing> faces = new TreeSet<EnumFacing>(new Comparator<EnumFacing>() {
                            @Override
                            public int compare(final EnumFacing o1, final EnumFacing o2) {
                                if (o1 == o2) {
                                    return 0;
                                }
                                final int i = -Double.compare(this.getVal(o1), this.getVal(o2));
                                if (i != 0) {
                                    return i;
                                }
                                return -o1.compareTo((Enum)o2);
                            }
                            
                            public double getVal(final EnumFacing side) {
                                Vec3d vec3d = new Vec3d((Vec3i)tileEntity.func_174877_v());
                                vec3d = VecHelper.addSide(vec3d, side, 0.1);
                                return vec3d.func_72438_d(new Vec3d((Vec3i)TilePowerTransmitter.this.func_174877_v()));
                            }
                        });
                        Collections.addAll(faces, EnumFacing.values());
                        for (final EnumFacing facing : faces) {
                            if (CapGetter.energyReceiver.hasInterface((ICapabilityProvider)tileEntity, facing)) {
                                NetworkHandler.sendPacketToPlayer(new PacketParticleSplineCurve(start, new Vec3d((Vec3i)tileEntity.func_174877_v()).func_72441_c(0.5, 0.5, 0.5), startVel, VecHelper.addSide(Vec3d.field_186680_a, facing, 4.0), -65536), playerIn);
                                break;
                            }
                        }
                    }
                }
            }
            SpecialChat.sendChat(playerIn, chat);
        }
        return true;
    }
    
    public List<BlockPos> refreshTiles() {
        if (!this.isLoaded()) {
            return null;
        }
        final ImmutableList.Builder<BlockPos> builder = (ImmutableList.Builder<BlockPos>)ImmutableList.builder();
        final IChunkProvider chunkProvider = this.field_145850_b.func_72863_F();
        final int minY = this.field_174879_c.func_177956_o() - 4;
        final int maxY = this.field_174879_c.func_177956_o() + 4;
        final int minX = this.field_174879_c.func_177958_n() - 4;
        final int maxX = this.field_174879_c.func_177958_n() + 4;
        final int minZ = this.field_174879_c.func_177952_p() - 4;
        final int maxZ = this.field_174879_c.func_177952_p() + 4;
        for (int chunkX = minX >> 4; chunkX <= maxX >> 4; ++chunkX) {
            for (int chunkZ = minZ >> 4; chunkZ <= maxZ >> 4; ++chunkZ) {
                final Chunk chunk = chunkProvider.func_186026_b(chunkX, chunkZ);
                if (chunk != null) {
                    for (final Map.Entry<BlockPos, TileEntity> entry : chunk.func_177434_r().entrySet()) {
                        final BlockPos pos = entry.getKey();
                        final int y = pos.func_177956_o();
                        if (y >= minY && y <= maxY && pos.func_177958_n() >= minX && pos.func_177958_n() <= maxX && pos.func_177952_p() >= minZ && pos.func_177952_p() <= maxZ) {
                            final TileEntity tile = entry.getValue();
                            if (!EnergyTransfer.isValidOutput(tile)) {
                                continue;
                            }
                            builder.add((Object)pos);
                        }
                    }
                }
            }
        }
        return this.nearbyEnergyTiles = (List<BlockPos>)builder.build();
    }
    
    @Override
    public float getPower() {
        return 1.0f;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    @Override
    public Collection<ResourceLocation> getTypes() {
        return EnergyTransfer.ENERGY_SYSTEM_TRANSMITTERS;
    }
}
