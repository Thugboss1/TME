// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.passive.EntityAnimal;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("animal_growth")
public class RitualAnimalGrowth extends Ritual
{
    public static final double rawWillDrain = 0.05;
    public static final double vengefulWillDrain = 0.02;
    public static final double steadfastWillDrain = 0.1;
    public static final double destructiveWillDrain = 1.0;
    public static final String GROWTH_RANGE = "growing";
    public static final String CHEST_RANGE = "chest";
    public static int defaultRefreshTime;
    public int refreshTime;
    
    public RitualAnimalGrowth() {
        super("ritualAnimalGrowth", 0, 10000, "ritual.bloodmagic.animalGrowthRitual");
        this.refreshTime = 20;
        this.addBlockRange("growing", new AreaDescriptor.Rectangle(new BlockPos(-2, 1, -2), 5, 2, 5));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("growing", 0, 7, 7);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxGrowths = currentEssence / this.getRefreshCost();
        int totalGrowths = 0;
        final BlockPos pos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity chest = world.func_175625_s((BlockPos)chestRange.getContainedPositions(pos).get(0));
        IItemHandler itemHandler = null;
        if (chest != null) {
            itemHandler = Utils.getInventory(chest, null);
        }
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        final double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        this.refreshTime = this.getRefreshTimeForRawWill(rawWill);
        final boolean consumeRawWill = rawWill >= 0.05 && this.refreshTime != RitualAnimalGrowth.defaultRefreshTime;
        double vengefulDrain = 0.0;
        double steadfastDrain = 0.0;
        double destructiveDrain = 0.0;
        boolean decreaseBreedTimer = vengefulWill >= 0.02;
        boolean breedAnimals = steadfastWill >= 0.1 && itemHandler != null;
        boolean kamikaze = destructiveWill >= 1.0;
        final AreaDescriptor growingRange = masterRitualStone.getBlockRange("growing");
        final AxisAlignedBB axis = growingRange.getAABB(masterRitualStone.getBlockPos());
        final List<EntityAnimal> animalList = world.func_72872_a((Class)EntityAnimal.class, axis);
        boolean performedEffect = false;
        for (final EntityAnimal animal : animalList) {
            if (animal.func_70874_b() < 0) {
                animal.func_110195_a(5);
                ++totalGrowths;
                performedEffect = true;
            }
            else if (animal.func_70874_b() > 0) {
                if (decreaseBreedTimer) {
                    if (vengefulWill >= 0.02) {
                        animal.func_70873_a(Math.max(0, animal.func_70874_b() - this.getBreedingDecreaseForWill(vengefulWill)));
                        vengefulDrain += 0.02;
                        vengefulWill -= 0.02;
                        performedEffect = true;
                    }
                    else {
                        decreaseBreedTimer = false;
                    }
                }
            }
            else {
                if (kamikaze) {
                    if (destructiveWill >= 1.0) {
                        if (!animal.func_70644_a(RegistrarBloodMagic.SACRIFICIAL_LAMB)) {
                            animal.func_70690_d(new PotionEffect(RegistrarBloodMagic.SACRIFICIAL_LAMB, 1200));
                            ++destructiveDrain;
                            --destructiveWill;
                            performedEffect = true;
                        }
                    }
                    else {
                        kamikaze = false;
                    }
                }
                if (breedAnimals) {
                    if (steadfastWill >= 0.1) {
                        if (!animal.func_70880_s()) {
                            for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
                                final ItemStack foodStack = itemHandler.getStackInSlot(slot);
                                if (foodStack != null && animal.func_70877_b(foodStack) && itemHandler.extractItem(slot, 1, true) != null) {
                                    animal.func_146082_f((EntityPlayer)null);
                                    itemHandler.extractItem(slot, 1, false);
                                    steadfastDrain += 0.1;
                                    steadfastWill -= 0.1;
                                    performedEffect = true;
                                    break;
                                }
                            }
                        }
                    }
                    else {
                        breedAnimals = false;
                    }
                }
            }
            if (totalGrowths >= maxGrowths) {
                break;
            }
        }
        if (performedEffect && consumeRawWill) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, 0.05, true);
        }
        if (vengefulDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.VENGEFUL, vengefulDrain, true);
        }
        if (steadfastDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, steadfastDrain, true);
        }
        if (destructiveDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DESTRUCTIVE, destructiveDrain, true);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(totalGrowths * this.getRefreshCost()));
    }
    
    @Override
    public int getRefreshCost() {
        return 2;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 2, 0, EnumRuneType.DUSK);
        this.addParallelRunes(components, 1, 0, EnumRuneType.WATER);
        components.accept(new RitualComponent(new BlockPos(1, 0, 2), EnumRuneType.EARTH));
        components.accept(new RitualComponent(new BlockPos(1, 0, -2), EnumRuneType.EARTH));
        components.accept(new RitualComponent(new BlockPos(-1, 0, 2), EnumRuneType.EARTH));
        components.accept(new RitualComponent(new BlockPos(-1, 0, -2), EnumRuneType.EARTH));
        components.accept(new RitualComponent(new BlockPos(2, 0, 1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(2, 0, -1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(-2, 0, 1), EnumRuneType.AIR));
        components.accept(new RitualComponent(new BlockPos(-2, 0, -1), EnumRuneType.AIR));
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualAnimalGrowth();
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    public int getBreedingDecreaseForWill(final double vengefulWill) {
        return (int)(10.0 + vengefulWill / 5.0);
    }
    
    public int getRefreshTimeForRawWill(final double rawWill) {
        if (rawWill >= 0.05) {
            return (int)Math.max(RitualAnimalGrowth.defaultRefreshTime - rawWill / 10.0, 1.0);
        }
        return RitualAnimalGrowth.defaultRefreshTime;
    }
    
    @Override
    public int getRefreshTime() {
        return this.refreshTime;
    }
    
    static {
        RitualAnimalGrowth.defaultRefreshTime = 20;
    }
}
