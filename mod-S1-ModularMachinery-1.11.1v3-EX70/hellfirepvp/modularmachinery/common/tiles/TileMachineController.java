// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import hellfirepvp.modularmachinery.common.util.nbt.NBTHelper;
import net.minecraft.nbt.NBTUtil;
import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import com.google.common.collect.Maps;
import hellfirepvp.modularmachinery.common.tiles.base.MachineComponentTile;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;
import net.minecraft.util.math.Vec3i;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import hellfirepvp.modularmachinery.common.data.Config;
import net.minecraft.block.properties.IProperty;
import hellfirepvp.modularmachinery.common.block.BlockController;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.machine.IOType;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import hellfirepvp.modularmachinery.common.tiles.base.TileEntitySynchronized;
import java.util.HashMap;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.modifier.ModifierReplacement;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentSelectorTag;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import net.minecraft.util.Tuple;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.ActiveMachineRecipe;
import hellfirepvp.modularmachinery.common.util.IOInventory;
import net.minecraft.util.EnumFacing;
import hellfirepvp.modularmachinery.common.machine.TaggedPositionBlockArray;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import hellfirepvp.modularmachinery.common.tiles.base.TileEntityRestrictedTick;

public class TileMachineController extends TileEntityRestrictedTick
{
    public static final int BLUEPRINT_SLOT = 0;
    public static final int ACCELERATOR_SLOT = 1;
    private CraftingStatus craftingStatus;
    private DynamicMachine foundMachine;
    private TaggedPositionBlockArray foundPattern;
    private EnumFacing patternRotation;
    private DynamicMachine.ModifierReplacementMap foundReplacements;
    private IOInventory inventory;
    private ActiveMachineRecipe activeRecipe;
    private List<Tuple<MachineComponent<?>, ComponentSelectorTag>> foundComponents;
    private Map<BlockPos, List<ModifierReplacement>> foundModifiers;
    
    public TileMachineController() {
        this.craftingStatus = CraftingStatus.MISSING_STRUCTURE;
        this.foundMachine = null;
        this.foundPattern = null;
        this.patternRotation = null;
        this.foundReplacements = null;
        this.activeRecipe = null;
        this.foundComponents = Lists.newArrayList();
        this.foundModifiers = new HashMap<BlockPos, List<ModifierReplacement>>();
        (this.inventory = this.buildInventory()).setStackLimit(1, 0);
    }
    
    private IOInventory buildInventory() {
        return new IOInventory(this, new int[0], new int[0]).setMiscSlots(0, 1);
    }
    
    public IOInventory getInventory() {
        return this.inventory;
    }
    
    @Override
    public void doRestrictedTick() {
        if (!this.func_145831_w().field_72995_K) {
            if (this.func_145831_w().func_175676_y(this.func_174877_v()) > 0) {
                return;
            }
            this.checkStructure();
            this.updateComponents();
            if (this.foundMachine != null && this.foundPattern != null && this.patternRotation != null) {
                if (this.activeRecipe == null) {
                    if (this.ticksExisted % 80 == 0) {
                        this.searchAndUpdateRecipe();
                        this.markForUpdate();
                    }
                }
                else {
                    RecipeCraftingContext context = this.foundMachine.createContext(this.activeRecipe, this, this.foundComponents, MiscUtils.flatten(this.foundModifiers.values()));
                    this.craftingStatus = this.activeRecipe.tick(this, context);
                    if (this.activeRecipe.getRecipe().doesCancelRecipeOnPerTickFailure() && !this.craftingStatus.isCrafting()) {
                        this.activeRecipe = null;
                        this.markForUpdate();
                    }
                    else if (this.activeRecipe.isCompleted(this, context) && !context.canStartCrafting(req -> req.getActionType() == IOType.OUTPUT).isFailure()) {
                        this.activeRecipe.complete(context);
                        this.activeRecipe.reset();
                        context = this.foundMachine.createContext(this.activeRecipe, this, this.foundComponents, MiscUtils.flatten(this.foundModifiers.values()));
                        final RecipeCraftingContext.CraftingCheckResult result = context.canStartCrafting();
                        if (result.isFailure()) {
                            this.activeRecipe = null;
                            this.searchAndUpdateRecipe();
                        }
                        else {
                            this.activeRecipe.start(context);
                            this.craftingStatus = CraftingStatus.working();
                        }
                    }
                    this.markForUpdate();
                }
            }
            else {
                this.craftingStatus = CraftingStatus.MISSING_STRUCTURE;
                this.markForUpdate();
            }
        }
    }
    
    private void searchAndUpdateRecipe() {
        final Iterable<MachineRecipe> availableRecipes = RecipeRegistry.getRegistry().getRecipesFor(this.foundMachine);
        MachineRecipe highestValidity = null;
        RecipeCraftingContext.CraftingCheckResult highestValidityResult = null;
        float validity = 0.0f;
        for (final MachineRecipe recipe : availableRecipes) {
            final ActiveMachineRecipe aRecipe = new ActiveMachineRecipe(recipe);
            final RecipeCraftingContext context = this.foundMachine.createContext(aRecipe, this, this.foundComponents, MiscUtils.flatten(this.foundModifiers.values()));
            final RecipeCraftingContext.CraftingCheckResult result = context.canStartCrafting();
            if (!result.isFailure()) {
                (this.activeRecipe = aRecipe).start(context);
                break;
            }
            if (highestValidity != null && (result.getValidity() < 0.5f || result.getValidity() <= validity)) {
                continue;
            }
            highestValidity = recipe;
            highestValidityResult = result;
            validity = result.getValidity();
        }
        if (this.activeRecipe == null) {
            if (highestValidity != null) {
                this.craftingStatus = CraftingStatus.failure((String)Iterables.getFirst((Iterable)highestValidityResult.getUnlocalizedErrorMessages(), (Object)""));
            }
            else {
                this.craftingStatus = CraftingStatus.failure(Type.NO_RECIPE.getUnlocalizedDescription());
            }
        }
        else {
            this.craftingStatus = CraftingStatus.working();
        }
    }
    
    private void checkStructure() {
        if (this.ticksExisted % 20 == 0) {
            if (this.foundMachine != null && this.foundPattern != null && this.patternRotation != null) {
                if (this.foundMachine.requiresBlueprint() && !this.foundMachine.equals(this.getBlueprintMachine())) {
                    this.activeRecipe = null;
                    this.foundMachine = null;
                    this.foundPattern = null;
                    this.patternRotation = null;
                    this.foundReplacements = null;
                    this.craftingStatus = CraftingStatus.MISSING_STRUCTURE;
                    this.markForUpdate();
                }
                else if (!this.foundPattern.matches(this.func_145831_w(), this.func_174877_v(), true, this.foundReplacements)) {
                    this.activeRecipe = null;
                    this.foundMachine = null;
                    this.foundPattern = null;
                    this.patternRotation = null;
                    this.foundReplacements = null;
                    this.craftingStatus = CraftingStatus.MISSING_STRUCTURE;
                    this.markForUpdate();
                }
            }
            if (this.foundMachine == null || this.foundPattern == null || this.patternRotation == null || this.foundReplacements == null) {
                this.foundMachine = null;
                this.foundPattern = null;
                this.patternRotation = null;
                this.foundReplacements = null;
                final DynamicMachine blueprint = this.getBlueprintMachine();
                if (blueprint != null) {
                    if (this.matchesRotation(blueprint.getPattern(), blueprint)) {
                        this.field_145850_b.func_175656_a(this.field_174879_c, BlocksMM.blockController.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)this.patternRotation));
                        this.markForUpdate();
                        if (this.foundMachine.getMachineColor() != Config.machineColor) {
                            this.distributeCasingColor();
                        }
                    }
                }
                else {
                    for (final DynamicMachine machine : MachineRegistry.getRegistry()) {
                        if (machine.requiresBlueprint()) {
                            continue;
                        }
                        if (!this.matchesRotation(machine.getPattern(), machine)) {
                            continue;
                        }
                        this.field_145850_b.func_175656_a(this.field_174879_c, BlocksMM.blockController.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)this.patternRotation));
                        this.markForUpdate();
                        if (this.foundMachine.getMachineColor() != Config.machineColor) {
                            this.distributeCasingColor();
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    private void distributeCasingColor() {
        if (this.foundMachine != null && this.foundPattern != null) {
            final int color = this.foundMachine.getMachineColor();
            this.tryColorize(this.func_174877_v(), color);
            for (final BlockPos pos : this.foundPattern.getPattern().keySet()) {
                this.tryColorize(this.func_174877_v().func_177971_a((Vec3i)pos), color);
            }
        }
    }
    
    private void tryColorize(final BlockPos pos, final int color) {
        final TileEntity te = this.func_145831_w().func_175625_s(pos);
        if (te instanceof TileColorableMachineComponent) {
            ((TileColorableMachineComponent)te).definedColor = color;
            ((TileColorableMachineComponent)te).markForUpdate();
            this.func_145831_w().func_175641_c(pos, this.func_145831_w().func_180495_p(pos).func_177230_c(), 1, 1);
        }
    }
    
    private boolean matchesRotation(TaggedPositionBlockArray pattern, final DynamicMachine machine) {
        EnumFacing face = EnumFacing.NORTH;
        DynamicMachine.ModifierReplacementMap replacements = machine.getModifiersAsMatchingReplacements();
        while (!pattern.matches(this.func_145831_w(), this.func_174877_v(), false, replacements)) {
            face = face.func_176735_f();
            pattern = pattern.rotateYCCW();
            replacements = replacements.rotateYCCW();
            if (face == EnumFacing.NORTH) {
                this.foundPattern = null;
                this.patternRotation = null;
                this.foundMachine = null;
                this.foundReplacements = null;
                return false;
            }
        }
        this.foundPattern = pattern;
        this.patternRotation = face;
        this.foundMachine = machine;
        this.foundReplacements = replacements;
        return true;
    }
    
    private void updateComponents() {
        if (this.foundMachine == null || this.foundPattern == null || this.patternRotation == null || this.foundReplacements == null) {
            this.foundComponents.clear();
            this.foundModifiers.clear();
            this.foundMachine = null;
            this.foundPattern = null;
            this.patternRotation = null;
            this.foundReplacements = null;
            return;
        }
        if (this.ticksExisted % 20 == 0) {
            this.foundComponents = Lists.newArrayList();
            for (final BlockPos potentialPosition : this.foundPattern.getPattern().keySet()) {
                final BlockPos realPos = this.func_174877_v().func_177971_a((Vec3i)potentialPosition);
                final TileEntity te = this.func_145831_w().func_175625_s(realPos);
                if (te instanceof MachineComponentTile) {
                    final ComponentSelectorTag tag = this.foundPattern.getTag(potentialPosition);
                    final MachineComponent<?> component = ((MachineComponentTile)te).provideComponent();
                    if (component == null) {
                        continue;
                    }
                    this.foundComponents.add((Tuple<MachineComponent<?>, ComponentSelectorTag>)new Tuple((Object)component, (Object)tag));
                }
            }
            int rotations = 0;
            for (EnumFacing rot = EnumFacing.NORTH; rot != this.patternRotation; rot = rot.func_176735_f(), ++rotations) {}
            this.foundModifiers = Maps.newHashMap();
            for (final Map.Entry<BlockPos, List<ModifierReplacement>> offsetModifiers : this.foundMachine.getModifiers().entrySet()) {
                BlockPos at = offsetModifiers.getKey();
                for (int i = 0; i < rotations; ++i) {
                    at = new BlockPos(at.func_177952_p(), at.func_177956_o(), -at.func_177958_n());
                }
                final BlockPos realAt = this.func_174877_v().func_177971_a((Vec3i)at);
                for (final ModifierReplacement mod : offsetModifiers.getValue()) {
                    if (mod.getBlockInformation().matches(this.field_145850_b, realAt, false)) {
                        this.foundModifiers.putIfAbsent(offsetModifiers.getKey(), Lists.newArrayList());
                        this.foundModifiers.get(offsetModifiers.getKey()).add(mod);
                    }
                }
            }
        }
    }
    
    public float getCurrentActiveRecipeProgress(final float partial) {
        if (this.activeRecipe == null) {
            return 0.0f;
        }
        final float tick = this.activeRecipe.getTick() + partial;
        final float maxTick = (float)this.activeRecipe.getRecipe().getRecipeTotalTickTime();
        return MathHelper.func_76131_a(tick / maxTick, 0.0f, 1.0f);
    }
    
    public boolean hasActiveRecipe() {
        return this.activeRecipe != null;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    @Nullable
    public DynamicMachine getFoundMachine() {
        return this.foundMachine;
    }
    
    @Nullable
    public DynamicMachine getBlueprintMachine() {
        final ItemStack blueprintSlotted = this.inventory.getStackInSlot(0);
        if (!blueprintSlotted.func_190926_b()) {
            return ItemBlueprint.getAssociatedMachine(blueprintSlotted);
        }
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.inventory;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public CraftingStatus getCraftingStatus() {
        return this.craftingStatus;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        (this.inventory = IOInventory.deserialize(this, compound.func_74775_l("items"))).setStackLimit(1, 0);
        if (compound.func_74764_b("status")) {
            this.craftingStatus = new CraftingStatus(Type.values()[compound.func_74762_e("status")], "");
        }
        else {
            this.craftingStatus = deserialize(compound.func_74775_l("statusTag"));
        }
        if (compound.func_74764_b("machine") && compound.func_74764_b("rotation")) {
            final ResourceLocation rl = new ResourceLocation(compound.func_74779_i("machine"));
            final DynamicMachine machine = MachineRegistry.getRegistry().getMachine(rl);
            if (machine == null) {
                ModularMachinery.log.info("Couldn't find machine named " + rl.toString() + " for controller at " + this.func_174877_v().toString());
                this.foundMachine = null;
                this.foundPattern = null;
                this.patternRotation = null;
                this.foundReplacements = null;
            }
            else {
                final EnumFacing rot = EnumFacing.func_176731_b(compound.func_74762_e("rotation"));
                EnumFacing offset = EnumFacing.NORTH;
                TaggedPositionBlockArray pattern = machine.getPattern();
                DynamicMachine.ModifierReplacementMap replacements = machine.getModifiersAsMatchingReplacements();
                while (offset != rot) {
                    replacements = replacements.rotateYCCW();
                    pattern = pattern.rotateYCCW();
                    offset = offset.func_176746_e();
                }
                this.patternRotation = rot;
                this.foundPattern = pattern;
                this.foundMachine = machine;
                this.foundReplacements = replacements;
                if (compound.func_74764_b("modifierOffsets")) {
                    final NBTTagList list = compound.func_150295_c("modifierOffsets", 10);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final NBTTagCompound posTag = list.func_150305_b(i);
                        final BlockPos modOffset = NBTUtil.func_186861_c(posTag.func_74775_l("position"));
                        final IBlockState state = NBTHelper.getBlockState(posTag, "state");
                        if (state != null) {
                            for (final ModifierReplacement mod : this.foundMachine.getModifiers().getOrDefault(modOffset, Lists.newArrayList())) {
                                if (mod.getBlockInformation().matchesState(state)) {
                                    this.foundModifiers.putIfAbsent(modOffset, Lists.newArrayList());
                                    this.foundModifiers.get(modOffset).add(mod);
                                }
                            }
                        }
                    }
                }
            }
        }
        else {
            this.foundMachine = null;
            this.foundPattern = null;
            this.patternRotation = null;
            this.foundReplacements = null;
        }
        if (compound.func_74764_b("activeRecipe")) {
            final NBTTagCompound tag = compound.func_74775_l("activeRecipe");
            final ActiveMachineRecipe recipe = new ActiveMachineRecipe(tag);
            if (recipe.getRecipe() == null) {
                ModularMachinery.log.info("Couldn't find recipe named " + tag.func_74779_i("recipeName") + " for controller at " + this.func_174877_v().toString());
                this.activeRecipe = null;
            }
            else {
                this.activeRecipe = recipe;
            }
        }
        else {
            this.activeRecipe = null;
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74782_a("items", (NBTBase)this.inventory.writeNBT());
        compound.func_74782_a("statusTag", (NBTBase)this.craftingStatus.serialize());
        if (this.foundMachine != null && this.patternRotation != null) {
            compound.func_74778_a("machine", this.foundMachine.getRegistryName().toString());
            compound.func_74768_a("rotation", this.patternRotation.func_176736_b());
            final NBTTagList listModifierOffsets = new NBTTagList();
            for (final BlockPos offset : this.foundModifiers.keySet()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74782_a("position", (NBTBase)NBTUtil.func_186859_a(offset));
                NBTHelper.setBlockState(tag, "state", this.field_145850_b.func_180495_p(this.func_174877_v().func_177971_a((Vec3i)offset)));
                listModifierOffsets.func_74742_a((NBTBase)tag);
            }
            compound.func_74782_a("modifierOffsets", (NBTBase)listModifierOffsets);
        }
        if (this.activeRecipe != null) {
            compound.func_74782_a("activeRecipe", (NBTBase)this.activeRecipe.serialize());
        }
    }
    
    public static class CraftingStatus
    {
        private static final CraftingStatus SUCCESS;
        private static final CraftingStatus MISSING_STRUCTURE;
        private final Type status;
        private final String unlocMessage;
        
        private CraftingStatus(final Type status, final String unlocMessage) {
            this.status = status;
            this.unlocMessage = unlocMessage;
        }
        
        public Type getStatus() {
            return this.status;
        }
        
        public String getUnlocMessage() {
            return this.unlocMessage.isEmpty() ? this.status.getUnlocalizedDescription() : this.unlocMessage;
        }
        
        public boolean isCrafting() {
            return this.status == Type.CRAFTING;
        }
        
        public static CraftingStatus working() {
            return CraftingStatus.SUCCESS;
        }
        
        public static CraftingStatus failure(final String unlocMessage) {
            return new CraftingStatus(Type.NO_RECIPE, unlocMessage);
        }
        
        private NBTTagCompound serialize() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("type", this.status.ordinal());
            tag.func_74778_a("message", this.unlocMessage);
            return tag;
        }
        
        private static CraftingStatus deserialize(final NBTTagCompound tag) {
            final Type type = Type.values()[tag.func_74762_e("type")];
            final String unlocMessage = tag.func_74779_i("message");
            return new CraftingStatus(type, unlocMessage);
        }
        
        static {
            SUCCESS = new CraftingStatus(Type.CRAFTING, "");
            MISSING_STRUCTURE = new CraftingStatus(Type.MISSING_STRUCTURE, "");
        }
    }
    
    public enum Type
    {
        MISSING_STRUCTURE, 
        NO_RECIPE, 
        CRAFTING;
        
        public String getUnlocalizedDescription() {
            return "gui.controller.status." + this.name().toLowerCase();
        }
    }
}
