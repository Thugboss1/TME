// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.common.util.FakePlayerFactory;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("magnetism")
public class RitualMagnetic extends Ritual
{
    public static final String PLACEMENT_RANGE = "placementRange";
    public BlockPos lastPos;
    private FakePlayer fakePlayer;
    
    public RitualMagnetic() {
        super("ritualMagnetic", 0, 5000, "ritual.bloodmagic.magneticRitual");
        this.addBlockRange("placementRange", new AreaDescriptor.Rectangle(new BlockPos(-1, 1, -1), 3));
        this.setMaximumVolumeAndDistanceOfRange("placementRange", 50, 4, 4);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final Vec3d MRSpos = new Vec3d((Vec3i)masterRitualStone.getBlockPos());
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final AreaDescriptor placementRange = masterRitualStone.getBlockRange("placementRange");
        BlockPos replacement = pos;
        boolean replace = false;
        for (final BlockPos offset : placementRange.getContainedPositions(pos)) {
            if (world.func_175623_d(offset)) {
                replacement = offset;
                replace = true;
                break;
            }
        }
        final IBlockState downState = world.func_180495_p(pos.func_177977_b());
        final int radius = this.getRadius(downState.func_177230_c());
        if (replace) {
            int j = -1;
            int i = -radius;
            int k = -radius;
            if (this.lastPos != null) {
                j = this.lastPos.func_177956_o();
                i = Math.min(radius, Math.max(-radius, this.lastPos.func_177958_n()));
                k = Math.min(radius, Math.max(-radius, this.lastPos.func_177952_p()));
            }
            if (j + pos.func_177956_o() >= 0) {
                while (i <= radius) {
                    while (k <= radius) {
                        final BlockPos newPos = pos.func_177982_a(i, j, k);
                        final Vec3d newPosVector = new Vec3d((Vec3i)newPos);
                        final IBlockState state = world.func_180495_p(newPos);
                        final RayTraceResult fakeRayTrace = world.func_72901_a(MRSpos, newPosVector, false);
                        final ItemStack checkStack = state.func_177230_c().getPickBlock(state, fakeRayTrace, world, newPos, (EntityPlayer)this.getFakePlayer((WorldServer)world));
                        if (isBlockOre(checkStack)) {
                            Utils.swapLocations(world, newPos, world, replacement);
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            ++k;
                            this.lastPos = new BlockPos(i, j, k);
                            return;
                        }
                        ++k;
                    }
                    ++i;
                    k = -radius;
                }
                --j;
                i = -radius;
                this.lastPos = new BlockPos(i, j, k);
                return;
            }
            j = -1;
            this.lastPos = new BlockPos(i, j, k);
        }
    }
    
    public int getRadius(final Block block) {
        if (block == Blocks.field_150339_S) {
            return 7;
        }
        if (block == Blocks.field_150340_R) {
            return 15;
        }
        if (block == Blocks.field_150484_ah) {
            return 31;
        }
        return 3;
    }
    
    @Override
    public int getRefreshTime() {
        return 40;
    }
    
    @Override
    public int getRefreshCost() {
        return 50;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 2, 1, EnumRuneType.EARTH);
        this.addCornerRunes(components, 2, 1, EnumRuneType.AIR);
        this.addParallelRunes(components, 2, 2, EnumRuneType.FIRE);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualMagnetic();
    }
    
    private FakePlayer getFakePlayer(final WorldServer world) {
        return (this.fakePlayer == null) ? (this.fakePlayer = FakePlayerFactory.get(world, new GameProfile((UUID)null, "bloodmagic_ritual_magnetic"))) : this.fakePlayer;
    }
    
    public static boolean isBlockOre(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final int id : OreDictionary.getOreIDs(stack)) {
            final String oreName = OreDictionary.getOreName(id);
            if (oreName.contains("ore")) {
                return true;
            }
        }
        return false;
    }
}
