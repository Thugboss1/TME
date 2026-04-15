// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.tile;

import net.minecraft.inventory.Container;
import thelm.packageddraconic.client.gui.GuiFusionCrafter;
import thelm.packageddraconic.container.ContainerFusionCrafter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import thelm.packagedauto.tile.TileUnpackager;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Objects;
import java.util.function.Function;
import thelm.packageddraconic.packet.PacketSyncCrafter;
import java.util.function.Predicate;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.minecraft.util.EnumFacing;
import com.google.common.primitives.Ints;
import net.minecraft.util.math.Vec3i;
import com.google.common.collect.Streams;
import com.google.common.collect.Iterables;
import net.minecraft.client.audio.SoundHandler;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.client.audio.ISound;
import thelm.packageddraconic.client.sound.FusionCrafterRotationSound;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.Arrays;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.Loader;
import thelm.packagedauto.energy.EnergyStorage;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packageddraconic.inventory.InventoryFusionCrafter;
import java.util.ArrayList;
import thelm.packageddraconic.integration.appeng.networking.HostHelperTileFusionCrafter;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import thelm.packageddraconic.recipe.IRecipeInfoFusion;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerFusionCrafting;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import net.minecraftforge.fml.common.Optional;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import thelm.packagedauto.api.IPackageCraftingMachine;
import net.minecraft.util.ITickable;
import thelm.packagedauto.tile.TileBase;

@Optional.InterfaceList({ @Optional.Interface(iface = "appeng.api.networking.IGridHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.security.IActionHost", modid = "appliedenergistics2") })
public class TileFusionCrafter extends TileBase implements ITickable, IPackageCraftingMachine, IFusionCraftingInventory, IGridHost, IActionHost
{
    public static int energyCapacity;
    public static int energyUsage;
    public static boolean drawMEEnergy;
    public IFusionRecipe effectRecipe;
    @SideOnly(Side.CLIENT)
    public LinkedList<EffectTrackerFusionCrafting> effects;
    public double effectRotation;
    public boolean allLocked;
    public int[] requiredInjectors;
    public boolean isWorking;
    public short progress;
    public int minTier;
    public IRecipeInfoFusion currentRecipe;
    public List<BlockPos> injectors;
    public HostHelperTileFusionCrafter hostHelper;
    
    public TileFusionCrafter() {
        this.requiredInjectors = new int[] { 0, 0, 0, 0 };
        this.isWorking = false;
        this.progress = 0;
        this.minTier = -1;
        this.injectors = new ArrayList<BlockPos>();
        this.setInventory((InventoryTileBase)new InventoryFusionCrafter(this));
        this.setEnergyStorage(new EnergyStorage((TileBase)this, TileFusionCrafter.energyCapacity));
        if (Loader.isModLoaded("appliedenergistics2")) {
            this.hostHelper = new HostHelperTileFusionCrafter(this);
        }
    }
    
    protected String getLocalizedName() {
        return I18n.func_74838_a("tile.packageddraconic.fusion_crafter.name");
    }
    
    public ITextComponent getMessage() {
        if (this.isWorking) {
            return null;
        }
        final ITextComponent message = (ITextComponent)new TextComponentTranslation("tile.packageddraconic.fusion_crafter.injectors.usable", new Object[0]);
        final ITextComponent usable = (ITextComponent)new TextComponentString(" ");
        int i;
        for (i = 0; i <= 3; ++i) {
            final int usableInjectors = this.getEmptyInjectorsForTier(i).size();
            if (usableInjectors > 0) {
                if (!usable.func_150253_a().isEmpty()) {
                    usable.func_150258_a(", ");
                }
                usable.func_150257_a((ITextComponent)new TextComponentTranslation("tile.packageddraconic.fusion_crafter.injectors." + i, new Object[] { usableInjectors }));
            }
        }
        if (usable.func_150253_a().isEmpty()) {
            message.func_150258_a(" 0");
        }
        else {
            message.func_150258_a("\n");
            message.func_150257_a(usable);
        }
        if (Arrays.stream(this.requiredInjectors).anyMatch(i -> i > 0)) {
            message.func_150258_a("\n");
            message.func_150257_a((ITextComponent)new TextComponentTranslation("tile.packageddraconic.fusion_crafter.injectors.required", new Object[0]));
            final int[] actualRequiredInjectors = { this.requiredInjectors[0] - this.requiredInjectors[1] - this.requiredInjectors[2] - this.requiredInjectors[3], this.requiredInjectors[1] - this.requiredInjectors[2] - this.requiredInjectors[3], this.requiredInjectors[2] - this.requiredInjectors[3], this.requiredInjectors[3] };
            final ITextComponent required = (ITextComponent)new TextComponentString(" ");
            for (int j = 0; j <= 3; ++j) {
                final int requiredInjectors = actualRequiredInjectors[j];
                if (requiredInjectors > 0) {
                    if (!required.func_150253_a().isEmpty()) {
                        required.func_150258_a(", ");
                    }
                    required.func_150257_a((ITextComponent)new TextComponentTranslation("tile.packageddraconic.fusion_crafter.injectors." + j, new Object[] { requiredInjectors }));
                }
            }
            message.func_150258_a("\n");
            message.func_150257_a(required);
        }
        return message;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.isWorking) {
                this.tickProcess();
                if (this.progress >= 2000) {
                    this.finishProcess();
                    if (this.hostHelper != null && this.hostHelper.isActive()) {
                        this.hostHelper.ejectItem();
                    }
                    else {
                        this.ejectItems();
                    }
                }
            }
            this.chargeEnergy();
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                if (this.hostHelper != null && this.hostHelper.isActive()) {
                    this.hostHelper.ejectItem();
                    if (TileFusionCrafter.drawMEEnergy) {
                        this.hostHelper.chargeEnergy();
                    }
                }
                else {
                    this.ejectItems();
                }
            }
        }
        else {
            this.clientTick();
        }
    }
    
    @SideOnly(Side.CLIENT)
    protected void clientTick() {
        if (this.effects == null) {
            if (this.isWorking) {
                this.initializeEffects();
                this.effectRotation = 0.0;
                this.allLocked = false;
            }
            return;
        }
        double distFromCore = 1.2;
        if (this.progress > 1600) {
            distFromCore *= 1.0 - (this.progress - 1600) / 400.0;
        }
        if (this.allLocked) {
            this.effectRotation -= Math.min((this.progress - 1100) / 900.0 * 0.8, 0.5);
            if (this.effectRotation > 0.0) {
                this.effectRotation = 0.0;
            }
        }
        int index = 0;
        final int count = this.effects.size();
        boolean flag = true;
        final boolean isMoving = this.progress > 1000;
        for (final EffectTrackerFusionCrafting effect : this.effects) {
            effect.onUpdate(isMoving);
            if (!effect.positionLocked) {
                flag = false;
            }
            if (isMoving) {
                effect.scale = 0.7f + (float)(distFromCore / 1.2) * 0.3f;
                final EffectTrackerFusionCrafting effectTrackerFusionCrafting = effect;
                final EffectTrackerFusionCrafting effectTrackerFusionCrafting2 = effect;
                final float n = (float)(distFromCore - 0.2);
                effectTrackerFusionCrafting2.blue = n;
                effectTrackerFusionCrafting.green = n;
                effect.red = 1.0f - (float)(distFromCore - 0.2);
            }
            final double indexPos = index / (double)count;
            final double offset = indexPos * 3.141592653589793 * 2.0;
            final double offsetX = Math.sin(this.effectRotation + offset) * distFromCore;
            final double offsetZ = Math.cos(this.effectRotation + offset) * distFromCore;
            final double mix = this.effectRotation / 5.0;
            final double xAdditive = offsetX * Math.sin(-mix);
            final double zAdditive = offsetZ * Math.cos(-mix);
            final double offsetY = (xAdditive + zAdditive) * 0.2 * distFromCore / 1.2;
            effect.circlePosition.set(this.field_174879_c.func_177958_n() + 0.5 + offsetX, this.field_174879_c.func_177956_o() + 0.5 + offsetY, this.field_174879_c.func_177952_p() + 0.5 + offsetZ);
            ++index;
        }
        final SoundHandler soundManager = FMLClientHandler.instance().getClient().func_147118_V();
        if (!this.allLocked && flag) {
            soundManager.func_147682_a((ISound)new FusionCrafterRotationSound(this));
        }
        this.allLocked = flag;
        if (!this.isWorking) {
            for (int i = 0; i < 100; ++i) {
                BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new EffectTrackerFusionCrafting.SubParticle(this.field_145850_b, new Vec3D(this.field_174879_c).add(0.5, 0.5, 0.5)));
            }
            this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 2.0f, 1.0f, false);
            this.effects = null;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void initializeEffects() {
        this.injectors.clear();
        final int range = 16;
        Streams.stream(Iterables.concat(BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-range, -1, -1), this.field_174879_c.func_177982_a(range, 1, 1)), BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, -range, -1), this.field_174879_c.func_177982_a(1, range, 1)), BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, -1, -range), this.field_174879_c.func_177982_a(1, 1, range)))).forEach(checkPos -> {
            final TileEntity tile = this.field_145850_b.func_175625_s((BlockPos)checkPos);
            if (tile instanceof TileMarkedInjector) {
                final TileMarkedInjector injector2 = (TileMarkedInjector)tile;
                final Vec3i dirVec = (Vec3i)checkPos.func_177973_b((Vec3i)this.field_174879_c);
                final int dist = Ints.max(new int[] { Math.abs(dirVec.func_177958_n()), Math.abs(dirVec.func_177956_o()), Math.abs(dirVec.func_177952_p()) });
                if (dist >= 2 && EnumFacing.func_176737_a((float)dirVec.func_177958_n(), (float)dirVec.func_177956_o(), (float)dirVec.func_177952_p()) == injector2.getDirection().func_176734_d() && injector2.setCraftingInventory((IFusionCraftingInventory)this)) {
                    final EnumFacing facing = injector2.getDirection();
                    BlockPos.func_177980_a(checkPos.func_177972_a(facing), checkPos.func_177967_a(facing, distanceInDirection((BlockPos)checkPos, this.field_174879_c, facing) - 1)).iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final BlockPos bp = iterator2.next();
                        if (!this.field_145850_b.func_175623_d(bp) && (this.field_145850_b.func_180495_p(bp).func_185917_h() || this.field_145850_b.func_175625_s(bp) instanceof TileMarkedInjector)) {
                            injector2.setCraftingInventory(null);
                            return;
                        }
                    }
                    this.injectors.add(checkPos.func_185334_h());
                }
            }
            return;
        });
        this.effectRecipe = RecipeManager.FUSION_REGISTRY.findRecipe((IFusionCraftingInventory)this, this.field_145850_b, this.field_174879_c);
        if (this.effectRecipe == null) {
            this.effects = null;
            return;
        }
        this.effects = new LinkedList<EffectTrackerFusionCrafting>();
        for (final ICraftingInjector injector : this.getInjectors()) {
            if (injector.getStackInPedestal().func_190926_b()) {
                continue;
            }
            injector.setCraftingInventory((IFusionCraftingInventory)this);
            final Vec3D spawn = new Vec3D(((TileEntity)injector).func_174877_v());
            spawn.add(0.5 + injector.getDirection().func_82601_c() * 0.45, 0.5 + injector.getDirection().func_96559_d() * 0.45, 0.5 + injector.getDirection().func_82599_e() * 0.45);
            this.effects.add(new EffectTrackerFusionCrafting(this.field_145850_b, spawn, new Vec3D(this.field_174879_c), (IFusionCraftingInventory)this, this.effectRecipe.getRecipeIngredients().size()));
        }
    }
    
    public boolean acceptPackage(final IRecipeInfo recipeInfo, final List<ItemStack> stacks, final EnumFacing facing) {
        if (!this.isBusy() && recipeInfo instanceof IRecipeInfoFusion) {
            final IRecipeInfoFusion recipe = (IRecipeInfoFusion)recipeInfo;
            final int tier = recipe.getTierRequired();
            final List<ItemStack> injectorInputs = recipe.getInjectorInputs();
            final List<BlockPos> emptyInjectors = this.getEmptyInjectors(tier);
            this.requiredInjectors[tier] = Math.max(this.requiredInjectors[tier], injectorInputs.size());
            if (emptyInjectors.size() >= injectorInputs.size()) {
                this.injectors.clear();
                this.injectors.addAll(emptyInjectors.subList(0, injectorInputs.size()));
                this.currentRecipe = recipe;
                this.isWorking = true;
                this.inventory.func_70299_a(0, recipe.getCoreInput().func_77946_l());
                final List<ICraftingInjector> craftInjectors = this.getInjectors();
                for (int i = 0; i < craftInjectors.size(); ++i) {
                    final ICraftingInjector injector = craftInjectors.get(i);
                    injector.setStackInPedestal(injectorInputs.get(i).func_77946_l());
                    injector.setCraftingInventory((IFusionCraftingInventory)this);
                }
                if (!recipe.getRecipe().matches((IFusionCraftingInventory)this, this.field_145850_b, this.field_174879_c) || !"true".equals(recipe.getRecipe().canCraft((IFusionCraftingInventory)this, this.field_145850_b, this.field_174879_c))) {
                    this.injectors.clear();
                    this.currentRecipe = null;
                    this.isWorking = false;
                    this.inventory.func_70299_a(0, ItemStack.field_190927_a);
                    for (int i = 0; i < craftInjectors.size(); ++i) {
                        final ICraftingInjector injector = craftInjectors.get(i);
                        injector.setStackInPedestal(ItemStack.field_190927_a);
                        injector.setCraftingInventory((IFusionCraftingInventory)null);
                    }
                    return false;
                }
                this.syncTile(false);
                this.func_70296_d();
                return true;
            }
        }
        return false;
    }
    
    public boolean isBusy() {
        return this.isWorking || !this.inventory.stacks.subList(0, 2).stream().allMatch(ItemStack::func_190926_b);
    }
    
    protected void tickProcess() {
        final List<ICraftingInjector> craftInjectors = this.getInjectors();
        if (craftInjectors.size() != this.injectors.size()) {
            this.endProcess();
        }
        else {
            PacketSyncCrafter.sync(this);
            final long totalCharge = this.getInjectors().stream().mapToLong(c -> c.getInjectorCharge()).sum();
            final long averageCharge = totalCharge / this.injectors.size();
            final double percentage = averageCharge / (double)this.currentRecipe.getEnergyRequired();
            if (percentage <= 1.0 && this.progress < 1000) {
                this.progress = (short)(percentage * 1000.0);
                if (this.progress == 0 && percentage > 0.0) {
                    this.progress = 1;
                }
            }
            else if (this.progress < 2000 && this.energyStorage.extractEnergy(TileFusionCrafter.energyUsage, true) == TileFusionCrafter.energyUsage) {
                this.energyStorage.extractEnergy(TileFusionCrafter.energyUsage, false);
                if (this.minTier == -1) {
                    this.minTier = craftInjectors.stream().mapToInt(c -> c.getPedestalTier()).min().orElse(-1);
                }
                this.progress += (short)(2 + Math.max(0, this.minTier * 2 - 1));
            }
        }
    }
    
    protected void finishProcess() {
        if (this.currentRecipe == null) {
            this.endProcess();
            return;
        }
        if (this.injectors.stream().map((Function<? super Object, ?>)this.field_145850_b::func_175625_s).anyMatch(tile -> !(tile instanceof TileMarkedInjector) || tile.func_145837_r())) {
            this.endProcess();
            return;
        }
        this.currentRecipe.getRecipe().craft((IFusionCraftingInventory)this, this.field_145850_b, this.field_174879_c);
        for (final ICraftingInjector injector : this.getInjectors()) {
            injector.onCraft();
        }
        this.endProcess();
    }
    
    public void endProcess() {
        this.progress = 0;
        this.getInjectors().stream().forEach(tile -> ((TileMarkedInjector)tile).ejectItem());
        this.injectors.clear();
        this.isWorking = false;
        this.minTier = -1;
        this.currentRecipe = null;
        this.syncTile(false);
        this.func_70296_d();
    }
    
    protected List<BlockPos> getEmptyInjectors(final int minTier) {
        final List<BlockPos> positions = new ArrayList<BlockPos>();
        for (int i = 3; i >= minTier; --i) {
            positions.addAll(this.getEmptyInjectorsForTier(i));
        }
        return positions;
    }
    
    protected List<BlockPos> getEmptyInjectorsForTier(final int tier) {
        final int range = 16;
        return Streams.stream(Iterables.concat(BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-range, -1, -1), this.field_174879_c.func_177982_a(range, 1, 1)), BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, -range, -1), this.field_174879_c.func_177982_a(1, range, 1)), BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, -1, -range), this.field_174879_c.func_177982_a(1, 1, range)))).map(checkPos -> {
            final TileEntity tile = this.field_145850_b.func_175625_s((BlockPos)checkPos);
            if (tile instanceof TileMarkedInjector) {
                final TileMarkedInjector injector = (TileMarkedInjector)tile;
                final Vec3i dirVec = (Vec3i)checkPos.func_177973_b((Vec3i)this.field_174879_c);
                final int dist = Ints.max(new int[] { Math.abs(dirVec.func_177958_n()), Math.abs(dirVec.func_177956_o()), Math.abs(dirVec.func_177952_p()) });
                if (dist >= 2 && injector.getPedestalTier() == tier && injector.getStackInPedestal().func_190926_b() && EnumFacing.func_176737_a((float)dirVec.func_177958_n(), (float)dirVec.func_177956_o(), (float)dirVec.func_177952_p()) == injector.getDirection().func_176734_d()) {
                    final EnumFacing facing = injector.getDirection();
                    BlockPos.func_177980_a(checkPos.func_177972_a(facing), checkPos.func_177967_a(facing, distanceInDirection((BlockPos)checkPos, this.field_174879_c, facing) - 1)).iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final BlockPos bp = iterator.next();
                        if (!this.field_145850_b.func_175623_d(bp) && (this.field_145850_b.func_180495_p(bp).func_185917_h() || this.field_145850_b.func_175625_s(bp) instanceof TileMarkedInjector)) {
                            return null;
                        }
                    }
                    return checkPos.func_185334_h();
                }
            }
            return null;
        }).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<BlockPos>>)Collectors.toList());
    }
    
    public List<ICraftingInjector> getInjectors() {
        return this.injectors.stream().map((Function<? super Object, ?>)this.field_145850_b::func_175625_s).filter(tile -> tile instanceof TileMarkedInjector && !tile.func_145837_r()).map(tile -> (ICraftingInjector)tile).collect((Collector<? super Object, ?, List<ICraftingInjector>>)Collectors.toList());
    }
    
    public static int distanceInDirection(final BlockPos fromPos, final BlockPos toPos, final EnumFacing direction) {
        switch (direction) {
            case DOWN: {
                return fromPos.func_177956_o() - toPos.func_177956_o();
            }
            case UP: {
                return toPos.func_177956_o() - fromPos.func_177956_o();
            }
            case NORTH: {
                return fromPos.func_177952_p() - toPos.func_177952_p();
            }
            case SOUTH: {
                return toPos.func_177952_p() - fromPos.func_177952_p();
            }
            case WEST: {
                return fromPos.func_177958_n() - toPos.func_177958_n();
            }
            case EAST: {
                return toPos.func_177958_n() - fromPos.func_177958_n();
            }
            default: {
                return 0;
            }
        }
    }
    
    protected void ejectItems() {
        final int endIndex = this.isWorking ? 1 : 0;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tile != null && !(tile instanceof TileUnpackager) && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
                final IItemHandler itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                for (int i = 1; i >= endIndex; --i) {
                    final ItemStack stack = this.inventory.func_70301_a(i);
                    if (!stack.func_190926_b()) {
                        final ItemStack stackRem = ItemHandlerHelper.insertItem(itemHandler, stack, false);
                        this.inventory.func_70299_a(i, stackRem);
                    }
                }
            }
        }
    }
    
    protected void chargeEnergy() {
        final ItemStack energyStack = this.inventory.func_70301_a(2);
        if (energyStack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final int energyRequest = Math.min(this.energyStorage.getMaxReceive(), this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored());
            this.energyStorage.receiveEnergy(((IEnergyStorage)energyStack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).extractEnergy(energyRequest, false), false);
            if (energyStack.func_190916_E() <= 0) {
                this.inventory.func_70299_a(2, ItemStack.field_190927_a);
            }
        }
    }
    
    public ItemStack getStackInCore(final int slot) {
        return this.inventory.func_70301_a(slot);
    }
    
    public void setStackInCore(final int slot, final ItemStack stack) {
        this.inventory.func_70299_a(slot, stack);
    }
    
    public long getIngredientEnergyCost() {
        return (this.currentRecipe == null) ? 0L : this.currentRecipe.getEnergyRequired();
    }
    
    public boolean craftingInProgress() {
        return this.isWorking;
    }
    
    public int getCraftingStage() {
        return this.progress;
    }
    
    public int getComparatorSignal() {
        if (this.isWorking) {
            return 1;
        }
        if (!this.inventory.stacks.subList(0, 2).stream().allMatch(ItemStack::func_190926_b)) {
            return 15;
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c.func_177982_a(-16, -16, -16), this.field_174879_c.func_177982_a(17, 17, 17));
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (this.hostHelper != null) {
            this.hostHelper.invalidate();
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (this.hostHelper != null) {
            this.hostHelper.invalidate();
        }
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public IGridNode getGridNode(final AEPartLocation dir) {
        return this.getActionableNode();
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void securityBreak() {
        this.field_145850_b.func_175655_b(this.field_174879_c, true);
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public IGridNode getActionableNode() {
        return this.hostHelper.getNode();
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.progress = nbt.func_74765_d("Progress");
        this.currentRecipe = null;
        if (nbt.func_74764_b("Recipe")) {
            final NBTTagCompound tag = nbt.func_74775_l("Recipe");
            final IRecipeInfo recipe = MiscUtil.readRecipeFromNBT(tag);
            if (recipe instanceof IRecipeInfoFusion) {
                this.currentRecipe = (IRecipeInfoFusion)recipe;
            }
            this.injectors.clear();
            final NBTTagList injectorsTag = nbt.func_150295_c("Injectors", 11);
            for (int i = 0; i < injectorsTag.func_74745_c(); ++i) {
                final int[] posArray = injectorsTag.func_150306_c(i);
                final BlockPos pos = new BlockPos(posArray[0], posArray[1], posArray[2]);
                this.injectors.add(pos);
            }
        }
        if (this.hostHelper != null) {
            this.hostHelper.readFromNBT(nbt);
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74777_a("Progress", this.progress);
        if (this.currentRecipe != null) {
            final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), (IRecipeInfo)this.currentRecipe);
            nbt.func_74782_a("Recipe", (NBTBase)tag);
            final NBTTagList injectorsTag = new NBTTagList();
            this.injectors.stream().map(pos -> new int[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() }).forEach(arr -> injectorsTag.func_74742_a((NBTBase)new NBTTagIntArray(arr)));
            nbt.func_74782_a("Injectors", (NBTBase)injectorsTag);
        }
        if (this.hostHelper != null) {
            this.hostHelper.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public void readSyncNBT(final NBTTagCompound nbt) {
        super.readSyncNBT(nbt);
        this.isWorking = nbt.func_74767_n("Working");
        this.inventory.readFromNBT(nbt);
    }
    
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbt) {
        super.writeSyncNBT(nbt);
        nbt.func_74757_a("Working", this.isWorking);
        this.inventory.writeToNBT(nbt);
        return nbt;
    }
    
    public int getScaledEnergy(final int scale) {
        if (this.energyStorage.getMaxEnergyStored() <= 0) {
            return 0;
        }
        return scale * this.energyStorage.getEnergyStored() / this.energyStorage.getMaxEnergyStored();
    }
    
    public int getScaledProgress(final int scale) {
        if (this.progress <= 0) {
            return 0;
        }
        return scale * this.progress / 2000;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return (GuiContainer)new GuiFusionCrafter(new ContainerFusionCrafter(player.field_71071_by, this));
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return (Container)new ContainerFusionCrafter(player.field_71071_by, this);
    }
    
    static {
        TileFusionCrafter.energyCapacity = 5000;
        TileFusionCrafter.energyUsage = 5;
        TileFusionCrafter.drawMEEnergy = true;
    }
}
