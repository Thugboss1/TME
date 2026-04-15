// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.apiculture.network.packets.PacketBeeLogicActive;
import forestry.core.utils.NetworkUtil;
import forestry.apiculture.network.packets.PacketBeeLogicActiveEntity;
import net.minecraft.entity.Entity;
import forestry.api.apiculture.IApiaristTracker;
import java.util.ArrayList;
import forestry.api.genetics.ISpeciesType;
import java.util.Collections;
import forestry.core.utils.Log;
import net.minecraft.item.Item;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.world.World;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Set;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.api.core.IErrorLogic;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.apiculture.BeeManager;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBee;
import net.minecraft.item.ItemStack;
import java.util.Stack;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeekeepingLogic;

public class BeekeepingLogic implements IBeekeepingLogic
{
    private static final int totalBreedingTime = 100;
    private final IBeeHousing housing;
    private final IBeeModifier beeModifier;
    private final IBeeListener beeListener;
    private int beeProgress;
    private int beeProgressMax;
    private int queenWorkCycleThrottle;
    private IEffectData[] effectData;
    private final Stack<ItemStack> spawn;
    private final HasFlowersCache hasFlowersCache;
    private final QueenCanWorkCache queenCanWorkCache;
    private final PollenHandler pollenHandler;
    private boolean active;
    @Nullable
    private IBee queen;
    private ItemStack queenStack;
    
    public BeekeepingLogic(final IBeeHousing housing) {
        this.effectData = new IEffectData[2];
        this.spawn = new Stack<ItemStack>();
        this.hasFlowersCache = new HasFlowersCache();
        this.queenCanWorkCache = new QueenCanWorkCache();
        this.pollenHandler = new PollenHandler();
        this.queenStack = ItemStack.field_190927_a;
        this.housing = housing;
        this.beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        this.beeListener = BeeManager.beeRoot.createBeeHousingListener(housing);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.beeProgress = nbttagcompound.func_74762_e("BreedingTime");
        this.queenWorkCycleThrottle = nbttagcompound.func_74762_e("Throttle");
        if (nbttagcompound.func_74764_b("queen")) {
            final NBTTagCompound queenNBT = nbttagcompound.func_74775_l("queen");
            this.queenStack = new ItemStack(queenNBT);
            this.queen = BeeManager.beeRoot.getMember(this.queenStack);
        }
        this.setActive(nbttagcompound.func_74767_n("Active"));
        this.hasFlowersCache.readFromNBT(nbttagcompound);
        final NBTTagList nbttaglist = nbttagcompound.func_150295_c("Offspring", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            this.spawn.add(new ItemStack(nbttaglist.func_150305_b(i)));
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("BreedingTime", this.beeProgress);
        nbttagcompound.func_74768_a("Throttle", this.queenWorkCycleThrottle);
        if (!this.queenStack.func_190926_b()) {
            final NBTTagCompound queenNBT = new NBTTagCompound();
            this.queenStack.func_77955_b(queenNBT);
            nbttagcompound.func_74782_a("queen", (NBTBase)queenNBT);
        }
        nbttagcompound.func_74757_a("Active", this.active);
        this.hasFlowersCache.writeToNBT(nbttagcompound);
        final Stack<ItemStack> spawnCopy = new Stack<ItemStack>();
        spawnCopy.addAll((Collection<?>)this.spawn);
        final NBTTagList nbttaglist = new NBTTagList();
        while (!spawnCopy.isEmpty()) {
            final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
            spawnCopy.pop().func_77955_b(nbttagcompound2);
            nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
        }
        nbttagcompound.func_74782_a("Offspring", (NBTBase)nbttaglist);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBuffer data) {
        data.writeBoolean(this.active);
        if (this.active) {
            data.func_150788_a(this.queenStack);
            this.hasFlowersCache.writeData(data);
        }
    }
    
    @Override
    public void readData(final PacketBuffer data) throws IOException {
        final boolean active = data.readBoolean();
        this.setActive(active);
        if (active) {
            this.queenStack = data.func_150791_c();
            this.queen = BeeManager.beeRoot.getMember(this.queenStack);
            this.hasFlowersCache.readData(data);
        }
    }
    
    private void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        this.syncToClient();
    }
    
    @Override
    public boolean canWork() {
        final IErrorLogic errorLogic = this.housing.getErrorLogic();
        errorLogic.clearErrors();
        final IBeeHousingInventory beeInventory = this.housing.getBeeInventory();
        final boolean hasSpace = addPendingProducts(beeInventory, this.spawn);
        errorLogic.setCondition(!hasSpace, EnumErrorCode.NO_SPACE_INVENTORY);
        ItemStack queenStack = beeInventory.getQueen();
        final EnumBeeType beeType = BeeManager.beeRoot.getType(queenStack);
        if (beeType == EnumBeeType.PRINCESS) {
            final boolean hasDrone = BeeManager.beeRoot.isDrone(beeInventory.getDrone());
            errorLogic.setCondition(!hasDrone, EnumErrorCode.NO_DRONE);
            this.setActive(false);
            return !errorLogic.hasErrors();
        }
        if (beeType == EnumBeeType.QUEEN) {
            if (!isQueenAlive(queenStack)) {
                final IBee dyingQueen = BeeManager.beeRoot.getMember(queenStack);
                final Collection<ItemStack> spawned = killQueen(dyingQueen, this.housing, this.beeListener);
                this.spawn.addAll((Collection<?>)spawned);
                queenStack = ItemStack.field_190927_a;
            }
        }
        else {
            queenStack = ItemStack.field_190927_a;
        }
        if (this.queenStack != queenStack) {
            if (!queenStack.func_190926_b()) {
                this.queen = BeeManager.beeRoot.getMember(queenStack);
                if (this.queen != null) {
                    this.hasFlowersCache.onNewQueen(this.queen, this.housing);
                }
            }
            else {
                this.queen = null;
            }
            this.queenStack = queenStack;
            this.queenCanWorkCache.clear();
        }
        if (errorLogic.setCondition(this.queen == null, EnumErrorCode.NO_QUEEN)) {
            this.setActive(false);
            this.beeProgress = 0;
            return false;
        }
        final Set<IErrorState> queenErrors = this.queenCanWorkCache.queenCanWork(this.queen, this.housing);
        for (final IErrorState errorState : queenErrors) {
            errorLogic.setCondition(true, errorState);
        }
        this.hasFlowersCache.update(this.queen, this.housing);
        final boolean hasFlowers = this.hasFlowersCache.hasFlowers();
        final boolean flowerCacheNeedsSync = this.hasFlowersCache.needsSync();
        errorLogic.setCondition(!hasFlowers, EnumErrorCode.NO_FLOWER);
        final boolean canWork = !errorLogic.hasErrors();
        if (this.active != canWork) {
            this.setActive(canWork);
        }
        else if (flowerCacheNeedsSync) {
            this.syncToClient();
        }
        return canWork;
    }
    
    @Override
    public void doWork() {
        final IBeeHousingInventory beeInventory = this.housing.getBeeInventory();
        final ItemStack queenStack = beeInventory.getQueen();
        final EnumBeeType beeType = BeeManager.beeRoot.getType(queenStack);
        if (beeType == EnumBeeType.PRINCESS) {
            this.tickBreed();
        }
        else if (beeType == EnumBeeType.QUEEN) {
            this.queenWorkTick(this.queen, queenStack);
        }
    }
    
    @Override
    public void clearCachedValues() {
        if (!this.housing.getWorldObj().field_72995_K) {
            this.queenCanWorkCache.clear();
            this.canWork();
            if (this.queen != null) {
                this.hasFlowersCache.forceLookForFlowers(this.queen, this.housing);
            }
        }
    }
    
    private void queenWorkTick(@Nullable final IBee queen, final ItemStack queenStack) {
        if (queen == null) {
            this.beeProgress = 0;
            this.beeProgressMax = 0;
            return;
        }
        this.effectData = queen.doEffect(this.effectData, this.housing);
        ++this.queenWorkCycleThrottle;
        if (this.queenWorkCycleThrottle >= ModuleApiculture.ticksPerBeeWorkCycle) {
            this.queenWorkCycleThrottle = 0;
            doProduction(queen, this.housing, this.beeListener);
            final World world = this.housing.getWorldObj();
            final List<IBlockState> flowers = this.hasFlowersCache.getFlowers(world);
            if (flowers.size() < ModuleApiculture.maxFlowersSpawnedPerHive) {
                final BlockPos blockPos = queen.plantFlowerRandom(this.housing, flowers);
                if (blockPos != null) {
                    this.hasFlowersCache.addFlowerPos(blockPos);
                }
            }
            this.pollenHandler.doPollination(queen, this.housing, this.beeListener);
            final IBeeGenome mate = queen.getMate();
            Preconditions.checkNotNull((Object)mate);
            final float lifespanModifier = this.beeModifier.getLifespanModifier(queen.getGenome(), mate, 1.0f);
            queen.age(world, lifespanModifier);
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            queen.writeToNBT(nbttagcompound);
            queenStack.func_77982_d(nbttagcompound);
            this.housing.getBeeInventory().setQueen(queenStack);
        }
        this.beeProgress = queen.getHealth();
        this.beeProgressMax = queen.getMaxHealth();
    }
    
    private static void doProduction(final IBee queen, final IBeeHousing beeHousing, final IBeeListener beeListener) {
        final List<ItemStack> products = (List<ItemStack>)queen.produceStacks(beeHousing);
        beeListener.wearOutEquipment(1);
        final IBeeHousingInventory beeInventory = beeHousing.getBeeInventory();
        for (final ItemStack stack : products) {
            beeInventory.addProduct(stack, false);
        }
    }
    
    private static boolean addPendingProducts(final IBeeHousingInventory beeInventory, final Stack<ItemStack> spawn) {
        boolean housingHasSpace = true;
        while (!spawn.isEmpty()) {
            final ItemStack next = spawn.peek();
            if (!beeInventory.addProduct(next, true)) {
                housingHasSpace = false;
                break;
            }
            spawn.pop();
        }
        return housingHasSpace;
    }
    
    private static boolean isQueenAlive(final ItemStack queenStack) {
        if (queenStack.func_190926_b()) {
            return false;
        }
        final NBTTagCompound nbtTagCompound = queenStack.func_77978_p();
        if (nbtTagCompound == null) {
            return false;
        }
        final int health = nbtTagCompound.func_74762_e("Health");
        return health > 0;
    }
    
    private void tickBreed() {
        this.beeProgressMax = 100;
        final IBeeHousingInventory beeInventory = this.housing.getBeeInventory();
        final ItemStack droneStack = beeInventory.getDrone();
        final ItemStack princessStack = beeInventory.getQueen();
        final EnumBeeType droneType = BeeManager.beeRoot.getType(droneStack);
        final EnumBeeType princessType = BeeManager.beeRoot.getType(princessStack);
        if (droneType != EnumBeeType.DRONE || princessType != EnumBeeType.PRINCESS) {
            this.beeProgress = 0;
            return;
        }
        if (this.beeProgress < 100) {
            ++this.beeProgress;
        }
        if (this.beeProgress < 100) {
            return;
        }
        final IBee princess = BeeManager.beeRoot.getMember(princessStack);
        final IBee drone = BeeManager.beeRoot.getMember(droneStack);
        princess.mate(drone);
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        princess.writeToNBT(nbttagcompound);
        (this.queenStack = new ItemStack((Item)ModuleApiculture.getItems().beeQueenGE)).func_77982_d(nbttagcompound);
        beeInventory.setQueen(this.queenStack);
        BeeManager.beeRoot.getBreedingTracker(this.housing.getWorldObj(), this.housing.getOwner()).registerQueen(princess);
        beeInventory.getDrone().func_190918_g(1);
        this.queen = princess;
        this.beeProgress = princess.getHealth();
        this.beeProgressMax = princess.getMaxHealth();
    }
    
    private static Collection<ItemStack> killQueen(final IBee queen, final IBeeHousing beeHousing, final IBeeListener beeListener) {
        final IBeeHousingInventory beeInventory = beeHousing.getBeeInventory();
        Collection<ItemStack> spawn;
        if (queen.canSpawn()) {
            spawn = spawnOffspring(queen, beeHousing);
            beeListener.onQueenDeath();
            beeInventory.getQueen().func_190920_e(0);
            beeInventory.setQueen(ItemStack.field_190927_a);
        }
        else {
            Log.warning("Tried to spawn offspring off an unmated queen. Devolving her to a princess.", new Object[0]);
            final ItemStack convert = new ItemStack((Item)ModuleApiculture.getItems().beePrincessGE);
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            queen.writeToNBT(nbttagcompound);
            convert.func_77982_d(nbttagcompound);
            spawn = Collections.singleton(convert);
            beeInventory.setQueen(ItemStack.field_190927_a);
        }
        return spawn;
    }
    
    private static Collection<ItemStack> spawnOffspring(final IBee queen, final IBeeHousing beeHousing) {
        final World world = beeHousing.getWorldObj();
        final Stack<ItemStack> offspring = new Stack<ItemStack>();
        final IApiaristTracker breedingTracker = BeeManager.beeRoot.getBreedingTracker(world, beeHousing.getOwner());
        final boolean secondPrincess = world.field_73012_v.nextInt(10000) < ModuleApiculture.getSecondPrincessChance() * 100.0;
        int count = secondPrincess ? 2 : 1;
        while (count > 0) {
            --count;
            final IBee heiress = queen.spawnPrincess(beeHousing);
            if (heiress != null) {
                final ItemStack princess = BeeManager.beeRoot.getMemberStack(heiress, EnumBeeType.PRINCESS);
                breedingTracker.registerPrincess(heiress);
                offspring.push(princess);
            }
        }
        final List<IBee> drones = queen.spawnDrones(beeHousing);
        for (final IBee drone : drones) {
            final ItemStack droneStack = BeeManager.beeRoot.getMemberStack(drone, EnumBeeType.DRONE);
            breedingTracker.registerDrone(drone);
            offspring.push(droneStack);
        }
        final IBeeHousingInventory beeInventory = beeHousing.getBeeInventory();
        final Collection<ItemStack> spawn = new ArrayList<ItemStack>();
        while (!offspring.isEmpty()) {
            final ItemStack spawned = offspring.pop();
            if (!beeInventory.addProduct(spawned, true)) {
                spawn.add(spawned);
            }
        }
        return spawn;
    }
    
    @Override
    public void syncToClient() {
        final World world = this.housing.getWorldObj();
        if (world != null && !world.field_72995_K) {
            if (this.housing instanceof Entity) {
                final Entity housingEntity = (Entity)this.housing;
                NetworkUtil.sendNetworkPacket(new PacketBeeLogicActiveEntity(this.housing, housingEntity), housingEntity.func_180425_c(), world);
            }
            else {
                NetworkUtil.sendNetworkPacket(new PacketBeeLogicActive(this.housing), this.housing.getCoordinates(), world);
            }
        }
    }
    
    @Override
    public void syncToClient(final EntityPlayerMP player) {
        final World world = this.housing.getWorldObj();
        if (world != null && !world.field_72995_K) {
            if (this.housing instanceof TileEntity) {
                NetworkUtil.sendToPlayer(new PacketBeeLogicActive(this.housing), (EntityPlayer)player);
            }
            else if (this.housing instanceof Entity) {
                NetworkUtil.sendToPlayer(new PacketBeeLogicActiveEntity(this.housing, (Entity)this.housing), (EntityPlayer)player);
            }
        }
    }
    
    @Override
    public int getBeeProgressPercent() {
        if (this.beeProgressMax == 0) {
            return 0;
        }
        return Math.round(this.beeProgress * 100.0f / this.beeProgressMax);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canDoBeeFX() {
        return !Minecraft.func_71410_x().func_147113_T() && this.active;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void doBeeFX() {
        if (this.queen != null) {
            this.queen.doFX(this.effectData, this.housing);
        }
    }
    
    @Override
    public List<BlockPos> getFlowerPositions() {
        return this.hasFlowersCache.getFlowerCoords();
    }
    
    private static class QueenCanWorkCache
    {
        private static final int ticksPerCheckQueenCanWork = 10;
        private Set<IErrorState> queenCanWorkCached;
        private int queenCanWorkCooldown;
        
        private QueenCanWorkCache() {
            this.queenCanWorkCached = Collections.emptySet();
            this.queenCanWorkCooldown = 0;
        }
        
        public Set<IErrorState> queenCanWork(final IBee queen, final IBeeHousing beeHousing) {
            if (this.queenCanWorkCooldown <= 0) {
                this.queenCanWorkCached = queen.getCanWork(beeHousing);
                this.queenCanWorkCooldown = 10;
            }
            else {
                --this.queenCanWorkCooldown;
            }
            return this.queenCanWorkCached;
        }
        
        public void clear() {
            this.queenCanWorkCached.clear();
            this.queenCanWorkCooldown = 0;
        }
    }
    
    private static class PollenHandler
    {
        private static final int MAX_POLLINATION_ATTEMPTS = 20;
        @Nullable
        private IIndividual pollen;
        private int attemptedPollinations;
        
        private PollenHandler() {
            this.attemptedPollinations = 0;
        }
        
        public void doPollination(final IBee queen, final IBeeHousing beeHousing, final IBeeListener beeListener) {
            if (this.pollen == null) {
                this.attemptedPollinations = 0;
                this.pollen = queen.retrievePollen(beeHousing);
                if (this.pollen != null && beeListener.onPollenRetrieved(this.pollen)) {
                    this.pollen = null;
                }
            }
            if (this.pollen != null) {
                ++this.attemptedPollinations;
                if (queen.pollinateRandom(beeHousing, this.pollen) || this.attemptedPollinations >= 20) {
                    this.pollen = null;
                }
            }
        }
    }
}
