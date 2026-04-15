// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.List;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import java.util.UUID;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import WayofTime.bloodmagic.altar.BloodAltar;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("eternal_soul")
public class RitualEternalSoul extends Ritual
{
    public static final String ALTAR_RANGE = "altar";
    private BlockPos altarOffsetPos;
    
    public RitualEternalSoul() {
        super("ritualEternalSoul", 2, 2000000, "ritual.bloodmagic.eternalSoulRitual");
        this.altarOffsetPos = new BlockPos(0, 0, 0);
        this.addBlockRange("altar", new AreaDescriptor.Rectangle(new BlockPos(-5, -10, -5), 11, 21, 11));
        this.setMaximumVolumeAndDistanceOfRange("altar", 0, 10, 15);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final UUID owner = masterRitualStone.getOwner();
        final int currentEssence = NetworkHelper.getSoulNetwork(owner).getCurrentEssence();
        final World world = masterRitualStone.getWorldObj();
        final BlockPos pos = masterRitualStone.getBlockPos();
        final BlockPos altarPos = pos.func_177971_a((Vec3i)this.altarOffsetPos);
        TileEntity tile = world.func_175625_s(altarPos);
        final AreaDescriptor altarRange = masterRitualStone.getBlockRange("altar");
        if (!altarRange.isWithinArea(this.altarOffsetPos) || !(tile instanceof TileAltar)) {
            for (final BlockPos newPos : altarRange.getContainedPositions(pos)) {
                final TileEntity nextTile = world.func_175625_s(newPos);
                if (nextTile instanceof TileAltar) {
                    tile = nextTile;
                    this.altarOffsetPos = newPos.func_177973_b((Vec3i)pos);
                    altarRange.resetCache();
                    break;
                }
            }
        }
        if (!(tile instanceof TileAltar)) {
            return;
        }
        final BloodAltar altar = (BloodAltar)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
        final int horizontalRange = 15;
        final int verticalRange = 20;
        final List<EntityPlayer> list = world.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)(pos.func_177958_n() - 0.5f), (double)(pos.func_177956_o() - 0.5f), (double)(pos.func_177952_p() - 0.5f), (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f)).func_72321_a((double)horizontalRange, (double)verticalRange, (double)horizontalRange).func_72321_a(0.0, (double)(-verticalRange), 0.0));
        final EntityPlayer entityOwner = PlayerHelper.getPlayerFromUUID(owner);
        final int fillAmount = Math.min(currentEssence / 2, altar.fill(new FluidStack(BlockLifeEssence.getLifeEssence(), 10000), false));
        altar.fill(new FluidStack(BlockLifeEssence.getLifeEssence(), fillAmount), true);
        if (entityOwner != null && list.contains(entityOwner) && entityOwner.func_110143_aJ() > 2.0f && fillAmount != 0) {
            entityOwner.func_70606_j(2.0f);
        }
        for (final EntityPlayer player : list) {
            player.func_70690_d(new PotionEffect(RegistrarBloodMagic.SOUL_FRAY, 100));
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(fillAmount * 2));
    }
    
    @Override
    public int getRefreshCost() {
        return 0;
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.FIRE);
        for (int i = 0; i < 4; ++i) {
            this.addCornerRunes(components, 2, i, EnumRuneType.AIR);
        }
        this.addCornerRunes(components, 4, 1, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 4, 1, EnumRuneType.EARTH);
        for (int i = 0; i < 2; ++i) {
            this.addCornerRunes(components, 4, i + 2, EnumRuneType.WATER);
        }
        this.addCornerRunes(components, 4, 4, EnumRuneType.DUSK);
        this.addOffsetRunes(components, 6, 5, 0, EnumRuneType.FIRE);
        for (int i = 0; i < 2; ++i) {
            this.addCornerRunes(components, 6, i, EnumRuneType.FIRE);
        }
        for (int i = 0; i < 3; ++i) {
            this.addCornerRunes(components, 6, i + 2, EnumRuneType.BLANK);
        }
        this.addCornerRunes(components, 6, 5, EnumRuneType.DUSK);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualEternalSoul();
    }
}
