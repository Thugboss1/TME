// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import java.util.HashMap;
import net.minecraftforge.common.util.FakePlayerFactory;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.compress.CompressionRegistry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.ritual.crushing.ICrushingHandler;
import WayofTime.bloodmagic.ritual.crushing.CrushingRegistry;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.item.ItemStack;
import java.util.Map;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("crushing")
public class RitualCrushing extends Ritual
{
    public static final String CRUSHING_RANGE = "crushingRange";
    public static final String CHEST_RANGE = "chest";
    public static double rawWillDrain;
    public static double steadfastWillDrain;
    public static double destructiveWillDrain;
    public static double vengefulWillDrain;
    public static Map<ItemStack, Integer> cuttingFluidLPMap;
    public static Map<ItemStack, Double> cuttingFluidWillMap;
    public static int defaultRefreshTime;
    private FakePlayer fakePlayer;
    public int refreshTime;
    
    public RitualCrushing() {
        super("ritualCrushing", 0, 5000, "ritual.bloodmagic.crushingRitual");
        this.refreshTime = 40;
        this.addBlockRange("crushingRange", new AreaDescriptor.Rectangle(new BlockPos(-1, -3, -1), 3));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("crushingRange", 50, 10, 10);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tile = world.func_175625_s((BlockPos)chestRange.getContainedPositions(pos).get(0));
        if (tile != null && Utils.getNumberOfFreeSlots(tile, EnumFacing.DOWN) < 1) {
            return;
        }
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        final double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        this.refreshTime = this.getRefreshTimeForRawWill(rawWill);
        final boolean consumeRawWill = rawWill >= RitualCrushing.rawWillDrain && this.refreshTime != RitualCrushing.defaultRefreshTime;
        final boolean isSilkTouch = steadfastWill >= RitualCrushing.steadfastWillDrain;
        final boolean useCuttingFluid = corrosiveWill > 0.0;
        int fortune = (destructiveWill > 0.0) ? 3 : 0;
        final AreaDescriptor crushingRange = masterRitualStone.getBlockRange("crushingRange");
        boolean hasOperated = false;
        double rawDrain = 0.0;
        for (final BlockPos newPos : crushingRange.getContainedPositions(pos)) {
            if (world.func_175623_d(newPos)) {
                continue;
            }
            final IBlockState state = world.func_180495_p(newPos);
            final Block block = state.func_177230_c();
            if (block.equals(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER) || block.equals(RegistrarBloodMagicBlocks.RITUAL_STONE) || block.func_176195_g(state, world, newPos) == -1.0f) {
                continue;
            }
            if (Utils.isBlockLiquid(state)) {
                continue;
            }
            boolean isBlockClaimed = false;
            if (useCuttingFluid) {
                final ItemStack checkStack = block.func_185473_a(world, newPos, state);
                if (checkStack.func_190926_b()) {
                    continue;
                }
                final ItemStack copyStack = checkStack.func_77946_l();
                for (final ICrushingHandler handler : CrushingRegistry.getCrushingHandlerList()) {
                    final int lpDrain = handler.getLpDrain();
                    final double willDrain = handler.getWillDrain();
                    if (corrosiveWill >= willDrain) {
                        if (currentEssence < lpDrain + this.getRefreshCost()) {
                            continue;
                        }
                        ItemStack result = handler.getRecipeOutput(copyStack, world, pos);
                        if (result.func_190926_b()) {
                            continue;
                        }
                        if (tile != null) {
                            result = Utils.insertStackIntoTile(result, tile, EnumFacing.DOWN);
                            if (!result.func_190926_b()) {
                                Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, result);
                            }
                        }
                        else {
                            Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, result);
                        }
                        WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.CORROSIVE, willDrain, true);
                        corrosiveWill -= willDrain;
                        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(lpDrain));
                        currentEssence -= lpDrain;
                        isBlockClaimed = true;
                    }
                }
            }
            if (!isBlockClaimed && isSilkTouch && block.canSilkHarvest(world, newPos, state, (EntityPlayer)this.getFakePlayer((WorldServer)world))) {
                final ItemStack checkStack = block.func_185473_a(world, newPos, state);
                if (checkStack.func_190926_b()) {
                    continue;
                }
                ItemStack copyStack = checkStack.func_77946_l();
                if (steadfastWill < RitualCrushing.steadfastWillDrain) {
                    continue;
                }
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, RitualCrushing.steadfastWillDrain, true);
                steadfastWill -= RitualCrushing.steadfastWillDrain;
                if (tile != null) {
                    copyStack = Utils.insertStackIntoTile(copyStack, tile, EnumFacing.DOWN);
                }
                else {
                    Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, copyStack);
                }
                if (!copyStack.func_190926_b()) {
                    Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, copyStack);
                }
            }
            else if (!isBlockClaimed) {
                if (fortune > 0 && destructiveWill < RitualCrushing.destructiveWillDrain) {
                    fortune = 0;
                }
                final List<ItemStack> stackList = block.getDrops((IBlockAccess)world, newPos, state, fortune);
                for (final ItemStack item : stackList) {
                    ItemStack copyStack2 = item.func_77946_l();
                    if (tile != null) {
                        copyStack2 = Utils.insertStackIntoTile(copyStack2, tile, EnumFacing.DOWN);
                        if (copyStack2.func_190926_b()) {
                            continue;
                        }
                        Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, copyStack2);
                    }
                    else {
                        Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, copyStack2);
                    }
                }
                if (fortune > 0) {
                    WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DESTRUCTIVE, RitualCrushing.destructiveWillDrain, true);
                    destructiveWill -= RitualCrushing.destructiveWillDrain;
                }
            }
            world.func_175655_b(newPos, false);
            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
            hasOperated = true;
            if (consumeRawWill) {
                rawDrain += RitualCrushing.rawWillDrain;
                rawWill -= RitualCrushing.rawWillDrain;
                break;
            }
            break;
        }
        if (hasOperated && tile != null && vengefulWill >= RitualCrushing.vengefulWillDrain) {
            final Pair<ItemStack, Boolean> pair = CompressionRegistry.compressInventory(tile, world);
            if (pair.getRight()) {
                final ItemStack returned = (ItemStack)pair.getLeft();
                if (returned != null) {
                    Utils.spawnStackAtBlock(world, pos, EnumFacing.UP, returned);
                }
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.VENGEFUL, RitualCrushing.vengefulWillDrain, true);
            }
        }
        if (rawDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, rawDrain, true);
        }
    }
    
    public int getRefreshTimeForRawWill(final double rawWill) {
        if (rawWill >= RitualCrushing.rawWillDrain) {
            return Math.max(1, (int)(40.0 - rawWill / 5.0));
        }
        return RitualCrushing.defaultRefreshTime;
    }
    
    @Override
    public int getRefreshTime() {
        return this.refreshTime;
    }
    
    @Override
    public int getRefreshCost() {
        return 7;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 1, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 2, 0, EnumRuneType.FIRE);
        this.addCornerRunes(components, 2, 0, EnumRuneType.DUSK);
        this.addParallelRunes(components, 2, 1, EnumRuneType.AIR);
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualCrushing();
    }
    
    public static void registerCuttingFluid(final ItemStack stack, final int lpDrain, final double willDrain) {
        RitualCrushing.cuttingFluidLPMap.put(stack, lpDrain);
        RitualCrushing.cuttingFluidWillMap.put(stack, willDrain);
    }
    
    private FakePlayer getFakePlayer(final WorldServer world) {
        return (this.fakePlayer == null) ? (this.fakePlayer = FakePlayerFactory.get(world, new GameProfile((UUID)null, "bloodmagic_ritual_crushing"))) : this.fakePlayer;
    }
    
    static {
        RitualCrushing.rawWillDrain = 0.05;
        RitualCrushing.steadfastWillDrain = 0.2;
        RitualCrushing.destructiveWillDrain = 0.2;
        RitualCrushing.vengefulWillDrain = 0.2;
        RitualCrushing.cuttingFluidLPMap = new HashMap<ItemStack, Integer>();
        RitualCrushing.cuttingFluidWillMap = new HashMap<ItemStack, Double>();
        RitualCrushing.defaultRefreshTime = 40;
    }
}
