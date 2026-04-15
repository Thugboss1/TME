// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual;

import com.google.common.collect.Sets;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.crafting.Ingredient;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3i;
import arcaratus.bloodarsenal.block.BlockStasisPlate;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.core.data.SoulTicket;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import arcaratus.bloodarsenal.modifier.ModifierHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import arcaratus.bloodarsenal.modifier.ModifierTracker;
import java.util.Iterator;
import java.util.List;
import WayofTime.bloodmagic.util.helper.TextHelper;
import arcaratus.bloodarsenal.modifier.ModifierHandler;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import arcaratus.bloodarsenal.modifier.Modifier;
import arcaratus.bloodarsenal.recipe.SanguineInfusionRecipeRegistry;
import net.minecraft.inventory.IInventory;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.recipe.RecipeSanguineInfusion;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import WayofTime.bloodmagic.ritual.RitualRegister;

@RitualRegister("infusion")
public class RitualInfusion extends RitualBloodArsenal
{
    private static final Set<BlockPos> STASIS_PLATE_POS;
    private int craftingTimer;
    private boolean isCrafting;
    private int modifierLevel;
    private boolean trackerFlag;
    private RecipeSanguineInfusion recipe;
    private ItemStack wildStack;
    private NBTTagCompound specialNBT;
    
    public RitualInfusion() {
        super("infusion", 0, ConfigHandler.rituals.infusionRitualActivationCost, 1, ConfigHandler.rituals.infusionRitualRefreshCost);
        this.craftingTimer = 0;
        this.isCrafting = false;
        this.modifierLevel = 0;
        this.trackerFlag = false;
        this.recipe = null;
        this.wildStack = ItemStack.field_190927_a;
        this.specialNBT = null;
    }
    
    @Override
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (!this.checkStructure(world, pos)) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.configuration", true);
            return false;
        }
        final IInventory altarInv = (IInventory)world.func_175625_s(pos.func_177982_a(0, 1, 0));
        if (altarInv.func_191420_l()) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.altar_no_item", true);
            return false;
        }
        final List<ItemStack> inputStacks = this.getItemStackInputs(world, pos);
        Class wildClass = null;
    Label_0180:
        for (final ItemStack itemStack : inputStacks) {
            for (final Class clazz : SanguineInfusionRecipeRegistry.getBlacklistedClasses()) {
                if (clazz.isInstance(itemStack.func_77973_b())) {
                    this.wildStack = itemStack;
                    wildClass = clazz;
                    inputStacks.remove(itemStack);
                    break Label_0180;
                }
            }
        }
        final ItemStack input = altarInv.func_70301_a(0);
        this.recipe = SanguineInfusionRecipeRegistry.getRecipeFromInputs(input, inputStacks);
        if (this.recipe == null) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.recipe_error", true);
            return false;
        }
        if (this.recipe.getFilter() != null && !this.recipe.getFilter().matches(this.wildStack) && (wildClass == null || this.wildStack.func_190926_b() || !wildClass.isInstance(this.wildStack.func_77973_b()))) {
            BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.ritual.recipe_error", true);
            return false;
        }
        if (this.recipe.getModifier() != Modifier.EMPTY_MODIFIER && input.func_77973_b() instanceof IModifiableItem) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(input);
            final String modifierKey = this.recipe.getModifier().getUniqueIdentifier();
            final Modifier modifier = ModifierHandler.getModifierFromKey(modifierKey);
            final ModifierTracker trackerOnItem = modifiable.getTrackerForModifier(modifierKey);
            if (!modifiable.hasModifier(modifierKey)) {
                this.modifierLevel = 0;
            }
            else {
                this.modifierLevel = trackerOnItem.getLevel() + 1;
                this.trackerFlag = true;
            }
            if (!modifiable.canApplyModifier(modifier, this.modifierLevel)) {
                BloodArsenalUtils.sendPlayerMessage(player, TextHelper.localizeEffect("chat.bloodarsenal.ritual.modifier_incompatible", new Object[] { TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]), this.modifierLevel, input.func_82833_r() }), true);
                return false;
            }
            final Modifier modifierOnItem = modifiable.getModifier(modifierKey);
            if (modifierOnItem.getSpecialNBT(input) != null) {
                this.specialNBT = modifierOnItem.getSpecialNBT(input);
            }
            if (this.specialNBT != null) {
                final ItemStack specificStack = new ItemStack(this.specialNBT.func_74775_l("itemStack"));
                if (!this.recipe.matchesWithSpecificity(this.wildStack, specificStack)) {
                    BloodArsenalUtils.sendPlayerMessage(player, TextHelper.localizeEffect("chat.bloodarsenal.ritual.input_specific_error", new Object[] { specificStack.func_82833_r() }), true);
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone, final World world, final SoulNetwork network) {
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (world.field_72995_K) {
            return;
        }
        if (this.checkStructure(world, pos)) {
            final List<ItemStack> inputStacks = this.getItemStackInputs(world, pos);
            final List<TileStasisPlate> stasisPlates = this.getStasisPlates(world, pos);
            final IInventory altarInv = (IInventory)world.func_175625_s(pos.func_177982_a(0, 1, 0));
            final ItemStack input = altarInv.func_70301_a(0);
            if (this.recipe != null && !altarInv.func_191420_l()) {
                if (this.isCrafting && this.recipe.getModifier() == Modifier.EMPTY_MODIFIER) {
                    this.tickCrafting(world, pos, network);
                    if (this.craftingTimer >= this.recipe.getLpCost() / this.getRefreshCost()) {
                        this.shrinkItemStackInputs(world, pos, this.constructItemStackList(this.recipe, inputStacks, 0), ItemStack.field_190927_a);
                        altarInv.func_70299_a(0, this.recipe.getOutput());
                        world.func_72838_d((Entity)new EntityLightningBolt(world, (double)masterRitualStone.getBlockPos().func_177958_n(), (double)masterRitualStone.getBlockPos().func_177956_o(), (double)masterRitualStone.getBlockPos().func_177952_p(), true));
                        this.endRitual(world, pos, masterRitualStone);
                    }
                }
                else if (this.recipe.getModifier() != Modifier.EMPTY_MODIFIER && input.func_77973_b() instanceof IModifiableItem) {
                    final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(input);
                    final String modifierKey = this.recipe.getModifier().getUniqueIdentifier();
                    final Modifier modifier = ModifierHandler.getModifierFromKey(modifierKey);
                    final ModifierTracker trackerOnItem = modifiable.getTrackerForModifier(modifierKey);
                    final int level = this.getMaxModifierLevel(this.recipe, modifier.getMaxLevel(), inputStacks);
                    if (this.isCrafting && this.modifierLevel <= level) {
                        this.tickCrafting(world, pos, network);
                        if (this.craftingTimer >= this.recipe.getLpCost() * (this.modifierLevel + 1) / this.getRefreshCost()) {
                            modifiable.applyModifier(ModifierHelper.getModifierAndTracker(modifierKey, this.modifierLevel));
                            if (this.trackerFlag) {
                                trackerOnItem.onModifierUpgraded();
                            }
                            final ItemStack copyStack = input.func_77946_l();
                            NBTHelper.checkNBT(copyStack);
                            modifier.removeSpecialNBT(copyStack);
                            modifier.writeSpecialNBT(copyStack, this.wildStack, this.modifierLevel);
                            modifiable.setMod(copyStack);
                            this.shrinkItemStackInputs(world, pos, this.constructItemStackList(this.recipe, inputStacks, this.modifierLevel), this.wildStack);
                            altarInv.func_70299_a(0, copyStack);
                            world.func_72838_d((Entity)new EntityLightningBolt(world, (double)masterRitualStone.getBlockPos().func_177958_n(), (double)(masterRitualStone.getBlockPos().func_177956_o() + 1), (double)masterRitualStone.getBlockPos().func_177952_p(), true));
                            world.func_72876_a((Entity)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 3.5, pos.func_177952_p() + 0.5, 0.0f, false);
                            this.endRitual(world, pos, masterRitualStone);
                        }
                    }
                    else if (!this.isCrafting) {
                        this.setStasisPlates(world, stasisPlates, true);
                        this.isCrafting = true;
                    }
                    else {
                        this.endRitual(world, pos, masterRitualStone);
                    }
                }
                else if (ItemStack.func_179545_c(this.recipe.getInfuse(), input)) {
                    this.setStasisPlates(world, stasisPlates, true);
                    this.isCrafting = true;
                }
            }
            else {
                this.endRitual(world, pos, masterRitualStone);
            }
        }
        else {
            this.endRitual(world, pos, masterRitualStone);
        }
    }
    
    private void tickCrafting(final World world, final BlockPos pos, final SoulNetwork network) {
        if (!this.isCrafting) {
            return;
        }
        ++this.craftingTimer;
        if (world.func_72820_D() % 4L == 0L) {
            network.syphon(SoulTicket.block(world, pos, ConfigHandler.rituals.infusionRitualRefreshCost));
            if (world instanceof WorldServer) {
                final WorldServer server = (WorldServer)world;
                server.func_175739_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 5, 0.2, 0.0, 0.2, 0.2, new int[0]);
                server.func_175739_a(EnumParticleTypes.FLAME, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 5, 0.2, 0.0, 0.2, 0.1, new int[0]);
            }
        }
    }
    
    private void endRitual(final World world, final BlockPos pos, final IMasterRitualStone mrs) {
        world.func_72876_a((Entity)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, 0.0f, false);
        final List<TileStasisPlate> stasisPlates = this.getStasisPlates(world, pos);
        this.setStasisPlates(world, stasisPlates, false);
        this.isCrafting = false;
        this.craftingTimer = 0;
        mrs.setActive(false);
    }
    
    private boolean checkStructure(final World world, final BlockPos pos) {
        if (!(world.func_175625_s(pos.func_177982_a(0, 1, 0)) instanceof IBloodAltar)) {
            return false;
        }
        for (final BlockPos stasisPlatePos : RitualInfusion.STASIS_PLATE_POS) {
            if (!(world.func_180495_p(pos.func_177971_a((Vec3i)stasisPlatePos)).func_177230_c() instanceof BlockStasisPlate)) {
                return false;
            }
        }
        return true;
    }
    
    private List<TileStasisPlate> getStasisPlates(final World world, final BlockPos pos) {
        final List<TileStasisPlate> stasisPlates = new ArrayList<TileStasisPlate>();
        for (final BlockPos stasisPlatePos : RitualInfusion.STASIS_PLATE_POS) {
            if (world.func_175625_s(pos.func_177971_a((Vec3i)stasisPlatePos)) instanceof TileStasisPlate) {
                stasisPlates.add((TileStasisPlate)world.func_175625_s(pos.func_177971_a((Vec3i)stasisPlatePos)));
            }
        }
        return stasisPlates;
    }
    
    private void setStasisPlates(final World world, final List<TileStasisPlate> stasisPlates, final boolean stasis) {
        for (final TileStasisPlate plate : stasisPlates) {
            plate.setStasis(stasis);
            world.func_184138_a(plate.func_174877_v(), world.func_180495_p(plate.func_174877_v()), world.func_180495_p(plate.func_174877_v()), 3);
        }
    }
    
    private int getMaxModifierLevel(final RecipeSanguineInfusion recipe, final int maxLevel, final List<ItemStack> inputStacks) {
        for (int i = maxLevel; i >= 0; --i) {
            if (recipe.matches(ItemStack.field_190927_a, inputStacks, i)) {
                return i;
            }
        }
        return 0;
    }
    
    private List<ItemStack> getItemStackInputs(final World world, final BlockPos pos) {
        final List<ItemStack> stackList = new ArrayList<ItemStack>();
        for (final BlockPos stasisPlatePos : RitualInfusion.STASIS_PLATE_POS) {
            final BlockPos actualPos = pos.func_177971_a((Vec3i)stasisPlatePos);
            if (world.func_175625_s(actualPos) instanceof TileStasisPlate) {
                final TileStasisPlate plate = (TileStasisPlate)world.func_175625_s(actualPos);
                if (plate.func_70301_a(0).func_190926_b()) {
                    continue;
                }
                stackList.add(plate.func_70301_a(0));
            }
        }
        return stackList;
    }
    
    private List<ItemStack> constructItemStackList(final RecipeSanguineInfusion recipe, final List<ItemStack> inputs, final int level) {
        final List<Pair<Ingredient, Integer>> ingredients = recipe.getInputsForLevel(level);
        final List<ItemStack> dummyList = new ArrayList<ItemStack>();
        for (final Pair<Ingredient, Integer> entry : ingredients) {
            final Ingredient ingredient = (Ingredient)entry.getKey();
            final int count = (int)entry.getValue();
            for (final ItemStack input : inputs) {
                if (ingredient.apply(input) && input.func_190916_E() >= count) {
                    dummyList.add(ItemHandlerHelper.copyStackWithSize(input, count));
                    inputs.remove(input);
                    break;
                }
            }
        }
        return dummyList;
    }
    
    private void shrinkItemStackInputs(final World world, final BlockPos pos, final List<ItemStack> recipeInputs, final ItemStack extraStack) {
        for (final BlockPos stasisPlatePos : RitualInfusion.STASIS_PLATE_POS) {
            final BlockPos platePosition = pos.func_177971_a((Vec3i)stasisPlatePos);
            if (world.func_175625_s(platePosition) instanceof TileStasisPlate) {
                final TileStasisPlate plate = (TileStasisPlate)world.func_175625_s(platePosition);
                final ItemStack plateStack = plate.func_70301_a(0);
                if (plateStack.func_190926_b()) {
                    continue;
                }
                if (!extraStack.func_190926_b() && ItemStack.func_179545_c(extraStack, plateStack)) {
                    plateStack.func_190918_g(1);
                    plate.func_70299_a(0, plateStack);
                }
                for (final ItemStack recipeInput : recipeInputs) {
                    if (ItemStack.func_179545_c(recipeInput, plateStack)) {
                        plateStack.func_190918_g(recipeInput.func_190916_E());
                        plate.func_70299_a(0, plateStack);
                        recipeInputs.remove(recipeInput);
                        break;
                    }
                }
            }
        }
    }
    
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes((Consumer)components, 1, -1, EnumRuneType.WATER);
        this.addCornerRunes((Consumer)components, 2, -1, EnumRuneType.FIRE);
        this.addParallelRunes((Consumer)components, 3, -1, EnumRuneType.EARTH);
        this.addOffsetRunes((Consumer)components, 1, 4, -1, EnumRuneType.WATER);
        this.addParallelRunes((Consumer)components, 5, -1, EnumRuneType.AIR);
        this.addParallelRunes((Consumer)components, 2, 0, EnumRuneType.DUSK);
        this.addOffsetRunes((Consumer)components, 1, 3, 0, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 3, 0, EnumRuneType.DUSK);
        this.addParallelRunes((Consumer)components, 4, 0, EnumRuneType.DUSK);
        this.addCornerRunes((Consumer)components, 4, 0, EnumRuneType.WATER);
        this.addOffsetRunes((Consumer)components, 2, 5, 0, EnumRuneType.BLANK);
        this.addOffsetRunes((Consumer)components, 3, 5, 0, EnumRuneType.BLANK);
        this.addOffsetRunes((Consumer)components, 4, 5, 0, EnumRuneType.BLANK);
        this.addCornerRunes((Consumer)components, 4, 1, EnumRuneType.EARTH);
        this.addOffsetRunes((Consumer)components, 2, 5, 1, EnumRuneType.EARTH);
        this.addCornerRunes((Consumer)components, 4, 2, EnumRuneType.FIRE);
        this.addOffsetRunes((Consumer)components, 2, 5, 2, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 4, 3, EnumRuneType.EARTH);
        this.addOffsetRunes((Consumer)components, 2, 5, 3, EnumRuneType.EARTH);
        this.addOffsetRunes((Consumer)components, 1, 5, 4, EnumRuneType.WATER);
        this.addOffsetRunes((Consumer)components, 3, 4, 4, EnumRuneType.WATER);
        this.addParallelRunes((Consumer)components, 4, 5, EnumRuneType.AIR);
        this.addCornerRunes((Consumer)components, 3, 5, EnumRuneType.AIR);
        this.addOffsetRunes((Consumer)components, 2, 3, 5, EnumRuneType.DUSK);
        this.addParallelRunes((Consumer)components, 3, 6, EnumRuneType.DUSK);
        this.addOffsetRunes((Consumer)components, 1, 3, 6, EnumRuneType.DUSK);
        this.addCornerRunes((Consumer)components, 2, 6, EnumRuneType.DUSK);
    }
    
    public Ritual getNewCopy() {
        return new RitualInfusion();
    }
    
    static {
        STASIS_PLATE_POS = Sets.newHashSet((Object[])new BlockPos[] { new BlockPos(1, 1, 3), new BlockPos(-1, 1, 3), new BlockPos(1, 1, -3), new BlockPos(-1, 1, -3), new BlockPos(3, 1, 1), new BlockPos(3, 1, -1), new BlockPos(-3, 1, 1), new BlockPos(-3, 1, -1) });
    }
}
