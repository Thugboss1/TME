// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import WayofTime.bloodmagic.incense.TranquilityStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.incense.IncenseAltarHandler;
import WayofTime.bloodmagic.incense.IncenseTranquilityRegistry;
import WayofTime.bloodmagic.incense.IIncensePath;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.incense.EnumTranquilityType;
import java.util.Map;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.ITickable;

public class TileIncenseAltar extends TileInventory implements ITickable
{
    public static int maxCheckRange;
    public AreaDescriptor incenseArea;
    public Map<EnumTranquilityType, Double> tranquilityMap;
    public double incenseAddition;
    public double tranquility;
    public int roadDistance;
    
    public TileIncenseAltar() {
        super(1, "incenseAltar");
        this.incenseArea = new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11);
        this.tranquilityMap = new HashMap<EnumTranquilityType, Double>();
        this.incenseAddition = 0.0;
        this.tranquility = 0.0;
        this.roadDistance = 0;
    }
    
    public void func_73660_a() {
        final AxisAlignedBB aabb = this.incenseArea.getAABB(this.func_174877_v());
        final List<EntityPlayer> playerList = this.func_145831_w().func_72872_a((Class)EntityPlayer.class, aabb);
        if (playerList.isEmpty()) {
            return;
        }
        if (this.func_145831_w().func_82737_E() % 100L == 0L) {
            this.recheckConstruction();
        }
        boolean hasPerformed = false;
        for (final EntityPlayer player : playerList) {
            if (PlayerSacrificeHelper.incrementIncense(player, 0.0, this.incenseAddition, this.incenseAddition / 100.0)) {
                hasPerformed = true;
            }
        }
        if (hasPerformed && this.func_145831_w().field_73012_v.nextInt(4) == 0 && this.func_145831_w() instanceof WorldServer) {
            final WorldServer server = (WorldServer)this.func_145831_w();
            server.func_175739_a(EnumParticleTypes.FLAME, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.2, this.field_174879_c.func_177952_p() + 0.5, 1, 0.02, 0.03, 0.02, 0.0, new int[0]);
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.tranquility = tag.func_74769_h("tranquility");
        this.incenseAddition = tag.func_74769_h("incenseAddition");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74780_a("tranquility", this.tranquility);
        tag.func_74780_a("incenseAddition", this.incenseAddition);
        return tag;
    }
    
    public void recheckConstruction() {
        final int maxLength = 11;
        int yOffset = 0;
        final Map<EnumTranquilityType, Double> tranquilityMap = new HashMap<EnumTranquilityType, Double>();
        for (int currentDistance = 2; currentDistance < currentDistance + maxLength; ++currentDistance) {
            boolean canFormRoad = false;
            for (int i = -TileIncenseAltar.maxCheckRange + yOffset; i <= TileIncenseAltar.maxCheckRange + yOffset; ++i) {
                final BlockPos verticalPos = this.field_174879_c.func_177982_a(0, i, 0);
                canFormRoad = true;
            Label_0194:
                for (final EnumFacing horizontalFacing : EnumFacing.field_176754_o) {
                    final BlockPos facingOffsetPos = verticalPos.func_177967_a(horizontalFacing, currentDistance);
                    for (int j = -1; j <= 1; ++j) {
                        final BlockPos offsetPos = facingOffsetPos.func_177967_a(horizontalFacing.func_176746_e(), j);
                        final IBlockState state = this.func_145831_w().func_180495_p(offsetPos);
                        final Block block = state.func_177230_c();
                        if (!(block instanceof IIncensePath) || ((IIncensePath)block).getLevelOfPath(this.func_145831_w(), offsetPos, state) < currentDistance - 2) {
                            canFormRoad = false;
                            break Label_0194;
                        }
                    }
                }
                if (canFormRoad) {
                    yOffset = i;
                    break;
                }
            }
            if (!canFormRoad) {
                this.roadDistance = currentDistance - 2;
                break;
            }
            for (int i = -currentDistance; i <= currentDistance; ++i) {
                for (int k = -currentDistance; k <= currentDistance; ++k) {
                    if (Math.abs(i) == currentDistance || Math.abs(k) == currentDistance) {
                        for (int y = yOffset; y <= 2 + yOffset; ++y) {
                            final BlockPos offsetPos2 = this.field_174879_c.func_177982_a(i, y, k);
                            final IBlockState state2 = this.func_145831_w().func_180495_p(offsetPos2);
                            final Block block2 = state2.func_177230_c();
                            final TranquilityStack stack = IncenseTranquilityRegistry.getTranquilityOfBlock(this.func_145831_w(), offsetPos2, block2, state2);
                            if (stack != null) {
                                if (!tranquilityMap.containsKey(stack.type)) {
                                    tranquilityMap.put(stack.type, stack.value);
                                }
                                else {
                                    tranquilityMap.put(stack.type, tranquilityMap.get(stack.type) + stack.value);
                                }
                            }
                        }
                    }
                }
            }
        }
        this.tranquilityMap = tranquilityMap;
        double totalTranquility = 0.0;
        for (final Map.Entry<EnumTranquilityType, Double> entry : tranquilityMap.entrySet()) {
            totalTranquility += entry.getValue();
        }
        if (totalTranquility < 0.0) {
            return;
        }
        double appliedTranquility = 0.0;
        for (final Map.Entry<EnumTranquilityType, Double> entry2 : tranquilityMap.entrySet()) {
            appliedTranquility += Math.sqrt(entry2.getValue());
        }
        final double bonus = IncenseAltarHandler.getIncenseBonusFromComponents(this.func_145831_w(), this.field_174879_c, appliedTranquility, this.roadDistance);
        this.incenseAddition = bonus;
        this.tranquility = appliedTranquility;
    }
    
    static {
        TileIncenseAltar.maxCheckRange = 5;
    }
}
